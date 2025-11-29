public class TRACK {
    private static int objectCount = 0;
    private String data;

    public TRACK(String data) {
        this.data = data;
        objectCount++;  
    }

    public static int getObjectCount() {
        return objectCount;
    }

    public String getData() {
        return data;
    }

    public static void main(String[] args) {
        TRACK t1 = new TRACK("First");
        TRACK t2 = new TRACK("Second");
        TRACK t3 = new TRACK("Third");

        System.out.println("Number of TRACK objects created: " + TRACK.getObjectCount());  
    }
}
