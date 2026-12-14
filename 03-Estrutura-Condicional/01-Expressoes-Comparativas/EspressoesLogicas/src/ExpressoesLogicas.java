public class ExpressoesLogicas {
    public static void main(String[] args) throws Exception {
        int x = 5;

        // 1. Operador E (&&)
        boolean r1 = (x <= 20 && x == 10); // true && false -> false
        System.out.println(r1);
        boolean r2 = (x > 0 && x != 3); // true && true -> true
        System.out.println(r2);
        
        // 2. Operador OU (||)
        boolean r3 = (x == 10 || x <= 20); // false || true -> true
        System.out.println(r3);
        
        // 3. Operador NÃO (!)
        boolean r4 = !(x == 10); // !(false) -> true
        System.out.println(r4);
        boolean r5 = !(x <= 20 && x == 10); // !(true && false) -> !(false) -> true
        System.out.println(r5);

    }
}
