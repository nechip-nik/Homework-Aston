package intensive2.homework1;

public class Main {
    public static void main(String[] args) {
        MyHashMap<Integer, String> hashmap1 = new MyHashMap<Integer, String>(10);
        hashmap1.put(1, "a");
        hashmap1.put(2, "b");
        hashmap1.put(3, "c");
        hashmap1.put(4, "d");
        hashmap1.put(5, "e");

        System.out.println("Check put:");
        System.out.println(hashmap1);

        System.out.println("Check get:");
        System.out.println(hashmap1.get(1));
        System.out.println(hashmap1.get(2));
        System.out.println();

        System.out.println("Check remove:");
        hashmap1.remove(1);
        hashmap1.remove(3);
        System.out.println(hashmap1);

        MyHashMap<String, String> hashmap2 = new MyHashMap<String, String>(8);
        hashmap2.put("Nikita", "Bobrov");
        hashmap2.put("Ivan", "Ivanov");
        hashmap2.put("Petr", "Petrov");
        hashmap2.put("Nikita", "Nikitov");
        System.out.println("Check put in backet:");
        System.out.println(hashmap2);

        System.out.println("Check get after remove:");
        hashmap2.remove("Petr");
        System.out.println(hashmap2.get("Petr"));
        System.out.println();

        MyHashMap<String, String> hashMap3 = new MyHashMap<>(8);
        System.out.println("Check collision:");
        hashMap3.put("Aa", "first");
        hashMap3.put("BB", "second");
        System.out.println(hashMap3);

        System.out.println("Check remove from the chain:");
        hashMap3.remove("Aa");
        System.out.println(hashMap3.get("Aa"));
        System.out.println(hashMap3.get("BB"));

    }
}
