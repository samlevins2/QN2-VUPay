/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vupay;

/**
 * VUCourses represents a Course/Module entity at Victoria University.
 * Demonstrates OOP by using encapsulation (private fields) and controlled access (getters).
 */
public class VUCourses {

    // ---- Instance variables (encapsulated data) ----
    private String moduleName;   // e.g., "BSc. Software Engineering"
    private String moduleCode;   // e.g., "BSF"
    private int tuition;         // e.g., 900000

    /**
     * Constructor: initializes a VUCourses object with complete details.
     * @param moduleName name of the course/module
     * @param moduleCode short code of the module
     * @param tuition tuition in UGX
     */
    public VUCourses(String moduleName, String moduleCode, int tuition) {
        this.moduleName = moduleName;
        this.moduleCode = moduleCode;
        this.tuition = tuition;
    }

    // ---- Getters (controlled access to private fields) ----
    public String getModuleName() {
        return moduleName;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public int getTuition() {
        return tuition;
    }

    /**
     * Returns a well-formatted string for printing course details.
     */
    @Override
    public String toString() {
        return "Module: " + moduleName
                + "\nModule Code: " + moduleCode
                + "\nTuition: UGX " + String.format("%,d", tuition);
    }
}