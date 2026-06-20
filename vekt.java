public import java.util.Scanner;

public class Main {
    // Внутрішній буфер масиву (початкова ємність 4 елементи)
    static int[] elementData = new int[4]; 
    // Фактична кількість елементів в нашому ArrayList
    static int size = 0; 

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                // 1. Додавання в кінець
                System.out.print("Введіть ціле число для додавання в кінець: ");
                try {
                    int element = Integer.parseInt(scanner.nextLine().trim());
                    add(element);
                    System.out.println("[УСПІХ]: Елемент додано.");
                } catch (NumberFormatException e) {
                    System.out.println("[ПОМИЛКА]: Введено некоректне число.");
                }

            } else if (choice.equals("2")) {
                // 2. Додавання за індексом
                try {
                    System.out.print("Введіть індекс для вставки: ");
                    int index = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Введіть значення елемента: ");
                    int element = Integer.parseInt(scanner.nextLine().trim());
                    
                    add(index, element);
                    System.out.println("[УСПІХ]: Елемент успішно вставлено.");
                } catch (NumberFormatException e) {
                    System.out.println("[ПОМИЛКА]: Будь ласка, вводьте лише цілі числа.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("[ПОМИЛКА АРГУМЕНТУ]: " + e.getMessage());
                }

            } else if (choice.equals("3")) {
                // 3. Видалення за індексом
                try {
                    System.out.print("Введіть індекс для видалення: ");
                    int index = Integer.parseInt(scanner.nextLine().trim());
                    
                    int removed = remove(index);
                    System.out.println("[УСПІХ]: Видалено елемент зі значенням: " + removed);
                } catch (NumberFormatException e) {
                    System.out.println("[ПОМИЛКА]: Індекс має бути числом.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("[ПОМИЛКА АРГУМЕНТУ]: " + e.getMessage());
                }

            } else if (choice.equals("4")) {
                // 4. Отримання за індексом
                try {
                    System.out.print("Введіть індекс для отримання елемента: ");
                    int index = Integer.parseInt(scanner.nextLine().trim());
                    
                    int element = get(index);
                    System.out.println("Елемент за індексом " + index + " = " + element);
                } catch (NumberFormatException e) {
                    System.out.println("[ПОМИЛКА]: Індекс має бути числом.");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("[ПОМИЛКА АРГУМЕНТУ]: " + e.getMessage());
                }

            } else if (choice.equals("5")) {
                // 5. Виведення поточної інформації про стан ArrayList
                System.out.println("\n--- ПОТОЧНИЙ СТАН ARRAYLIST ---");
                System.out.println("Кількість присутніх елементів (size): " + getSize());
                System.out.println("Кількість елементів в буфері (capacity): " + getCapacity());
                printArrayList();

            } else if (choice.equals("6")) {
                System.out.println("Вихід з програми. Успіхів!");
                break;
            } else {
                System.out.println("[ПОМИЛКА]: Невірна команда меню. Оберіть пункт від 1 до 6.");
            }
            System.out.println("----------------------------------------");
        }
    }

    public static void showMenu() {
        System.out.println("\n=== СТРУКТУРА ДАНИХ ARRAYLIST ===");
        System.out.println("1 - Додати елемент в кінець");
        System.out.println("2 - Додати елемент за індексом");
        System.out.println("3 - Видалити елемент за індексом");
        System.out.println("4 - Отримати елемент за індексом");
        System.out.println("5 - Отримати інформацію про розмір, буфер та елементи");
        System.out.println("6 - Вийти");
        System.out.print("Оберіть дію: ");
    }

    // Хелпер: Автоматичне розширення внутрішнього масиву
    private static void ensureCapacity() {
        if (size >= elementData.length) {
            // Збільшуємо розмір масиву вдвічі
            int newCapacity = elementData.length * 2;
            int[] newBuffer = new int[newCapacity];
            
            // Вручну копіюємо дані зі старого масиву в новий
            for (int i = 0; i < elementData.length; i++) {
                newBuffer[i] = elementData[i];
            }
            
            elementData = newBuffer; // Перенаправляємо посилання на новий масив
            System.out.println("[СИСТЕМА]: Буфер заповнено! Розмір автоматично збільшено до: " + newCapacity);
        }
    }

    // 1. Додавання елементів в кінець
    public static void add(int element) {
        ensureCapacity();
        elementData[size] = element;
        size++;
    }

    // 2. Додавання елементів за індексом
    public static void add(int index, int element) {
        // Перевірка помилкових аргументів: індекс не може бути меншим за 0 або більшим за size
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Некоректний індекс: " + index + " (Допустимий діапазон від 0 до " + size + ")");
        }

        ensureCapacity();

        // Зсуваємо всі елементи від цільового індексу праворуч
        for (int i = size; i > index; i--) {
            elementData[i] = elementData[i - 1];
        }

        elementData[index] = element;
        size++;
    }

    // 3. Видалення елементів за індексом
    public static int remove(int index) {
        // Перевірка помилкових аргументів: індекс має бути строго меншим за фактичний size
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Не вдалося видалити. Індекс " + index + " знаходиться за межами списку (розмір: " + size + ")");
        }

        int removedElement = elementData[index];

        // Зсуваємо елементи ліворуч, щоб заповнити «дірку» після видалення
        for (int i = index; i < size - 1; i++) {
            elementData[i] = elementData[i + 1];
        }

        size--; // Зменшуємо лічильник елементів
        return removedElement;
    }

    // 4. Отримання елементу за індексом
    public static int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Не вдалося отримати елемент. Індекс " + index + " поза межами (розмір: " + size + ")");
        }
        return elementData[index];
    }

    // 5. Отримання кількості присутніх елементів
    public static int getSize() {
        return size;
    }

    // 6. Отримання кількості елементів в буфері (ємність масиву)
    public static int getCapacity() {
        return elementData.length;
    }

    // Додатковий метод для наочного відображення вмісту
    public static void printArrayList() {
        System.out.print("Вміст ArrayList: [");
        for (int i = 0; i < size; i++) {
            System.out.print(elementData[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
} {
    
}
