package com.day38.solid;

// ISP: Split fat Worker interface into Workable and Feedable
public class IspWorkers {

    public interface Workable {
        String work();
    }

    public interface Feedable {
        String eat();
    }

    public static class HumanWorker implements Workable, Feedable {
        @Override
        public String work() {
            return "Working";
        }

        @Override
        public String eat() {
            return "Eating";
        }
    }

    public static class RobotWorker implements Workable {
        @Override
        public String work() {
            return "Automated working";
        }
    }
}
