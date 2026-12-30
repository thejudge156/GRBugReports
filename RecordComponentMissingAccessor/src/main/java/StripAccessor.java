import java.lang.classfile.ClassFile;
import java.lang.classfile.MethodModel;
import java.nio.file.Files;
import java.nio.file.Path;

public class StripAccessor {
    public static void main(String[] args) throws Exception {
        Path path = Path.of(args[0]);
        ClassFile classFile = ClassFile.of();
        Files.write(path, classFile.transformClass(classFile.parse(path), (builder, element) -> {
            if (element instanceof MethodModel method && method.methodName().equalsString(args[1])) {
                return;
            }
            builder.with(element);
        }));
    }
}
