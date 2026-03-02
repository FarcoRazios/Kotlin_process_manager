fun printProcessList() {
    ProcessHandle.allProcesses().forEach {
        println(it.info().command())
    }
}

fun printProcessListAlternative() {
    val processes = ProcessBuilder().command("ps", "aux").start()
    println(processes.inputStream.bufferedReader().readText())
}

fun main() {
    // accepted commands: list, list-alt, break
    while (true) {
        println("Type your command:")
        val command = readlnOrNull()
        println("Executing $command ...")
        when (command) {
            "list" -> printProcessList()
            "list-alt" -> printProcessListAlternative()
            else -> println("Invalid command: $command")
        }
        if (command == "break") return
    }
}