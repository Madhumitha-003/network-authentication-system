package com.example.demo.Service;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
@Service
public class DnsService {
 private Map<String,String> dnsMap =
	            new HashMap<>();

	    public DnsService() {

	        dnsMap.put("google.com","142.250.182.14");
	        dnsMap.put("github.com","140.82.121.4");
	        dnsMap.put("spring.io","104.18.42.155");
	    }

	    public String resolve(String domain) {

	        return dnsMap.getOrDefault(
	                domain,
	                "Domain Not Found");
	    }
	}

