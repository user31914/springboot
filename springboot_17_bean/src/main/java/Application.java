import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        Object cat = context.getBean("cat");
        System.out.println(cat);

        Object datasource = context.getBean("datasource");
        System.out.println(datasource);
    }
}
