public class unit3lab {public class unit3Lab {


    public static void main(String[] args) {
        System.out.println(classifyTriangle(3, 4, 5));
        System.out.println(classifyTriangle(5, 5, 5));
        System.out.println(classifyTriangle(2, 2, 5));
        System.out.println(classifyTriangle(5, 5, 8));
        System.out.println(classifyTriangle(6, 8, 10));
    }

    public static String classifyTriangle(int a, int b, int c) {
        if (!(a + b > c && a + c > b && b + c > a)) {
            return "Not a valid triangle";
        }

        String sideType;
        if (a == b && b == c) {
            sideType = "Equilateral";
        } else if (a == b || b == c || a == c) {
            sideType = "Isosceles";
        } else {
            sideType = "Scalene";
        }

        int a2 = a * a;
        int b2 = b * b;
        int c2 = c * c;

        String angleType;
        if (a2 + b2 == c2 || a2 + c2 == b2 || b2 + c2 == a2) {
            angleType = "Right";
        } else if (a2 + b2 < c2 || a2 + c2 < b2 || b2 + c2 < a2) {
            angleType = "Obtuse";
        } else {
            angleType = "Acute";
        }

        return sideType + " " + angleType + " Triangle";
    }
}}


