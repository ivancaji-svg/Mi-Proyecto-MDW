package com.utp.ventasMVC;
import com.utp.ventasMVC.jwt.JwtService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
@SpringBootApplication
public class VentasMvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(VentasMvcApplication.class, args);
//        PasswordEncoder pe = new BCryptPasswordEncoder();
//        System.out.println(pe.encode("1234"));
    }
    @Bean
    CommandLineRunner prueba(JwtService jwt)
    {
        return args -> {
            String token=jwt.generarToken("admin");
            System.out.println(token);
        };

    }

}