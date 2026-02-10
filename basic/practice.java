class practice {
    class Pair {
        int first;  // minimum
        int second; // maximum

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    public Pair getMinMax(int[] arr) {
        int maximum = Integer.MIN_VALUE;
        int minimum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maximum) {
                maximum = arr[i];
            }
            if (arr[i] < minimum) {
                minimum = arr[i];
            }
        }

        return new Pair(minimum, maximum);    // pair object 
    }
    public static void main(String[] args) {
       
        int[] arr = {3, 2, 0, 56, 167};
        practice sol = new practice();
        practice.Pair result = sol.getMinMax(arr);
        System.out.println(result.first + " " + result.second);
        
    }

}

