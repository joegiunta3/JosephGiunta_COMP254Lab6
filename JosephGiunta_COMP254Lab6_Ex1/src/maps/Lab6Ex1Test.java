package maps;

import java.util.Random;

public class Lab6Ex1Test {

  public static void main(String[] args) {
    int[] sizes = {1000, 5000, 10000};
    double[] loadFactors = {0.5, 0.7, 0.9};

    System.out.println("Test");

    for (double lf : loadFactors) {
      for (int size : sizes) {
        testChainHashMap(size, lf);
      }
      System.out.println();
    }
  }

  public static void testChainHashMap(int size, double loadFactor) {
    ChainHashMap<Integer, Integer> map = new ChainHashMap<>(17, loadFactor);
    Random rand = new Random();

    long startPut = System.nanoTime();
    for (int i = 0; i < size; i++) {
      int key = rand.nextInt(size * 10);
      map.put(key, i);
    }
    long endPut = System.nanoTime();

    long startGet = System.nanoTime();
    for (int i = 0; i < size; i++) {
      int key = rand.nextInt(size * 10);
      map.get(key);
    }
    long endGet = System.nanoTime();

    System.out.println("Load Factor = " + loadFactor +
        ", Size = " + size +
        ", Put Time = " + ((endPut - startPut) / 1_000_000.0) + " ms" +
        ", Get Time = " + ((endGet - startGet) / 1_000_000.0) + " ms");
  }
}