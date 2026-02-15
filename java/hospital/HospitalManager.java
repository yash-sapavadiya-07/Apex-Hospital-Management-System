package hospital;

import java.util.ArrayList;
import java.util.List;

public class HospitalManager {
    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Appointment> appointments;
    private int appointmentIdCounter = 1;

    public HospitalManager() {
        this.patients = new ArrayList<>();
        this.doctors = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void addPatient(Patient patient) {
        if (findPatientById(patient.getId()) != null) {
            System.out.println("Error: Patient with ID " + patient.getId() + " already exists.");
            return;
        }
        patients.add(patient);
        System.out.println("Patient added successfully.");
    }

    public void addDoctor(Doctor doctor) {
        if (findDoctorById(doctor.getId()) != null) {
            System.out.println("Error: Doctor with ID " + doctor.getId() + " already exists.");
            return;
        }
        doctors.add(doctor);
        System.out.println("Doctor added successfully.");
    }

    public void scheduleAppointment(int patientId, int doctorId, String date) {
        Patient patient = findPatientById(patientId);
        Doctor doctor = findDoctorById(doctorId);

        if (patient != null && doctor != null) {
            Appointment appointment = new Appointment(appointmentIdCounter++, patientId, doctorId, date);
            appointments.add(appointment);
            System.out.println("Appointment scheduled successfully: " + appointment);
        } else {
            System.out.println("Invalid Patient ID or Doctor ID.");
        }
    }

    public void viewPatients() {
        System.out.println("\n--- List of Patients ---");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    public void viewDoctors() {
        System.out.println("\n--- List of Doctors ---");
        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }

    public void viewAppointments() {
        System.out.println("\n--- List of Appointments ---");
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    private Patient findPatientById(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private Doctor findDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}
