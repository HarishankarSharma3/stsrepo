package CodewithHarry.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import CodewithHarry.bean.LoginBean;
import CodewithHarry.bean.regBean;
import CodewithHarry.master.LocationDAo;
import CodewithHarry.master.StateDto;

@Controller
public class HomeController {

    @Autowired
   LocationDAo locationDAo;
    @Autowired
    regBean  RegBean;
    @GetMapping("/open")
    public ModelAndView openJspPage() {
        return new ModelAndView("index", "k", new LoginBean());
    }

    @PostMapping("/login")
    public String log(@ModelAttribute("k") LoginBean loginBean, ModelMap m) {
        if (!loginBean.getUid().equalsIgnoreCase(loginBean.getPass())) {
            m.addAttribute("k",new  regBean()); 
            return "reg";
        } else {
            return "fail";
        }
    }

    @ModelAttribute("stlist")
    public List<StateDto> getStateList() {
        List<StateDto> list = locationDAo.getstateList();
        System.out.println("State list size: " + list.size());
        return list;
    }
   
}
