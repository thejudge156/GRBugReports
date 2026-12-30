import java.lang.reflect.RecordComponent;

public class Main {
    record Intact(String name, int value) {
    }

    record Broken(String name, int value) {
    }

    public static void main(String[] args) {
        print(Intact.class);
        print(Broken.class);
    }

    private static void print(Class<?> type) {
        for (RecordComponent component : type.getRecordComponents()) {
            System.out.println(type.getSimpleName() + "." + component.getName() + " accessor=" + component.getAccessor());
        }
    }
}
