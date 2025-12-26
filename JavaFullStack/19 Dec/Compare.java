class Compare {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;
        int c = 8;

        String res = (a > b) ? (a > c ? "A is Greatest" : "C is Greatest")
                        : (b > c ? "B is Greatest" : "C is Greatest");

        System.out.println(res);
    }
}
