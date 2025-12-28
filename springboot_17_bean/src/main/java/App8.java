import com.ithh.config.SpringConfig8;
import com.ithh.service.impl.BookServiceImpl1;
import com.ithh.service.impl.BookServiceImpl2;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App8 {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig8.class);
        //context.registerBean("bookServiceImpl", BookServiceImpl2.class);
        BookServiceImpl1 impl1 = context.getBean("bookServiceImpl", BookServiceImpl1.class);
        impl1.print();
    }
}
