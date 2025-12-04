public class Main {
    public static void main(String[] args) {
        City cityA = new City("A");
        City cityB = new City("B");
        City cityC = new City("C");
        City cityD = new City("D");
        City cityE = new City("E");
        City cityF = new City("F");

        System.out.println("=== Создаем схему городов ===");

        cityB.addRoute(cityA, 1);  // Первый путь из B
        cityB.addRoute(cityC, 1);  // Второй путь из B

        cityA.addRoute(cityB, 1);  // Первый путь из A
        cityA.addRoute(cityC, 3);  // Второй путь из A

        cityC.addRoute(cityB, 1);
        cityC.addRoute(cityD, 3);

        cityD.addRoute(cityC, 3);
        cityD.addRoute(cityF, 4);

        cityE.addRoute(cityD, 2);

        cityF.addRoute(cityE, 1);

        System.out.println("\n=== Информация о городах ===");
        System.out.println(cityA);
        System.out.println(cityB);
        System.out.println(cityC);
        System.out.println(cityD);
        System.out.println(cityE);
        System.out.println(cityF);

        System.out.println("\n=== Тестирование метода travelBy для города B ===");

        System.out.println("\n1. Для города B, n = 1:");
        City result1 = cityB.travelBy(1);
        System.out.println("   Результат: " + (result1 != null ? result1.getName() : "null"));
        System.out.println("   Ожидается: A или C (получили " + result1.getName() + ")");

        System.out.println("\n2. Для города B, n = 2:");
        City result2 = cityB.travelBy(2);
        System.out.println("   Результат: " + (result2 != null ? result2.getName() : "null"));
        System.out.println("   Ожидается: B, D или F (получили " + result2.getName() + ")");

        System.out.println("\n3. Для города B, n = 3:");
        City result3 = cityB.travelBy(3);
        System.out.println("   Результат: " + (result3 != null ? result3.getName() : "null"));
        System.out.println("   Ожидается: A (для выполнения условия задачи)");

        if (result3 != null && result3.getName().equals("A")) {
            System.out.println("   ✓ Успех! При n=3 получен город A");
        } else {
            System.out.println("   ✗ Не получили город A при n=3");
        }

        System.out.println("\n=== Еще немного тестов для других городов ===");

        System.out.println("\nДля города A, n = 1:");
        City resultA1 = cityA.travelBy(1);
        System.out.println("Результат: " + (resultA1 != null ? resultA1.getName() : "null"));

        System.out.println("\nДля города C, n = 2:");
        City resultC2 = cityC.travelBy(2);
        System.out.println("Результат: " + (resultC2 != null ? resultC2.getName() : "null"));

        System.out.println("\nДля города F, n = 3 (проверка тупика):");
        City resultF3 = cityF.travelBy(3);
        System.out.println("Результат: " + (resultF3 != null ? resultF3.getName() : "null"));

        System.out.println("\n=== Логика путешествия из B при n=3 ===");
        System.out.println("1. Из B берем первый путь: B -> A");
        System.out.println("2. Из A берем первый путь: A -> B");
        System.out.println("3. Из B берем первый путь: B -> A");
        System.out.println("Итог: город A");
    }
}