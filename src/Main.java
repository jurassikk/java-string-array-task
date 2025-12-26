public class Main {
    public static void main(String[] args) {
        StringLengthArray storage = new StringLengthArray();

        storage.add("hi");
        storage.add("hello");
        storage.add("a");
        storage.add("world");
        storage.add("java");
        storage.add("x");

        storage.printAll();

        System.out.println("Самая длинная строка: " + storage.getMaxLengthString());
        System.out.println("Средняя длина: " + storage.getAverageLength());
        System.out.println("Количество элементов: " + storage.getSize());

        storage.add("programming");
        storage.printAll();
        System.out.println("Новая самая длинная: " + storage.getMaxLengthString());
        System.out.println("Новая средняя длина: " + storage.getAverageLength());
    }
}