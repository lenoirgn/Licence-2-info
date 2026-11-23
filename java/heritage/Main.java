class A {

    public void f() {
        System.out.println("A.f");
        this.k();
    }

    public void g() {
        System.out.println("A.g");
        this.h();
    }

    public void h() {
        System.out.println("A.h");
    }

    public void k() {
        System.out.println("A.k");
    }
}

class B extends A {

    @Override
    public void h() {
        System.out.println("B.h");
    }

    @Override
    public void k() {
        System.out.println("B.k");
        this.g();
    }
}

class C extends B {

    @Override
    public void h() {
        System.out.println("C.h");
    }

    @Override
    public void k() {
        System.out.println("C.k");
        super.k();
    }
}

class D extends C {

    @Override
    public void f() {
        System.out.println("D.f");
        super.f();
    }

    @Override
    public void g() {
        System.out.println("D.g");
    }

    @Override
    public void h() {
        System.out.println("D.h");
    }
}

public class Main {

    public static void main(String[] args) {

        A a;

        System.out.println("----------");
        a = new B();
        a.f();

        System.out.println("----------");
        a = new D();
        a.f();

        System.out.println("----------");
        ((A) new C()).h();
    }
}
