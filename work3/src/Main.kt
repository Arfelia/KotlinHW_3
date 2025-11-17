// Задание 1
class Car(val name: String) {
    companion object {
        var carCount: Int = 0
    }

    init {
        carCount++
    }

    fun drive(distance: Int) {
        if (distance <= 500) {
            println("$name проехала $distance км.")
        } else {
            println("$name не может проехать больше 500 км.")
        }
    }

    fun loadCargo(weight: Int) {
        if (weight <= 5000) {
            println("$name загрузила $weight кг груза.")
        } else {
            println("$name не может перевозить больше 5000 кг.")
        }
    }
}

class Plane(val name: String) {
    companion object {
        var planeCount: Int = 0
    }

    init {
        planeCount++
    }

    fun fly(distance: Int) {
        if (distance <= 10000) {
            println("$name пролетел $distance км.")
        } else {
            println("$name не может пролететь больше 10000 км.")
        }
    }

    fun loadCargo(weight: Int) {
        if (weight <= 100000) { // 100 тонн = 100000 кг
            println("$name загрузил $weight кг груза.")
        } else {
            println("$name не может перевозить больше 100000 кг.")
        }
    }
}

// Задание 2
class Employee(
    val lastName: String,
    val firstName: String,
    val middleName: String,
    val position: String,
    val email: String,
    val phone: String,
    val salary: Int,
    val age: Int
) {
    companion object {
        var employeeCount: Int = 0
    }

    init {
        employeeCount++
    }

    constructor(
        lastName: String,
        firstName: String,
        middleName: String,
        position: String,
        email: String,
        phone: String,
        age: Int
    ) : this(lastName, firstName, middleName, position, email, phone, 0, age)

    fun printInfo() {
        println(
            """
            ФИО: $lastName $firstName $middleName
            Должность: $position
            Email: $email
            Телефон: $phone
            Зарплата: ${if (salary > 0) "$salary руб." else "испытательный срок"}
            Возраст: $age лет
            """.trimIndent()
        )
    }
}


fun main() {
    println("Задание 1")
    val carLada = Car("Лада")
    carLada.drive(100)
    carLada.loadCargo(3000)
    carLada.drive(600)

    val planeBoeing = Plane("Боинг")
    planeBoeing.fly(5000)
    planeBoeing.loadCargo(50000)
    planeBoeing.fly(15000)

    println("Всего машин создано: ${Car.carCount}")
    println("Всего самолётов создано: ${Plane.planeCount}")

    println("\nЗадание 2")

    // Массив из сотрудников
    val employees = arrayOf(
        Employee("Петров", "Алексей", "Иванович", "Менеджер", "petrov@example.ru", "+7 (999) 123-45-67", 60000, 35),
        Employee("Сидоров", "Иван", "Петрович", "Стажёр", "sidorov@example.ru", "+7 (999) 765-43-21", 22),
        Employee("Иванова", "Мария", "Сергеевна", "Бухгалтер", "ivanova@example.ru", "+7 (999) 111-22-33", 45000, 45),
        Employee("Кузнецов", "Дмитрий", "Алексеевич", "Директор", "kuznetsov@example.ru", "+7 (999) 444-55-66", 120000, 50),
        Employee("Смирнов", "Олег", "Викторович", "Инженер", "smirnov@example.ru", "+7 (999) 777-88-99", 70000, 41)
    )

    // Вывод информации только о сотрудниках старше 40 лет
    for (employee in employees) {
        if (employee.age > 40) {
            employee.printInfo()
            println("-----------")
        }
    }

    println("Всего сотрудников создано: ${Employee.employeeCount}")
}
