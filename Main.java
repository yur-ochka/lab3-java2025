import java.util.*;

public class Main {

    static class Furniture implements Comparable<Furniture> {
        private String type;        // Тип меблiв (наприклад, "Стiл", "Стiлець")
        private String material;    // Матерiал (наприклад, "Дерево", "Метал")
        private String color;       // Колiр меблiв
        private double price;       // Цiна у гривнях
        private double weight;      // Вага у кiлограмах
   
        // Конструктор для iнiцiалiзацiї всiх полiв.        
        public Furniture(String type, String material, String color, double price, double weight) {
            this.type = type;
            this.material = material;
            this.color = color;
            this.price = price;
            this.weight = weight;
        }

        // Гетери 
        public String getType() { return type; }
        public String getMaterial() { return material; }
        public String getColor() { return color; }
        public double getPrice() { return price; }
        public double getWeight() { return weight; }

        // Порiвняння за цiною (для сортування за зростанням).
        @Override
        public int compareTo(Furniture other) {
            return Double.compare(this.price, other.price);
        }

        // Перевизначення equals() для пошуку iдентичних об'єктiв.
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Furniture)) return false;
            Furniture other = (Furniture) obj;
            return type.equals(other.type)
                    && material.equals(other.material)
                    && color.equals(other.color)
                    && Double.compare(price, other.price) == 0
                    && Double.compare(weight, other.weight) == 0;
        }

        // Перевизначення toString() для зручного виводу.
        @Override
        public String toString() {
            return String.format("%s (%s, %s) - %.2f грн, %.1f кг",
                    type, material, color, price, weight);
        }
    }

    public static void main(String[] args) {
        // Створення масиву меблiв
        Furniture[] furnitureArray = {
                new Furniture("Стiл", "Дерево", "Коричневий", 3500, 25.0),
                new Furniture("Стiлець", "Метал", "Сiрий", 1200, 8.5),
                new Furniture("Шафа", "ДСП", "Бiлий", 7800, 60.0),
                new Furniture("Диван", "Тканина", "Бежевий", 9500, 70.0),
                new Furniture("Комод", "Дерево", "Темний", 5400, 40.0)
        };

        // Сортування за цiною (зростання)
        Arrays.sort(furnitureArray);
        System.out.println("Сортування за цiною (зростання):");
        for (Furniture f : furnitureArray) System.out.println(f);

        // Сортування за вагою (спадання)
        Arrays.sort(furnitureArray, (a, b) -> Double.compare(b.getWeight(), a.getWeight()));
        System.out.println("\nСортування за вагою (спадання):");
        for (Furniture f : furnitureArray) System.out.println(f);

        // Пошук iдентичного об'єкта
        Furniture target = new Furniture("Комод", "Дерево", "Темний", 5400, 40.0);
        boolean found = false;

        for (Furniture f : furnitureArray) {
            if (f.equals(target)) {
                System.out.println("\nЗнайдено iдентичний об'єкт:");
                System.out.println(f);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\niдентичний об'єкт не знайдено.");
        }
    }
}
