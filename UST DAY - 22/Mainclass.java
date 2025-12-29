// Implement a generic utility method `findMax` that takes a list of elements and a `Comparator` as input, and returns the maximum element. The method signature should use appropriate wildcards to allow lists of any type that is a subtype of `T` to be passed, where `T` is the type being compared. Handle nulls gracefully in the input list (e.g., by using a null-safe comparator if provided, or consider them smaller if no specific null handling is given for the comparator). Return an `Optional` to represent cases of empty lists.
class Mainclass {
    import java.util.Comparator;
    import java.util.List;
    import java.util.Optional;

    public static <T> Optional<T> findMax(List<? extends T> list, Comparator<? super T> comparator) {
        if (list == null || list.isEmpty()) {
            return Optional.empty();
        }

        T maxElement = null;
        for (T element : list) {
            if (element == null) {
                continue; // Skip nulls
            }
            if (maxElement == null || comparator.compare(element, maxElement) > 0) {
                maxElement = element;
            }
        }

        return Optional.ofNullable(maxElement);
    }
}