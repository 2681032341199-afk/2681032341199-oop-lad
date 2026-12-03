public class HelloOOP {
    public static void main(String[] args) {
        Greeter g1 = new Greeter("jirawan raksin", "EN");
        Greeter g2 = new Greeter("จิราวรรณ รักศิลป์", "TH");
        Greeter g3 = new Greeter("jirawan", "EN");

        System.out.println(g1.greet());
        System.out.println(g2.greet());
        System.out.println(g3.greetTo(g3.getName()));
    }
}