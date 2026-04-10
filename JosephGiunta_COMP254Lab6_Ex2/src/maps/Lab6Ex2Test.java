package maps;

public class Lab6Ex2Test {

  public static void main(String[] args) {
    SortedTableMap<Integer, String> map = new SortedTableMap<>();

    map.put(10, "Apple");
    map.put(20, null);
    map.put(30, "Cherry");

    System.out.println("containsKey(10): " + map.containsKey(10));
    System.out.println("containsKey(20): " + map.containsKey(20));
    System.out.println("containsKey(25): " + map.containsKey(25));
    System.out.println("containsKey(30): " + map.containsKey(30));

    System.out.println("get(20): " + map.get(20));
    System.out.println("get(25): " + map.get(25));
  }
}