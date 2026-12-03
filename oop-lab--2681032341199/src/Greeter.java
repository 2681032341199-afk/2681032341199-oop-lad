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
        } else if ("CN".equals(this.language)) {
            return "你好，我叫 " + this.name + "。";
        } else {
            return "Hello, I am " + this.name + ".";
        }
    }

    public String greetTo(String other) {
        if ("TH".equals(this.language)) {
            return "สวัสดี " + other + " ฉันชื่อ " + this.name;
        } else if ("CN".equals(this.language)) {
            return "你好，" + other + "！我叫 " + this.name + "。";
        } else {
            return "Hello, " + other + "! I am " + this.name + ".";
        }
    }

    public String greetByTime(int hour) {
        if ("TH".equals(this.language)) {
            if (hour >= 5 && hour < 12) {
                return "สวัสดีตอนเช้า ฉันชื่อ " + this.name;
            } else if (hour >= 12 && hour < 17) {
                return "สวัสดีตอนบ่าย ฉันชื่อ " + this.name;
            } else {
                return "สวัสดีตอนเย็น ฉันชื่อ " + this.name;
            }
        } else if ("CN".equals(this.language)) {
            if (hour >= 5 && hour < 12) {
                return "早上好，我叫 " + this.name + "。";
            } else if (hour >= 12 && hour < 17) {
                return "下午好，我叫 " + this.name + "。";
            } else {
                return "晚上好，我叫 " + this.name + "。";
            }
        } else {
            if (hour >= 5 && hour < 12) {
                return "Good morning, I am " + this.name + ".";
            } else if (hour >= 12 && hour < 17) {
                return "Good afternoon, I am " + this.name + ".";
            } else {
                return "Good evening, I am " + this.name + ".";
            }
        }
    }

    public String getName() {
        return name;
    }
}