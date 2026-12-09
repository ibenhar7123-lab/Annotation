package exercice_pratique;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class LoggerProxy implements InvocationHandler {

    private static final DateTimeFormatter HEURE = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private final Object cible;

    private LoggerProxy(Object cible) {
        this.cible = cible;
    }

   
    @SuppressWarnings("unchecked")
    public static <T> T creer(T cible, Class<T> interfaceCible) {
        return (T) Proxy.newProxyInstance(
                interfaceCible.getClassLoader(),
                new Class<?>[] { interfaceCible },
                new LoggerProxy(cible));
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
       
        Method methodeReelle = cible.getClass().getMethod(method.getName(), method.getParameterTypes());
        Loggable loggable = methodeReelle.getAnnotation(Loggable.class);

        if (loggable == null) {
            return appeler(method, args); 
        }

        String prefix = loggable.prefix();
        System.out.println("[" + prefix + "] " + LocalTime.now().format(HEURE)
                + " -> appel de " + method.getName() + Arrays.toString(args == null ? new Object[0] : args));

        long debut = System.currentTimeMillis(); 
        try {
            return appeler(method, args);
        } finally {
            long fin = System.currentTimeMillis();
            System.out.println("[" + prefix + "] " + LocalTime.now().format(HEURE)
                    + " <- " + method.getName() + " terminée en " + (fin - debut) + " ms");
        }
    }

    private Object appeler(Method method, Object[] args) throws Throwable {
        try {
            return method.invoke(cible, args);
        } catch (InvocationTargetException e) {
            throw e.getCause(); 
        }
    }
}

