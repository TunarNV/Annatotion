import java.lang.reflect.Field;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        User user = new User();
        Class<?> userReflection = user.getClass();

        for(Field field : userReflection.getDeclaredFields()){
            if(field.isAnnotationPresent(DefaultValue.class)){
                DefaultValue defaultValue = field.getAnnotation(DefaultValue.class);
                field.setAccessible(true);
                field.set(user, defaultValue.value());
                System.out.println(field.getName() + " -> " + field.get(user));
            }
        }



    }
}