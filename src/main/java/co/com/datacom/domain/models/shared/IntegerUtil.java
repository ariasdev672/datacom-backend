package co.com.datacom.domain.models.shared;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class IntegerUtil {
    public static boolean isEmpty(Integer value) {
        return value == null || value <= 0;
    }

    public static boolean isEmpty(Integer... values) {
        boolean empty = false;
        for(Integer value : values){
            empty = empty || isEmpty(value);
        }
        return empty;
    }
}
