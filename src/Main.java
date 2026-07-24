
public class Main {
    public static void main(String[] args) {
        // 1. Создание объекта сервиса
        BmiService bmiService = new BmiService();

        // Входные данные из примера: рост 1.87 м, вес 98 кг
        double height = 1.87;
        double weight = 98;

        // 2. Вызов метода calculate
        int result = bmiService.calculate(weight, height);

        // 3. Печать результата в консоль
        System.out.println("Рост: " + height + " м");
        System.out.println("Вес: " + weight + " кг");
        System.out.println("Рассчитанный BMI (целое число): " + result);

        // Дополнительная проверка для понимания процесса округления
        double preciseBmi = weight / (height * height);
        System.out.println("Точный BMI (дробное число): " + preciseBmi);
    }
}
