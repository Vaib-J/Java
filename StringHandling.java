public class StringHandling {
    public static void main(String[] args) {
        char[] chars = {'a', 'b', 'c'};
        String s = new String(chars);
        System.out.println(s);

        char[] c = {'J', 'A', 'V', 'A'};
        String s1 = new String(c);
        String s2 = new String(s1);
        System.out.println(s1);
        System.out.println(s2);

        byte[] ascii = {65, 66, 67, 68, 69, 70};
        String s11 = new String(ascii);
        System.out.println(s11);

        String s12 = new String(ascii, 2, 3);
        System.out.println(s12);

        //Similar for  StringBuilder
        StringBuffer sb = new StringBuffer("AB");
        String sbs = new String(sb);
        System.out.println(sbs);

        System.out.println(s1.length());
        System.out.println(s12.length());
        
        // Character Extraction 

        char ch;
        ch = "abc".charAt(1);
        System.out.println(ch);

        String ls = "This is a demo for the getchars method.";
        int start = 10;
        int end = 14;
        char[] buf = new char[4];
        ls.getChars(start, end, buf, 0);
        System.out.println(buf);
        byte[] buf2 = new byte[4];

        ls.getBytes(start, end, buf2, 0);
        System.out.println(buf2[1]);
        char[] chlist = ls.toCharArray();
        System.out.println(chlist);

        //String Comparisons 

        String ss1 = "Hello";
        //String ss2 = "World";
        String ss3 = "Hello";
        String ss4 = "HELLO";
        System.out.println(ss1.equals(ss3));
        System.out.println(ss1.equalsIgnoreCase(ss4));

        //Region Matches 
        System.out.println(ss1.regionMatches(1, ss3, 1, 2));

        // startsWith() and endsWith() 

        System.out.println("Foobar".startsWith("Foo"));
        System.out.println("Foobar".startsWith("bar"));
        System.out.println("Foobar".endsWith("bar"));

        //Equals and == 
        System.out.println(ss1.equals(ss3));
        System.out.println(ss1 == ss3);

        //Compare String
        //Comparable<T> interface
        String[] arr = {
            "Now", "is", "the", "time", "for", "all", "good", "men", 
            "to", "come", "to", "the", "aid", "of", "their", "country"
        };
        
        for(int j = 0; j < arr.length; j++) { 
            for(int i = j + 1; i < arr.length; i++) { 
                if(arr[i].compareTo(arr[j]) < 0) {
                    String t = arr[j]; 
                    arr[j] = arr[i]; 
                    arr[i] = t; 
                } 
            }
            System.out.println(arr[j]); 
        }
       
        //Searching Strings
        String ls1 = "Now is the time for all good men " + 
               "to come to the aid of their country.";
        System.out.println(ls1);
        System.out.println(s.indexOf('t'));
        System.out.println(ls1.indexOf("come"));
        System.out.println(ls1.lastIndexOf('o'));
        System.out.println(ls1.lastIndexOf("to"));

        //Substring
        String subs = "Hello, World";
        System.out.println(subs.substring(0,5));

        //Concat 
        String subs2 = "JAVA";
        System.out.println(subs.concat(subs2));

        //replace 
        System.out.println(subs.replace("World", "Vaibhav"));
        
        String trims = "    Hello, world    ";
        System.out.println(trims.trim());
        System.out.println(trims.strip());

        System.out.println(String.valueOf(arr));
        //Changing tthe case of characters within a string

        String change = "This is a test";
        System.out.println("original::" + change);
        System.out.println(change.toUpperCase());
        System.out.println(change.toLowerCase());

        System.out.println(String.join(", ",change, trims));

        //String Buffer
        StringBuffer strb = new StringBuffer("Hello");
        // len and capacity
        System.out.println(strb.length());
        System.out.println(strb.capacity());

        StringBuffer sb21 = new StringBuffer("Hello"); 
        System.out.println("buffer before = " + sb21); 
        System.out.println("charAt(1) before = " + sb21.charAt(1)); 
        sb21.setCharAt(1, 'i'); 
        sb21.setLength(2); 
        System.out.println("buffer after = " + sb21); 
        System.out.println("charAt(1) after = " + sb21.charAt(1));
        
        //getChars() similar to string getChars

        String st;
        int ab = 42;
        StringBuffer stb = new StringBuffer(40);
        st = stb.append("a = ").append(ab).append("!").toString();
        System.out.println(st);
        
        StringBuffer stb2 = new StringBuffer("I JAVA!");
        stb2.insert(2, "like ");
        System.out.println(stb2);

        System.out.println(stb2.reverse());
    }

}
