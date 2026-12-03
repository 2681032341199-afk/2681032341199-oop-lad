public class Greeter {
    private String name;
    private String language;

    public Greeter(String name, String language) {
        this.name = name;
        this.language = language;
    }

    public String greet() {
        if ("TH".equals(this.language)) {
            return "สวัสดี ฉันชื่อ " + this.name;
        } else {
            return "Hello, I am " + this.name + ".";
        }
    }

    public String greetTo(String other) {
        if ("TH".equals(this.language)) {
            return "สวัสดี " + other + " ฉันชื่อ " + this.name;
        } else {
            return "Hello, " + other + "! I am " + this.name + ".";
        }
    }

    public String getName() {
        return name;
    }
}