import com.ithh.config.SpringConfig33;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App33 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig33.class);
        SpringConfig33 config = context.getBean(SpringConfig33.class);
        System.out.println(config.getDog());
        System.out.println(config.getDog());
        System.out.println(config.getDog());
    }
}
