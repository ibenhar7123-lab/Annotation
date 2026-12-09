package com.example.annotations.validation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
public class Validateur {
	 public List<String> valider(Object obj) {
	        List<String> erreurs = new ArrayList<>();
	        Class<?> clazz = obj.getClass();
	        
	        for (Field field : clazz.getDeclaredFields()) {
	            Object value = null;
	            try {
	                field.setAccessible(true);
	                value = field.get(obj);
	            } catch (IllegalAccessException e) {
	                erreurs.add("Accès refusé au champ " + field.getName());
	                continue;
	            }
	            
	            // Vérification @NotNull
	            if (field.isAnnotationPresent(NotNull.class)) {
	                if (value == null) {
	                    NotNull notNull = field.getAnnotation(NotNull.class);
	                    erreurs.add(notNull.message());
	                }
	            }
	            
	            // Vérification @Length
	            if (field.isAnnotationPresent(Length.class) && value instanceof String) {
	                Length length = field.getAnnotation(Length.class);
	                String strValue = (String) value;
	                if (strValue.length() < length.min() || strValue.length() > length.max()) {
	                    erreurs.add(length.message() + " (champ: " + field.getName() + ")");
	                }
	            }
	        }
	        return erreurs;
	    }
}
