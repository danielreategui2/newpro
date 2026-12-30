package ACD;

public class Main {
    public static void main(String[] args) {
        Variables op = new Variables();
        op.setA(10f);
        op.setB(b: 5f);
        System.out.println("Suma: " + op.suma());
        //op = new Variables(10f, 5f);
        op.setA(a: 24f);
        op.setB(b: 50f);
        System.out.println("Resta: " + op.resta());

        for (Operaciones menu: Operaciones.values()){
            System.out.println(menu.toString());
        }
    }
}
