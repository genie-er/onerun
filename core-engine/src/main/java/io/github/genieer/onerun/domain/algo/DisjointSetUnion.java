package io.github.genieer.onerun.domain.algo;

public final class DisjointSetUnion {
  private final int[] parent;
  private final int[] rank;
  private int componentsCount;

  public DisjointSetUnion(int size) {
    if (size <= 0) {
      throw new IllegalArgumentException("DSU size must be positive");
    }
    this.parent = new int[size];
    this.rank = new int[size];
    this.componentsCount = size;

    for (int i = 0; i < size; i++) {
      parent[i] = i;
    }
  }

  public int find(int element) {
    validateElement(element);
    if (parent[element] != element) {
      parent[element] = find(parent[element]); // Path compression
    }
    return parent[element];
  }

  public boolean union(int a, int b) {
    int rootA = find(a);
    int rootB = find(b);

    if (rootA == rootB) {
      return false;
    }

    // Union by rank
    if (rank[rootA] < rank[rootB]) {
      parent[rootA] = rootB;
    } else if (rank[rootA] > rank[rootB]) {
      parent[rootB] = rootA;
    } else {
      parent[rootB] = rootA;
      rank[rootA]++;
    }

    componentsCount--;
    return true;
  }

  public boolean isConnected(int a, int b) {
    return find(a) == find(b);
  }

  public int componentsCount() {
    return componentsCount;
  }

  private void validateElement(int element) {
    if (element < 0 || element >= parent.length) {
      throw new IndexOutOfBoundsException("Element out of DSU bounds: " + element);
    }
  }
}
