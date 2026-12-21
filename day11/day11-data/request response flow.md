What happens internally @ web app startup ?
1. WC starts the life cycle
- D.S (web.xml- WEB-INF)
-> D.S init() -> starts SC (spring-servlet.xml : WEB-INF)
-> SC scans the base package (eg. com.jobportal) for spring beans
- HomeController 
- SC adds the entry in H.M (HandlerMapping)
Key - GET /
Value- HomeController.renderHomePage
-> Configures ViewResolver spring bean
-> prefix , suffix
AVN = prefix+LVN+suffix

Request Response Flow
1. Request URL
GET http://host:port/spring-mvc/
-> D.S -> key (GET /) -> H.M
-> not null (HomeController.renderHomePage) -> D.S
-> D.S invokes the method -> Handler -> LVN -> D.S
-> D.S -> LVN -> V.R -> AVN -> D.S
-> D.S checks for results (represented by Model Attributes)
->  absent -> forwards the request to view layer(JSP) -> render HTML
-> Control back to D.S -> renders the resp 


2. Request URL
GET http://host:port/spring-mvc/test/test1
-> D.S -> key (GET /test/test1) -> H.M
-> not null (testController.testModelAndView) -> ModelAndView -> D.S
-> D.S invokes the method -> Handler -> LVN -> D.S
-> D.S -> LVN -> V.R -> AVN -> D.S
-> D.S checks for results (represented by Model Attributes)
->  present -> adds model attibute under request scope
-> forwards the request to view layer(JSP) -> render HTML (EL syntax)
-> Control back to D.S -> renders the resp 


3. Request URL
GET http://host:port/spring-mvc/test/test2
-> D.S -> key (GET /test/test2) -> H.M
-> not null (testController.testModelMap)
-> D.S
-> D.S invokes the method -> Handler with D.I (empty model map)
-> add model attribute
-> Handler -> LVN : explicitly  & SC sends implicitly model map -> D.S

-> D.S -> LVN -> V.R -> AVN -> D.S
-> D.S checks for results (represented by Model Attributes- model map)
->  present -> adds model attibutes under request scope
-> forwards the request to view layer(JSP) -> render HTML (EL syntax)
-> Control back to D.S -> renders the resp 








