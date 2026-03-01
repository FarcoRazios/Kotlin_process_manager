fun printProcessList() {
    ProcessHandle.allProcesses().forEach {
        println(it.info().command())
    }
}

fun main() {
    while (true) {
        println("Type your command:")
        val command = readlnOrNull()
        println("Executing $command ...")
        when (command) {
            "list" -> printProcessList()
            else -> println("Invalid command: $command")
        }
        if (command == "break") return
    }
}