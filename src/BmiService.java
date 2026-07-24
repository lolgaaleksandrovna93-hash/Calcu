public class BmiService {
    /**
     * Метод для расчета индекса массы тела (BMI).
     *
     * @param weightKg вес в килограммах (double)
     * @param heightM  рост в метрах (double)
     * @return BMI как целое число (int)
     */
    public int calculate(double weightKg, double heightM) {
        // Проверка на ноль или отрицательные значения не требуется по условию
        // ("пользователь вводит корректные значения"), но в реальном проекте она нужна.

        double bmi = weightKg / (heightM * heightM);

        // Приведение дробного значения к целому (отбрасывание дробной части)
        return (int) bmi;
    }
}