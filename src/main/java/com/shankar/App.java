public class App {

    public static void main(String[] args) {

        String env = System.getenv("ENV");

        if (env == null) {
            env = "LOCAL";
        }

        System.out.println("=====================================");
        System.out.println("🚀 Java CI/CD Demo Application");
        System.out.println("👤 Developer : Devansh");
        System.out.println(" Environment : " + env);
        System.out.println("✅ Application Started Successfully");
        System.out.println("=====================================");
    }
}
