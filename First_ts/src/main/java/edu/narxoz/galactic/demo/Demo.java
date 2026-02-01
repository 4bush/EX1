package edu.narxoz.galactic.demo;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Demo {
    public static void main(String[] args) {
        Planet earth = new Planet("Earth", 0, 0, "Nitrogen-Oxygen");
        Planet mars = new Planet("Mars", 100, 100, "Carbon Dioxide");
        Cargo heavyCargo = new Cargo(150, "Heavy machinery");
        LightDrone lightDrone = new LightDrone("LD-001", 100); // max 100kg
        HeavyDrone heavyDrone = new HeavyDrone("HD-001", 200); // max 200kg
        DeliveryTask task = new DeliveryTask(earth, mars, heavyCargo);
        Dispatcher dispatcher = new Dispatcher();
        Result assignFail = dispatcher.assignTask(task, lightDrone);
        System.out.println("Assign to LightDrone: " + (assignFail.ok() ? "Success" : "Failure - " + assignFail.reason()));
        Result assignSuccess = dispatcher.assignTask(task, heavyDrone);
        System.out.println("Assign to HeavyDrone: " + (assignSuccess.ok() ? "Success" : "Failure - " + assignSuccess.reason()));
        double estTime = task.estimateTime();
        System.out.println("Estimated time: " + estTime + " minutes");
        Result complete = dispatcher.completeTask(task);
        System.out.println("Completion: " + (complete.ok() ? "Success" : "Failure - " + complete.reason()));
        System.out.println("Final drone status: " + heavyDrone.getStatus());
        System.out.println("Final task state: " + task.getState());
    }
}