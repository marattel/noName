package libs.math;

public class MyMath {
    private static final float eps = 1e-9f;

    public static float abs(float a){
        if (a < 0){
            return -a;
        }
        return a;
    }


    public static boolean floatIsNotZero(float a){
        return abs(a) > eps;
    }


    public static boolean floatIsZero(float a){
        return abs(a) < eps;
    }

    public static float toDegree(float radicals){
        return radicals * 180.0f / (float)Math.PI;
    }

    public static float toRadians(float degree){
        return (float) Math.PI * degree / 180;
    }
}
