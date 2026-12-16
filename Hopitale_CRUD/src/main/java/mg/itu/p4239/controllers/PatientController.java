package mg.itu.p4239.controllers;

import com.passerelle.annotation.Controller;
import com.passerelle.annotation.Param;
import com.passerelle.annotation.Role;
import com.passerelle.annotation.Url;
import com.passerelle.mapping.ModelView;
import com.passerelle.session.Session;

import mg.itu.p4239.models.Patients;
import mg.itu.p4239.services.PatientService;

@Controller
@Role("ADMIN")
public class PatientController {

    private PatientService patientservice = new PatientService();

    @Url("/patients")
    public ModelView showAllPatient(Session session) {
        ModelView mv = new ModelView("patient-list");
        mv.addItem("patients", patientservice.getAllPatients());
        mv.addItem("nom", session.get("nom"));
        return mv;
    }

    @Url("/patients/new")
    public ModelView formNew() {
        ModelView mv = new ModelView("patient-form");
        mv.addItem("patient", new Patients());
        mv.addItem("mode", "create");
        return mv;
    }

    @Url("/patients/edit")
    public ModelView formEdit(@Param("id") Integer id) {
        ModelView mv = new ModelView("patient-form");
        Patients patient = (id == null) ? null : patientservice.getPatientById(id);
        if (patient == null) {
            mv = new ModelView("patient-list");
            mv.addItem("patients", patientservice.getAllPatients());
            mv.addItem("error", "Patient introuvable");
            return mv;
        }
        mv.addItem("patient", patient);
        mv.addItem("mode", "edit");
        return mv;
    }

    @Url(value = "/patients/save", method = "POST")
    public ModelView save(@Param("patient") Patients patient) {
        ModelView mv = new ModelView("patient-list");
        try {
            if (patient.getIdPatient() > 0) {
                patientservice.updatePatient(patient);
                mv.addItem("message", "Patient modifie");
            } else {
                patientservice.addPatient(patient);
                mv.addItem("message", "Patient ajoute");
            }
        } catch (Exception e) {
            mv.addItem("error", "Erreur : " + e.getMessage());
        }
        mv.addItem("patients", patientservice.getAllPatients());
        return mv;
    }

    @Url("/patients/delete")
    public ModelView delete(@Param("id") Integer id) {
        ModelView mv = new ModelView("patient-list");
        if (id == null) {
            mv.addItem("error", "Identifiant du patient manquant");
            mv.addItem("patients", patientservice.getAllPatients());
            return mv;
        }
        try {
            patientservice.deletePatient(id);
            mv.addItem("message", "Patient supprime");
        } catch (Exception e) {
            mv.addItem("error", "Erreur : " + e.getMessage());
        }
        mv.addItem("patients", patientservice.getAllPatients());
        return mv;
    }
}
