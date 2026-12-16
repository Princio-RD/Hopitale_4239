package mg.itu.p4239.controllers;

import com.passerelle.annotation.Controller;
import com.passerelle.annotation.Param;
import com.passerelle.annotation.Public;
import com.passerelle.annotation.Url;
import com.passerelle.mapping.ModelView;
import com.passerelle.session.Session;

import mg.itu.p4239.models.Utilisateurs;
import mg.itu.p4239.services.PatientService;
import mg.itu.p4239.services.UtilisateurService;

@Controller
public class AuthController {

    private UtilisateurService utilisateurService = new UtilisateurService();
    private PatientService patientService = new PatientService();

    @Public
    @Url("/login/form")
    public ModelView loginForm() {
        return new ModelView("login");
    }

    @Public
    @Url(value = "/login", method = "POST")
    public ModelView login(@Param("telephone") String telephone,
                           @Param("mdp") String mdp,
                           Session session) {
        Utilisateurs u = utilisateurService.authenticate(telephone, mdp);

        if (u == null) {
            ModelView mv = new ModelView("login");
            mv.addItem("error", "Telephone ou mot de passe incorrect");
            return mv;
        }

        if (!"ADMIN".equals(u.getRole())) {
            ModelView mv = new ModelView("login");
            mv.addItem("error", "Acces reserve aux administrateurs");
            return mv;
        }

        session.add("role", u.getRole());
        session.add("idPersonne", u.getIdPersonne());
        session.add("nom", u.getNom());

        ModelView mv = new ModelView("patient-list");
        mv.addItem("nom", u.getNom());
        mv.addItem("patients", patientService.getAllPatients());
        mv.addItem("message", "Bienvenue " + u.getNom());
        return mv;
    }

    @Public
    @Url("/logout")
    public ModelView logout(Session session) {
        session.clear();
        ModelView mv = new ModelView("login");
        mv.addItem("message", "Deconnexion reussie");
        return mv;
    }
}
