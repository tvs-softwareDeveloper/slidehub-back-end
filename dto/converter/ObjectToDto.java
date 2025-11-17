package dto.converter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class ObjectToDto {

    private static final Logger log = LogManager.getLogger(ObjectToDto.class);

    public static <T, R> Set<R> convertSetToDTO(Set<T> objects, Supplier<R> dtoSupplier) {
        return objects.stream()
                .map(obj -> convertToDTO(obj, dtoSupplier))
                .collect(Collectors.toSet());
    }

    public static <T, R> List<R> convertListToDTO(List<T> objects, Supplier<R> dtoSupplier) {
        return objects.stream()
                .map(obj -> convertToDTO(obj, dtoSupplier))
                .collect(Collectors.toList());
    }

    public static <T, R> R convertToDTO(T entity, Supplier<R> dtoSupplier) {
        R dto = dtoSupplier.get();
        Class<?> entityClass = entity.getClass();

        for (Method setter : dto.getClass().getMethods()) {
            if (setter.getName().startsWith("set") && setter.getParameterCount() == 1) {
                String fieldName = setter.getName().substring(3);

                try {
                    Method getter = entityClass.getMethod("get" + fieldName);

                    // Type-check: komt de returntype van de getter overeen met de parameter van de setter?
                    Class<?> setterParamType = setter.getParameterTypes()[0];
                    Class<?> getterReturnType = getter.getReturnType();

                    if (setterParamType.isAssignableFrom(getterReturnType)) {
                        Object value = getter.invoke(entity);
                        setter.invoke(dto, value);
                    } else {
                        log.warn("Type mismatch: setter {} expects {}, but getter returns {}",
                                setter.getName(), setterParamType.getName(), getterReturnType.getName());
                    }

                } catch (NoSuchMethodException nsme) {
                    // getter bestaat niet – dat is oké
                    log.debug("Geen getter gevonden voor DTO veld: {}", fieldName);
                } catch (Exception e) {
                    log.error("Fout bij DTO conversie voor veld: {}", fieldName, e);
                }
            }
        }

        return dto;
    }

}