package org.example;


import org.springframework.context.annotation.MBeanExportConfiguration;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.context.annotation.AnnotationConfigUtils;

import javax.management.MBeanAttributeInfo;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GenericApplicationContext context = new GenericApplicationContext();
        context.registerBean(StudentRepository.class, DatabaseStudentRepository::new);
        context.registerBean(StudentService.class, () -> new StudentService(context.getBean(DatabaseStudentRepository.class)),
                beanDefinition -> { beanDefinition.setInitMethodName("customInit");});
        context.registerBean(StudentController.class, () -> new StudentController(context.getBean(StudentService.class)));


        context.registerBean("emailMessageSender", EmailMessageSender.class, EmailMessageSender::new);
        context.registerBean("smsMessageSender", SmsMessageSender.class, SmsMessageSender::new);

        AnnotationConfigUtils.registerAnnotationConfigProcessors(context);

        context.registerBean(NotificationService.class,
                () -> new NotificationService(context.getBean("emailMessageSender", MessageSender.class)));

        context.refresh();

        NotificationService service = context.getBean(NotificationService.class);
        service.notifyUser("welcome to spring");
        context.close();

    }
}
