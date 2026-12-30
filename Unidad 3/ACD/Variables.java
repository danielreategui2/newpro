package ACD;
public class Variables {

    private Float a;
    private Float b;

    public Variables(Float a, Float b) {//Constructor
        this.a = a;
        this.b = b;
       
    }//se pierde el constructor y para mantenerlo hacemos

    public Float getA() {
        return this.a;
    }

    public void setA(Float a) {
        this.a = a;
    }

    public Float getB() {
        return this.b;
    }

    public void setB(Float b) {
        this.b = b;
    }

    public Variables() {
        this.a = 0f;
        this.b = 0f;
    }

    public Float suma() {
        return a + b;
    }
    public Float resta() {
        return a - b;
    }public Float multiplicacion() {
        return a * b;
    }
    public Float division(Float a, Float b) {
        if ( this.b != 0) {
            
            return this.a / this.b;
        } else {
            return Float.NaN;
        }
    }
}