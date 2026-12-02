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


  var counts = new HashMap<Integer, Integer>();
  for(var token : input.split("\n")) {
    counts.merge(Integer.parseInt(token), 1, Integer::sum);
  }
  var queue = new PriorityQueue<>(
      Comparator.comparingInt(Map.Entry<Integer, Integer>::getValue));
  for(var entry : counts.entrySet()) {
    queue.offer(entry);
    if (queue.size() > 3) {
      queue.poll();
    }
  }
  IO.println(queue.remove().getKey() * queue.remove().getKey() * queue.remove().getKey());
}
