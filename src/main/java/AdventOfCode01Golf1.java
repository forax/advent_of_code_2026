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

  var result = input.lines()
      .map(Integer::parseInt)
      .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
      .entrySet().stream()
      .sorted(Collections.reverseOrder(Comparator.comparingLong(Map.Entry::getValue)))
      .limit(3)
      .mapToInt(Map.Entry::getKey)
      .reduce(1, (a, b) -> a * b);
  IO.println(result);
}
