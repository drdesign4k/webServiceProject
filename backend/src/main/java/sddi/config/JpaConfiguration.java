package sddi.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;

@Configuration(proxyBeanMethods = false)
public class JpaConfiguration {

    @Bean
    public static BeanPostProcessor entityManagerFactoryInterfaceConfigurer() {
        return new BeanPostProcessor() {
            @Override
            public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
                if (beanName.equals("entityManagerFactory")
                        && bean instanceof LocalContainerEntityManagerFactoryBean factory) {
                    factory.setEntityManagerFactoryInterface(EntityManagerFactory.class);
                }
                return bean;
            }
        };
    }
}
