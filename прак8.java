interface IReport {
    String generate();
}

class SalesReport implements IReport {
    public String generate() { return "Sales"; }
}

class UserReport implements IReport {
    public String generate() { return "Users"; }
}

class Decorator implements IReport {
    IReport r;
    String add;

    Decorator(IReport r, String add) {
        this.r = r;
        this.add = add;
    }

    public String generate() {
        return r.generate() + " | " + add;
    }
}

interface Delivery {
    void deliver(String id);
    String status(String id);
    double cost();
}

class Internal implements Delivery {
    public void deliver(String id) { System.out.println("Internal: " + id); }
    public String status(String id) { return "OK"; }
    public double cost() { return 1000; }
}

class ExternalA {
    void ship(int id) { System.out.println("A: " + id); }
    String track(int id) { return "A status"; }
}

class ExternalB {
    void send(String id) { System.out.println("B: " + id); }
    String check(String id) { return "B status"; }
}

class AdapterA implements Delivery {
    ExternalA a = new ExternalA();

    public void deliver(String id) {
        try { a.ship(Integer.parseInt(id)); } 
        catch(Exception e){ System.out.println("Error A"); }
    }

    public String status(String id) {
        return a.track(Integer.parseInt(id));
    }

    public double cost() { return 1500; }
}

class AdapterB implements Delivery {
    ExternalB b = new ExternalB();

    public void deliver(String id) {
        try { b.send(id); } 
        catch(Exception e){ System.out.println("Error B"); }
    }

    public String status(String id) {
        return b.check(id);
    }

    public double cost() { return 2000; }
}

class Factory {
    static Delivery get(String type) {
        if(type.equals("A")) return new AdapterA();
        if(type.equals("B")) return new AdapterB();
        return new Internal();
    }
}

public class прак8 {
    public static void main(String[] args) {

        IReport r = new SalesReport();
        r = new Decorator(r, "DateFilter");
        r = new Decorator(r, "Sort");
        r = new Decorator(r, "CSV");
        System.out.println(r.generate());

        Delivery d = Factory.get("A");
        d.deliver("123");
        System.out.println(d.status("123"));
        System.out.println("Cost: " + d.cost());
    }
}