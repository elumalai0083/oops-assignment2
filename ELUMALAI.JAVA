class OuterClass {

    private String outerMsg = "Hello from Outer Class!";

    class MemberInner {
        void show() {
            System.out.println("Member Inner: " + outerMsg);
        }
    }

    static class StaticInner {
        void show() {
            System.out.println("Static Inner: Can access only static members of OuterClass.");
        }
    }

    void localInnerDemo() {
        class LocalInner {
            void show() {
                System.out.println("Local Inner: Accessing outerMsg = " + outerMsg);
            }
        }
        LocalInner li = new LocalInner();
        li.show();
    }

    void anonymousInnerDemo() {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous Inner: Running inside an anonymous class.");
            }
        };
        r.run();
    }
}

public class InnerClassDemo {
    public static void main(String[] args) {
        System.out.println("Name: ELUMALAI M");
        System.out.println("Roll No: 2117240070083");
        System.out.println("----------------------------------");

        OuterClass outer = new OuterClass();

        OuterClass.MemberInner member = outer.new MemberInner();
        member.show();

        OuterClass.StaticInner staticInner = new OuterClass.StaticInner();
        staticInner.show();

        outer.localInnerDemo();
        outer.anonymousInnerDemo();
    }
}
