package io.github.genieer.onerun.domain.algo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DisjointSetUnionTest {

  @Test
  void shouldInitializeWithAllElementsDisconnected() {
    DisjointSetUnion dsu = new DisjointSetUnion(5);

    assertThat(dsu.componentsCount()).isEqualTo(5);
    for (int i = 0; i < 5; i++) {
      assertThat(dsu.find(i)).isEqualTo(i);
    }
    assertThat(dsu.isConnected(0, 1)).isFalse();
  }

  @Test
  void shouldUnionElementsTransitivelyAndDecreaseComponentsCount() {
    DisjointSetUnion dsu = new DisjointSetUnion(5);

    assertThat(dsu.union(0, 1)).isTrue();
    assertThat(dsu.componentsCount()).isEqualTo(4);
    assertThat(dsu.isConnected(0, 1)).isTrue();

    assertThat(dsu.union(1, 2)).isTrue();
    assertThat(dsu.componentsCount()).isEqualTo(3);

    // Транзитивная связь: 0 и 2 теперь в одном множестве
    assertThat(dsu.isConnected(0, 2)).isTrue();
    assertThat(dsu.find(0)).isEqualTo(dsu.find(2));

    // 3 и 4 всё ещё изолированы
    assertThat(dsu.isConnected(0, 3)).isFalse();
  }

  @Test
  void shouldReturnFalseWhenUnioningAlreadyConnectedElements() {
    DisjointSetUnion dsu = new DisjointSetUnion(4);

    assertThat(dsu.union(0, 1)).isTrue();
    assertThat(dsu.union(1, 2)).isTrue();
    assertThat(dsu.componentsCount()).isEqualTo(2);

    // Повторное объединение внутри одной компоненты не должно менять счетчик
    assertThat(dsu.union(0, 2)).isFalse();
    assertThat(dsu.componentsCount()).isEqualTo(2);
  }

  @Test
  void shouldMergeAllIntoSingleComponent() {
    DisjointSetUnion dsu = new DisjointSetUnion(4);

    dsu.union(0, 1);
    dsu.union(2, 3);
    assertThat(dsu.componentsCount()).isEqualTo(2);

    dsu.union(1, 3);
    assertThat(dsu.componentsCount()).isEqualTo(1);
    assertThat(dsu.isConnected(0, 2)).isTrue();
  }

  @Test
  void shouldThrowExceptionForInvalidSizeOrOutOfBoundsIndex() {
    assertThatThrownBy(() -> new DisjointSetUnion(0)).isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> new DisjointSetUnion(-3)).isInstanceOf(IllegalArgumentException.class);

    DisjointSetUnion dsu = new DisjointSetUnion(3);
    assertThatThrownBy(() -> dsu.find(-1)).isInstanceOf(IndexOutOfBoundsException.class);
    assertThatThrownBy(() -> dsu.find(3)).isInstanceOf(IndexOutOfBoundsException.class);
    assertThatThrownBy(() -> dsu.union(0, 5)).isInstanceOf(IndexOutOfBoundsException.class);
  }
}
