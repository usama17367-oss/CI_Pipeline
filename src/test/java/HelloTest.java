import com.example.HelloWorld;
import org.junit.Test;
import static org.junit.Assert.*;

public class HelloTest {
    public void testMessage(){
        assertEquals("Hello From jenkins pipeline",HelloWorld.message());
    }
}
