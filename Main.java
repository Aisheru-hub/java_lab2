// Задание 1
// 4. Время
class Time
{
    private int seconds;

    public Time(int seconds)
    {
        this.seconds = seconds;
    }

    public String toString()
    {
        int time = seconds % 86400; // убираем лишние дни
        int hours = time / 3600;
        int minutes = time / 60 % 60;
        int sec = time % 60;

        String text = hours + ":"; // записываем часы
        if (minutes < 10)
        {
            text = text + "0";
        }
        text = text + minutes + ":"; // записываем минуты

        if (sec < 10)
        {
            text = text + "0";
        }
        text = text + sec; // записываем секунды
        return text;
    }
}

// Задание 1 и 4
// 1.5. Дом и 4.3. Создаем дом
class House
{
    private final int floors; // число этажей задается только при создании дома

    public House(int floors)
    {
        this.floors = floors;
        // this.floors = 10;
    }

    public String toString()
    {
        if (floors % 10 == 1 && floors % 100 != 11)
        {
            return "дом с " + floors + " этажом";
        }
        else
        {
            return "дом с " + floors + " этажами";
        }
    }
}

// Задание 2 и 3
// 2.4 и 3.4. Сотрудники и отделы
class Department
{
    private String name; // название отдела
    private Employee boss; // начальник отдела
    private Employee[] employees; // массив сотрудников отдела

    // Создаем отдел
    public Department(String name)
    {
        this.name = name;
        employees = new Employee[0];
    }

    // Получаем название отдела
    public String getName()
    {
        return name;
    }

    // Задаем начальника
    public void setBoss(Employee boss)
    {
        this.boss = boss;
    }

    // Получаем начальника
    public Employee getBoss()
    {
        return boss;
    }

    // Задаем массив сотрудников
    public void setEmployees(Employee[] employees)
    {
        this.employees = employees; // записываем переданный массив сотрудников
    }

    // Получаем массив сотрудников
    public Employee[] getEmployees()
    {
        return employees;
    }

    // Информация об отделе
    public String toString()
    {
        return "Отдел " + name + ", сотрудников: " + employees.length;
    }
}

class Employee
{
    private String name; // имя сотрудника
    private Department department; // его отдел

    // Конструктор сотрудника
    public Employee(String name, Department department)
    {
        this.name = name;
        this.department = department;
    }

    // Получаем имя сотрудника
    public String getName()
    {
        return name;
    }

    // Получаем отдел сотрудника
    public Department getDepartment()
    {
        return department;
    }

    // Информация о сотруднике
    public String toString()
    {
        String departmentName = department.getName();
        Employee boss = department.getBoss();

        if (boss == this) // если сотрудник начальник отдела
        {
            return name + " начальник отдела " + departmentName;
        }
        if (boss == null) // начальник не назначен
        {
            return name + " работает в отделе " + departmentName + ", начальник не назначен";
        }

        String bossName = boss.getName(); // получаем имя начальника отдела
        return name + " работает в отделе " + departmentName + ", начальник которого " + bossName;
    }
}

// Задание 5
// 1. Пистолет стреляет
class Pistol
{
    private int bullets;

    // Пистолет с указанным числом патронов
    public Pistol(int bullets)
    {
        this.bullets = bullets;
    }

    // Пистоле без указания числа патронов
    public Pistol()
    {
        bullets = 5;
    }

    // функция выстрела
    public void shoot()
    {
        if (bullets > 0) // если патроны есть
        {
            System.out.println("Бах!");
            bullets = bullets - 1;
        }
        else // если патронов нет
        {
            System.out.println("Клац!");
        }
    }

    // информация о пистолете
    public String toString()
    {
        return "Пистолет, патронов: " + bullets;
    }
}

public class Main
{
    public static void main(String[] args)
    {
        // Задание 1.4. Время из количества секунд
        System.out.println("\nЗадание 1.4. Время");
        Time time1 = new Time(10);
        Time time2 = new Time(10000);
        Time time3 = new Time(100000);
        System.out.println("10 секунд - " + time1);
        System.out.println("10000 секунд - " + time2);
        System.out.println("100000 секунд - " + time3);

        // Задание 1.5. Дом
        System.out.println("\nЗадание 1.5. Дом");
        House house1 = new House(1);
        House house5 = new House(5);
        House house23 = new House(23);
        System.out.println(house1);
        System.out.println(house5);
        System.out.println(house23);

        // Задание 2.4. Один отдел для трех сотрудников
        System.out.println("\nЗадание 2.4. Сотрудники и отделы");
        Department it = new Department("IT");
        Department finance = new Department("Finance");
        Employee petrov = new Employee("Петров", it);
        Employee kozlov = new Employee("Козлов", it);
        Employee sidorov = new Employee("Сидоров", it);
        Employee ivanov = new Employee("Иванов", finance);

        Employee[] staff = {petrov, kozlov, sidorov};
        it.setEmployees(staff);
        it.setBoss(kozlov); // Начальник отдела
        System.out.println(it);
        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);
        System.out.println(ivanov);

        // Задание 3.4. Через сотрудника получаем весь его отдел
        System.out.println("\nЗадание 3.4. Список сотрудников отдела");
        Department department = petrov.getDepartment();
        Employee[] employees = department.getEmployees();
        System.out.println("Сотрудники отдела, в котором работает Петров:");
        for (int i = 0; i < employees.length; i++)
        {
            System.out.println(employees[i]);
        }

        // Задание 4.3. Число этажей только при создании дома
        System.out.println("\nЗадание 4.3. Создаем дом");
        House house2 = new House(2);
        House house35 = new House(35);
        House house91 = new House(91);
        System.out.println(house2);
        System.out.println(house35);
        System.out.println(house91);

        // Задание 5.1. Пистолет стреляет
        System.out.println("\nЗадание 5.1. Пистолет стреляет");
        Pistol pistol = new Pistol(3);
        System.out.println(pistol);
        for (int i = 0; i < 5; i++)
        {
            pistol.shoot();
        }
        System.out.println(pistol);


        Pistol defaultPistol = new Pistol();
        System.out.println("Без указания патронов: " + defaultPistol);
        System.out.println(defaultPistol);
        for (int i = 0; i < 5; i++)
        {
            defaultPistol.shoot();
        }
        System.out.println(defaultPistol);
    }
}