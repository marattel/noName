package libs.math;

import libs.math.LinearAlgebra.Matrix4x4;
import libs.math.LinearAlgebra.Vector3D;
import libs.utils.MyStringBuilder;

public class Camera {
    Vector3D eye;
    Vector3D target;
    Vector3D upForCamera;
    float fov;
    float aspectRatio;
    float farPlane;
    float nearPlane;
    Matrix4x4 matrixT;
    Vector3D X;
    Vector3D Y;
    Vector3D Z;
    Matrix4x4 matrixP;
    Matrix4x4 lookAtMatrix;
    Matrix4x4 projectionMatrix;

    public Camera(Vector3D eye, Vector3D target, Vector3D upForCamera, float fov, float aspectRatio, float nearPlane, float farPlane) {
        this.eye = eye;
        this.target = target;
        this.upForCamera = upForCamera;
        this.fov = fov;
        this.aspectRatio = aspectRatio;
        this.farPlane = farPlane;
        this.nearPlane = nearPlane;

        calculateMatrixT();
        calculateXYZ();
        calculateMatrixP();
        calculateLookAtMatrix();
        calculateProjectionMatrix();
    }

    public Camera(Vector3D eye, Vector3D target, Vector3D upForCamera){
        this.eye = eye;
        this.target = target;
        this.upForCamera = upForCamera;
        this.fov = MyMath.toRadians(50);
        this.aspectRatio = 800.0f / 600.0f;
        this.farPlane = 100f;
        this.nearPlane = 0.1f;

        calculateMatrixT();
        calculateXYZ();
        calculateMatrixP();
        calculateLookAtMatrix();
        calculateProjectionMatrix();
    }

    public void setEye(Vector3D eye){
        this.eye = eye;
        calculateMatrixT();
        calculateXYZ();
        calculateMatrixP();
        calculateLookAtMatrix();
    }

    public void setTarget(Vector3D target){
        this.target = target;
        calculateXYZ();
        calculateMatrixP();
        calculateLookAtMatrix();
    }

    public void setUpForCamera(Vector3D upForCamera){
        this.upForCamera = upForCamera;
        calculateVectorX();
        calculateVectorY();
        calculateMatrixP();
        calculateLookAtMatrix();
    }

    public void setFov(float fov){
        this.fov = fov;
        calculateProjectionMatrix();
    }

    public void setAspectRatio(float aspectRatio){
        this.aspectRatio = aspectRatio;
        calculateProjectionMatrix();
    }

    public void setFarPlane(float farPlane){
        this.farPlane = farPlane;
        calculateProjectionMatrix();
    }

    public void setNearPlane(float nearPlane){
        this.nearPlane = nearPlane;
        calculateProjectionMatrix();
    }

    public Vector3D getEye() {
        return eye;
    }

    public Matrix4x4 getProjectionMatrix() {
        return projectionMatrix;
    }

    public Matrix4x4 getLookAtMatrix(){
        return lookAtMatrix;
    }



    private void calculateMatrixT() {
        this.matrixT =  new Matrix4x4(new float[][]{
                {1, 0, 0, -eye.getX()},
                {0, 1, 0, -eye.getY()},
                {0, 0, 1, -eye.getZ()},
                {0, 0, 0, 1},
        });
    }


    private void calculateVectorZ() {
        this.Z = target.subtract(eye).normalization();
    }

    private void calculateVectorX() {
        this.X = upForCamera.crossProduct(Z).normalization();
    }

    private void calculateVectorY() {
        this.Y = Z.crossProduct(X).normalization();
    }

    private void calculateXYZ() {
        calculateVectorZ();
        calculateVectorX();
        calculateVectorY();
    }

    private void calculateMatrixP() {
        this.matrixP =  new Matrix4x4(new float[][]{
                {X.getX(), X.getY(), X.getZ(), 0},
                {Y.getX(), Y.getY(), Y.getZ(), 0},
                {Z.getX(), Z.getY(), Z.getZ(), 0},
                {0, 0, 0, 1},
        });
    }

    public void calculateLookAtMatrix() {
        this.lookAtMatrix = matrixP.multiply(matrixT);
    }

    public void calculateProjectionMatrix(){
        this.projectionMatrix = new Matrix4x4(new float[][]{
                {(float) (1 / (Math.tan(fov) * aspectRatio)), 0, 0, 0},
                {0, (float) (1 / Math.tan(fov)), 0, 0},
                {0, 0, (farPlane + nearPlane) / (farPlane - nearPlane), (2 * farPlane * nearPlane) / (nearPlane - farPlane)},
                {0, 0, 1, 0},
        });
    }

    @Override
    public String toString() {
        MyStringBuilder myStringBuilder = new MyStringBuilder("camera info:\neye: ");
        myStringBuilder.add(this.eye);
        myStringBuilder.add("\ntarget: ");
        myStringBuilder.add(this.target);
        myStringBuilder.add("\nupForCamera: ");
        myStringBuilder.add(this.upForCamera);
        myStringBuilder.add("\nfov: ");
        myStringBuilder.add(this.fov);
        myStringBuilder.add("\naspectRatio: ");
        myStringBuilder.add(this.aspectRatio);
        myStringBuilder.add("\nfarPlane: ");
        myStringBuilder.add(this.farPlane);
        myStringBuilder.add("\nnearPlane: ");
        myStringBuilder.add(this.nearPlane);
        myStringBuilder.add("\nmatrixT:\n");
        myStringBuilder.add(this.matrixT);
        myStringBuilder.add("\nX: ");
        myStringBuilder.add(this.X);
        myStringBuilder.add("\nY: ");
        myStringBuilder.add(this.Y);
        myStringBuilder.add("\nZ: ");
        myStringBuilder.add(this.Z);
        myStringBuilder.add("\nmatrixP:\n");
        myStringBuilder.add(this.matrixP);
        myStringBuilder.add("\nlookAtMatrix:\n");
        myStringBuilder.add(this.lookAtMatrix);
        myStringBuilder.add("\nprojectionMatrix:\n");
        myStringBuilder.add(this.projectionMatrix);
        return myStringBuilder.toString();
    }
}
