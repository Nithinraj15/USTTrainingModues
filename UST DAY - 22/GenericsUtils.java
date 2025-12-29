import java.util.List;
import java.util.Comparator;
import java.util.Optional;
import java.util.Arrays;
import java.util.Collections;

public class GenericsUtils {
	public static <T> Optional<T> findMax(List<? extends T> elements, Comparator<? super T> comparator) {
		if(list == null || list.isEmpty()){
			return Optional.empty();
		}
        T maxElement = null;
        for(T elements : list){
            if(elements == null){
                return Optional.empty();
            }
        }
        if(maxElement == null || Comparator.compare(elements,maxElement)){
            maxElement = elements;
        }
        return Optional.ofNullable(maxElement);
		// Your code here
	}
}