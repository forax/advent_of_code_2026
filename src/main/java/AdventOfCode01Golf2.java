void main() {
  var input = """
      57
      57
      55
      57
      76
      78
      57
      45
      43
      78
      43
      76
      43
      78
      57
      45
      57
      76
      43
      43
      76
      """;

  // Using only 1 stream
  record Pair(int value, int count) {}
  var result = input.lines()
      .mapToInt(Integer::parseInt)
      .sorted()
      .boxed()
      .<Pair>gather(Gatherer.ofSequential(
          () -> new Object() { int value; int count; },
          Gatherer.Integrator.ofGreedy((state, element, downstream) -> {
            if (state.count == 0 || state.value != element) {
              if (state.count > 0) {
                downstream.push(new Pair(state.value, state.count));
              }
              state.value = element;
              state.count = 1;
              return true;
            }
            state.count++;
            return true;
          }),
          (state, downstream) -> {
            if (state.count > 0) {
              downstream.push(new Pair(state.value, state.count));
            }
          }))
      .sorted(Collections.reverseOrder(Comparator.comparingInt(Pair::count)))
      .limit(3)
      .mapToInt(Pair::value)
      .reduce(1, Math::multiplyExact);
  IO.println(result);
}
