import java.io.File

private fun pad(n: Int) = n.toString().padStart(2, '0')

private fun git(vararg args: String) {
    val process = ProcessBuilder("git", *args).inheritIO().start()
    check(process.waitFor() == 0) { "git ${args.joinToString(" ")} failed" }
}

private fun copyDay(templateDir: File, targetDir: File, newNb: String, textReplace: (String) -> String): List<File> {
    targetDir.mkdirs()
    return templateDir.listFiles().orEmpty().filter { it.isFile }.sortedBy { it.name }.map { file ->
        val target = File(targetDir, file.name.replace("00", newNb))
        check(!target.exists()) { "${target.path} already exists" }
        if (file.extension == "kt") target.writeText(textReplace(file.readText())) else file.copyTo(target)
        target
    }
}

fun main() {
    val srcDir = File("src")
    val testDir = File("test")
    require(File(srcDir, "day00").isDirectory) { "Run from the project root (src/day00 not found)" }

    val last = srcDir.listFiles().orEmpty()
        .mapNotNull { Regex("day(\\d+)").matchEntire(it.name)?.groupValues?.get(1)?.toInt() }
        .maxOrNull() ?: 0
    val next = pad(last + 1)
    println("Creating day$next")

    val srcFiles = copyDay(File(srcDir, "day00"), File(srcDir, "day$next"), next) { it.replace("00", next) }
    val testFiles = copyDay(File(testDir, "day00"), File(testDir, "day$next"), next) { it.replace("00", next) }

    git("add", *(srcFiles + testFiles).map { it.path }.toTypedArray())

    val puzzle = File(srcDir, "day$next/Day$next.txt")
    puzzle.createNewFile()
    println("Created ${puzzle.path} (not added to git)")
}
