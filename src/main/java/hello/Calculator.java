package hello;

import net.objecthunter.exp4j.ExpressionBuilder;

final class Calculator {
    private Calculator() {
    }

    static double evaluate(String expression) {
        if (expression == null || expression.isBlank() || expression.length() > 200
                || !expression.matches("[0-9.+*/()^\\s-]+")) {
            throw new IllegalArgumentException("Введіть арифметичний вираз довжиною до 200 символів.");
        }

        double result;
        try {
            var parsed = new ExpressionBuilder(expression).implicitMultiplication(false).build();
            if (!parsed.validate().isValid()) {
                throw new IllegalArgumentException("Некоректний синтаксис.");
            }
            result = parsed.evaluate();
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException("Ділення на нуль неможливе.", exception);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Перевірте числа, оператори й дужки у виразі.", exception);
        }
        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException("Результат виходить за межі дійсних чисел.");
        }
        return result;
    }
}