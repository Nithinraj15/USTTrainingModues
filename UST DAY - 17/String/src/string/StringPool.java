package string;

class StringPool {
    public static void main(String args[]){
        //The String is declared as Refference Value
        String s1 = "Hello";
        String s2 = "Hello";
        // The String is created as object
        String s3 = new String("Hello");
        String s4 = new String("Hello");
        String s5 = "World";
        // Concatenating the String "He" + "llo"
        String s6 = "He" + "llo";
        // the intern() it is used to add the String in String pool automatically
        String s7 = "Hello".intern();
        String s8 = new String("Hello").intern();
        // Some of the operation based on the == and equals()
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
        System.out.println(s3 == s4);
        System.out.println(s3.equals(s4));
        System.out.println(s1 == s6);
        System.out.println(s1 == s7);
        System.out.println(s3 == s7);
        System.out.println(s1 == s8);
        System.out.println(s7 == s8);
        // the == is used to compare the reference equality of the two String
        // equals() is used to compare the content equality of the two string
        // 1. `==` compares **reference equality**: It checks if two references point to the **same memory location**.
        // 2. `.equals()` compares **content equality**: It checks if the **contents** of the two strings are the same.
        // 3. String literals are automatically placed in the **String Pool**. This means that any time a string literal is used, Java checks the pool for an existing reference and reuses it.
        // 4. When using `new String("Hello")`, it creates a new object on the **heap**, and it does **not** use the String Pool. So, `s3` and `s4` are new objects, and they do not refer to the same memory location as `"Hello"` in the pool.
        // 5. The `intern()` method ensures that a string is added to the **String Pool** (if it's not already there) and returns the reference to the pooled version of the string. This is why `s7` and `s8` point to the same object as `s1` (the interned `"Hello"`).
        // 6. **String concatenation** with constants (e.g., `"He" + "llo"`) is resolved at **compile-time**, so `s6` will refer to the same string literal `"Hello"` in the pool.
    }
}

