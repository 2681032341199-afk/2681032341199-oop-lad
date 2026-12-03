public class Greeter {
    private String name;
    private String language;

    public Greeter(String name, String language) {
        this.name = name;
        this.language = language;
    }

    public String greet() {
        if ("TH".equals(language)) {
            return "สวัสดี ฉันชื่อ " + name;
        } else if ("JP".equals(language)) {
            return "こんにちは、私は" + name + "です。";
        }
        return "Hello, I am " + name + ".";
    }

    public String greetTo(String other) {
        if ("TH".equals(language)) {
            return "สวัสดี " + other + " ฉันชื่อ " + name;
        } else if ("JP".equals(language)) {
            return "こんにちは、" + other + "さん！私は" + name + "です。";
        }
        return "Hello, " + other + "! I am " + name + ".";
    }

    public String greetByTime(int hour) {
        if ("TH".equals(language)) {
            if (hour >= 5 && hour < 12) return "สวัสดีตอนเช้า ฉันชื่อ " + name;
            if (hour >= 12 && hour < 17) return "สวัสดีตอนบ่าย ฉันชื่อ " + name;
            return "สวัสดีตอนเย็น ฉันชื่อ " + name;
        } else if ("JP".equals(language)) {
            if (hour >= 5 && hour < 12) return "おはようございます、私は" + name + "です。";
            if (hour >= 12 && hour < 17) return "こんにちは、私は" + name + "です。";
            return "こんばんは、私は" + name + "です。";
        }
        if (hour >= 5 && hour < 12) return "Good morning, I am " + name + ".";
        if (hour >= 12 && hour < 17) return "Good afternoon, I am " + name + ".";
        return "Good evening, I am " + name + ".";
    }

    public String getName() {
        return name;
    }
}