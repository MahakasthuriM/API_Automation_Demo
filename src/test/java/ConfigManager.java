import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Properties;

public class ConfigManager {

    public static Properties p = new Properties();

    static {
        try {
            String filePath = System.getProperty("user.dir") + "/src/test/Re/config.properties";
            FileInputStream fi = new FileInputStream(filePath);
            p.load(fi);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file", e);

        }
    }

    public static String getBaseURl() {
        return p.getProperty("BaseURl");


    }

    public static void setOTP(String OTP) {
       try {
           String filePath1 = System.getProperty("user.dir") + "/src/test/Re/config.properties";
           p.setProperty("otp", OTP);
           FileOutputStream out = new FileOutputStream(filePath1);
      p.store(out,"updated otp");
       }
       catch (Exception e){
           throw new RuntimeException("test"+e);
       }
    }

    public static String getOTP() {
        return p.getProperty("otp");
    }
}


