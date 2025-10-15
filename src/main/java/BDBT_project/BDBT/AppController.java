package BDBT_project.BDBT;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.security.PublicKey;
import java.util.List;

@Controller
public class AppController implements WebMvcConfigurer {
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/index").setViewName("index");
        registry.addViewController("/").setViewName("index");
        registry.addViewController("/main").setViewName("main");
        registry.addViewController("/login").setViewName("login");
        registry.addViewController("/main_admin").setViewName("admin/main_admin");
        registry.addViewController("/main_user").setViewName("user/main_user");
    }
    @Controller
    public class DashboardController {
        @RequestMapping("/main")
        public String defaultAfterLogin(HttpServletRequest request) {
            if (request.isUserInRole("ADMIN")) {
                return "redirect:/main_admin";
            }
            else if (request.isUserInRole("USER")) {
                return "redirect:/main_user";
            }
            else {
                return "redirect:/index";
            }
        }
    }
    @RequestMapping(value={"/main_admin"})
    public String showAdminPage(Model model) {
        return "admin/main_admin";
    }
    @RequestMapping(value={"/main_user"})
    public String showUserPage(Model model) {
        return "user/main_user";
    }
    @RequestMapping(value={"/editKlientUser"})
    public String showUserEditPage(Model model) {
        return "user/editKlientUser";
    }

    @Autowired
    private KlientDAO dao1;
    @Autowired
    private LicznikDAO dao2;
    @Autowired
    private PracownikDAO dao3;
    @Autowired
    private UmowaDAO dao4;

    //Klienci - obsługa

    @RequestMapping("/klienci")
    public String viewKlienciPage(Model model) {
        List<Klient> listKlient = dao1.list();
        model.addAttribute("listKlient", listKlient);
        return "klienci";

    }

    @RequestMapping("/newKlienci")
    public String showNewFormKlient(Model model){
        Klient klient = new Klient();
        model.addAttribute("klient",klient);
        return "newKlienci";
    }

    @RequestMapping(value = "/saveKlient",method = RequestMethod.POST)
    public String saveKlient(@ModelAttribute("klient") Klient klient,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Dane klienta pomyślnie dodane!");
        dao1.save(klient);
        return "redirect:/klienci";
    }
    @RequestMapping("/editKlienci/{id}")
    public ModelAndView showEditFormKlienci(@PathVariable(name="id") int id){
        ModelAndView mav = new ModelAndView("editKlienci");
        Klient klient= dao1.get(id);
        mav.addObject("klient",klient);
        return mav;

    }
    @RequestMapping("/editKlientUser/")
    public ModelAndView showEditFormKlientUser(Model model){
        ModelAndView mav = new ModelAndView("user/editKlientUser");

        // Pobierz aktualnie zalogowanego użytkownika
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        String email = user.getUsername();

        // Znajdź ID właściciela na podstawie nazwy użytkownika (może być w CustomUserDetailsService)
        Klient klient = dao1.findByEmail(email);

        mav.addObject("klient",klient);
        return mav;
    }


    @RequestMapping(value = "/updateKlienci",method = RequestMethod.POST)
    public String updateKlienci(@ModelAttribute("klient") Klient klient,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Klient został pomyślnie zmodyfikowany");
        dao1.update(klient);
        return "redirect:/klienci";
    }
    @RequestMapping(value = "/updateKlienci2",method = RequestMethod.POST)
    public String updateKlienci2(@ModelAttribute("klient") Klient klient,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Pomyślnie zmodyfikowano!");
        dao1.update(klient);
        return "redirect:/main_user";
    }
    @RequestMapping(value = "/deleteKlienci/{id}")
    public String deleteKlienci(@PathVariable(name = "id") int id, RedirectAttributes redirectAttributes){
        if(dao1.check(id)){
            dao1.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Klient został pomyślnie usunięty.");
        }
        else {
            redirectAttributes.addFlashAttribute("errorMessage", "Nie udało się usunąć Klienta. Istnieje przypisana do niego umowa!");
        }


        return "redirect:/klienci";
    }


    //Liczniki - obsluga


    @RequestMapping("/liczniki")
    public String viewLicznikPage(Model model) {
        List<Licznik> listLicznik = dao2.list();
        model.addAttribute("listLicznik", listLicznik);
        return "liczniki";
    }

    @RequestMapping("/newLiczniki")
    public String showNewFormLicznik(Model model){
        Licznik licznik = new Licznik();
        model.addAttribute("licznik",licznik);
        model.addAttribute("listaUmowa", dao4.listOfUmowa());
        return "newLiczniki";
    }

    @RequestMapping(value = "/saveLicznik",method = RequestMethod.POST)
    public String saveLicznik(@ModelAttribute("licznik") Licznik licznik,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Licznik pomyślnie dodany!");
        dao2.save(licznik);
        return "redirect:/liczniki";
    }
    @RequestMapping("/editLiczniki/{id}")
    public ModelAndView showEditFormLiczniki(@PathVariable(name="id") int id){

        ModelAndView mav = new ModelAndView("editLiczniki");
        Licznik licznik= dao2.get(id);
        mav.addObject("licznik",licznik);
        mav.addObject("listaUmowa",dao4.listOfUmowa());
        return mav;

    }

    @RequestMapping(value = "/updateLiczniki",method = RequestMethod.POST)
    public String updateLiczniki(@ModelAttribute("licznik") Licznik licznik,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Licznik pomyślnie zmodyfikowany");
        dao2.update(licznik);
        return "redirect:/liczniki";
    }
    @RequestMapping(value = "/deleteLiczniki/{id}")
    public String deleteLiczniki(@PathVariable(name = "id") int id,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Licznik pomyślnie usunięty!");
        dao2.delete(id);
        return "redirect:/liczniki";
    }

    //obsluga pracownicy


    @RequestMapping("/pracownicy")
    public String viewPracownikPage(Model model) {
        List<Pracownik> listPracownik = dao3.list();
        model.addAttribute("listPracownik", listPracownik);
        return "pracownicy";
    }

    @RequestMapping("/newPracownicy")
    public String showNewFormPracownik(Model model){
        Pracownik pracownik = new Pracownik();
        model.addAttribute("pracownik",pracownik);
        return "newPracownicy";
    }

    @RequestMapping(value = "/savePracownik",method = RequestMethod.POST)
    public String savePracownik(@ModelAttribute("pracownik") Pracownik pracownik,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Dane pracownika pomyślnie dodane!");
        dao3.save(pracownik);
        return "redirect:/pracownicy";
    }
    @RequestMapping("/editPracownicy/{id}")
    public ModelAndView showEditFormPracownicy(@PathVariable(name="id") int id){
        ModelAndView mav = new ModelAndView("editPracownicy");
        Pracownik pracownik= dao3.get(id);
        mav.addObject("pracownik",pracownik);
        return mav;

    }

    @RequestMapping(value = "/updatePracownicy",method = RequestMethod.POST)
    public String updatePracownicy(@ModelAttribute("pracownik") Pracownik pracownik,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Dane pracownika pomyślnie zmodyfikowane!");
        dao3.update(pracownik);
        return "redirect:/pracownicy";
    }
    @RequestMapping(value = "/deletePracownicy/{id}")
    public String deletePracownicy(@PathVariable(name = "id") int id,RedirectAttributes redirectAttributes){
        if(dao3.check(id)){
            dao3.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Pracownik został pomyślnie usunięty.");
        }
        else {
            redirectAttributes.addFlashAttribute("errorMessage", "Nie udało się usunąć Pracownika. Istnieje przypisana do niego umowa!");
        }
        return "redirect:/pracownicy";
    }
    //obsluga Umowy

    @RequestMapping("/umowy")
    public String viewUmowaPage(Model model) {
        List<Umowa> listUmowa = dao4.list();
        model.addAttribute("listUmowa", listUmowa);
        return "umowy";
    }

    @RequestMapping("/newUmowy")
    public String showNewFormUmowa(Model model){
        Umowa umowa = new Umowa();
        model.addAttribute("umowa",umowa);
        model.addAttribute("listaKlientow", dao1.listOfKlient());
        model.addAttribute("listaPracownikow", dao3.listOfPracownik());
        return "newUmowy";
    }

    @RequestMapping(value = "/saveUmowa",method = RequestMethod.POST)
    public String saveUmowa(@ModelAttribute("umowa") Umowa umowa,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Umowa pomyślnie dodana!");
        dao4.save(umowa);
        return "redirect:/umowy";
    }
    @RequestMapping("/editUmowy/{id}")
    public ModelAndView showEditFormUmowy(@PathVariable(name="id") int id){
        ModelAndView mav = new ModelAndView("editUmowy");
        Umowa umowa= dao4.get(id);
        mav.addObject("umowa",umowa);
        mav.addObject("listaKlientow", dao1.listOfKlient());
        mav.addObject("listaPracownikow", dao3.listOfPracownik());
        return mav;

    }

    @RequestMapping(value = "/updateUmowy",method = RequestMethod.POST)
    public String updateUmowy(@ModelAttribute("umowa") Umowa umowa,RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("successMessage", "Umowa pomyślnie zmodyfikowana!");
        dao4.update(umowa);
        return "redirect:/umowy";
    }
    @RequestMapping(value = "/deleteUmowy/{id}")
    public String deleteUmowy(@PathVariable(name = "id") int id, RedirectAttributes redirectAttributes){

        if(dao4.check(id)){
            dao4.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Umowa została pomyślnie usunięta.");
        }
        else {
            redirectAttributes.addFlashAttribute("errorMessage", "Nie udało się usunąć umowy. Istnieje przypisany do niej Licznik");
        }
        return "redirect:/umowy";
    }

    @RequestMapping("/umowyUser")
    public String showumowyUser(Model model){
        //ModelAndView mav = new ModelAndView("user/umowyUser");

        // Pobierz aktualnie zalogowanego użytkownika
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        String email = user.getUsername();

        // Znajdź ID właściciela na podstawie nazwy użytkownika (może być w CustomUserDetailsService)
        Klient klient = dao1.findByEmail(email);



        List<Umowa> listUmowa = dao4.list2(klient.getNrKlienta());
        model.addAttribute("listUmowa", listUmowa);
        return "user/umowyUser";
    }

    @RequestMapping("/licznikiUser")
    public String showLicznikiUser(Model model){
        //ModelAndView mav = new ModelAndView("user/umowyUser");

        // Pobierz aktualnie zalogowanego użytkownika
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();
        String email = user.getUsername();

        // Znajdź ID właściciela na podstawie nazwy użytkownika (może być w CustomUserDetailsService)
        Klient klient = dao1.findByEmail(email);



        List<Licznik> listLicznik = dao2.list2(klient.getNrKlienta());
        model.addAttribute("listLicznik", listLicznik);
        return "user/licznikiUser";
    }




}

