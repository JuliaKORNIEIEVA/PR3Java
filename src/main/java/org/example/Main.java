package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean flag = true;

        while (flag) {
            try {
                System.out.println("Виберіть операцію");
                System.out.println("0.Вихід");
                System.out.println("1.Додавання");
                System.out.println("2.Відмання");
                System.out.println("3.Множення");
                System.out.println("4.Ділення");
                System.out.print("Ваш вибір: ");
                int userChoice = scanner.nextInt();
                double result = 0;

                if (userChoice == 0) {
                    System.out.println("Виконання програми завершено");
                    break;
                } else if (userChoice >= 1 && userChoice <= 4) {
                    System.out.print("Введіть перше число: ");
                    double a = scanner.nextDouble();
                    System.out.print("Введіть друге число: ");
                    double b = scanner.nextDouble();

                    switch (userChoice) {
                        case 1:
                            result = Calculator.add(a, b);
                            System.out.println("Результат додавання: " + result);
                            break;
                        case 2:
                            result = Calculator.subtract(a, b);
                            System.out.println("Результат віднімання: " + result);
                            break;
                        case 3:
                            result = Calculator.multiply(a, b);
                            System.out.println("Результат множення: " + result);
                            break;
                        case 4:
                            result = Calculator.divide(a, b);
                            System.out.println("Результат ділення: " + result);
                            break;
                    }
                } else {
                    System.out.println("Введено некоректне значення");
                }
            } catch (ArithmeticException arithmeticException) {
                System.out.println("Сталася помилка: " + arithmeticException.getMessage());
            } catch (InvalidInputException invalidInputException) {
                System.out.println("Сталася помилка: " + invalidInputException.getMessage());
            } catch (InputMismatchException inputMismatchException) {
                System.out.println("Введено некоректні дані");
                scanner.nextLine();
            } catch (Exception exception) {
                System.out.println("Сталася помилка: " + exception.getMessage());
            } finally {
                System.out.println("Обробка запиту завершена");
            }
        }
    }
}