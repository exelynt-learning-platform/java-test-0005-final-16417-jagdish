class SecondLargest1 {

    public void SecLarNum(int largest, int num[]) {
        for (int i = 0; i < num.length; i++) {
            if (largest == num[i]) {
                System.out.println("LARGEST IS: " +largest);
            }
        }
    }

    public static void main(String[] args) {

        int num[] = {10, 20, 30, 40, 50};
        int largest = 50;

        SecondLargest1 obj = new SecondLargest1();
        obj.SecLarNum(largest, num);
    }
}