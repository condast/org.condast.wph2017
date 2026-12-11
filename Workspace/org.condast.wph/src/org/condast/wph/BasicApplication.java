package org.condast.wph;

import java.util.HashMap;
import java.util.Map;
import org.condast.js.commons.rap.NamedApplicationConfiguration;
import org.eclipse.rap.rwt.application.Application;
import org.eclipse.rap.rwt.application.Application.OperationMode;
import org.eclipse.rap.rwt.client.WebClient;
import org.osgi.service.component.annotations.Component;

//Workaround to enable access in Karaf
@Component(
	    name = "contribution",
	    service = NamedApplicationConfiguration.class,
	    property = {
	    		 "contextName=wph2017"
})
public class BasicApplication implements NamedApplicationConfiguration {

	private static final String S_ENTRY_POINT = "/home";

    public void configure(Application application) {
        Map<String, String> properties = new HashMap<String, String>();
        properties.put(WebClient.PAGE_TITLE, "World Port Hackathon 2017");
        
        application.setOperationMode( OperationMode.SWT_COMPATIBILITY );       
        application.addEntryPoint( S_ENTRY_POINT, BasicEntryPoint.class, properties);
    }

}
