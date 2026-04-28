public class Experiment {
    private Sorter sorter;
    private Searcher searcher;
    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }
    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone(); // важно чтобы не портить оригинал

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else if (type.equals("advanced")) {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();

        return end - start;
    }
    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();

        return end - start;
    }
    public void runAllExperiments() {

        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("\n===== ARRAY SIZE: " + size + " =====");

            int[] randomArray = sorter.generateRandomArray(size);

            long basicTime = measureSortTime(randomArray, "basic");
            long advancedTime = measureSortTime(randomArray, "advanced");

            System.out.println("Bubble Sort Time: " + basicTime + " ns");
            System.out.println("Merge Sort Time: " + advancedTime + " ns");

            int[] sortedArray = randomArray.clone();
            sorter.advancedSort(sortedArray);

            int target = sortedArray[size / 2];

            long searchTime = measureSearchTime(sortedArray, target);
            System.out.println("Binary Search Time: " + searchTime + " ns");
        }
    }
}