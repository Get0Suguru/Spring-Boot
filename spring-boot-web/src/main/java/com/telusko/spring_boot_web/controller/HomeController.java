package com.telusko.spring_boot_web.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

// # LAYERS  ->     we have 3 layers  controller, service, repository  layer     ||     we made seprate class for all
// in ours case that class act as the controller    ->   OK

                                                    // controller is something that is about to deal with the client request and give responses
@Controller
public class HomeController {

/*  you know we talked about returning the layout and the data in fixed places        UPDATE
    that approach we used actually returns the layout or u can say the entire page  ->   so its basically looking for the welcome to Telusko page

    # WAY 1  -> make the restController  ->  representational state transfer where u return state/data -> not the page
    # WAY 2  ->  use ResponseBody       ->      means in result response body not the page
 */

    @RequestMapping("/")                    // for that request/url do this
    @ResponseBody
    public String greet(){
        return "welcome to Telusko !!!";
    }


    // u can handle more requests in the same controller just by    ->       adding more requests as methods

    @RequestMapping("/about")
    @ResponseBody
    public String infoAboutComplay(){
        return "we are making ur chutiya we are fraud       ||    registered in 2025";
    }


}
