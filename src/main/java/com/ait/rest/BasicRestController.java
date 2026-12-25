package com.ait.rest;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/formats")
public class BasicRestController {
	
	@Autowired
	private RestTemplate restTemplate;
	
	String baseUrl="https://jsonplaceholder.typicode.com/users";
	
	//json in json out
	@PostMapping(value = "/json-json",consumes = "application/json",produces = "application/json")
	public Map<String,Object> jsonToJson(@RequestBody Map<String,Object> data){
		return data;
	}
	
	//json in xml out
	@PostMapping(value = "/json-xml",consumes = "application/json",produces = "application/xml")
	public Map<String,Object> jsonToXml(@RequestBody Map<String,Object> data){
		return data;
	}
	//xml in json out
	@PostMapping(value = "/xml-json",consumes = "application/xml",produces = "application/json")
	public Map<String,Object> xmlToJson(@RequestBody Map<String,Object> data){
		return data;
	}

	//xml in xml out
	@PostMapping(value = "/xml-xml",consumes = "application/xml",produces = "application/xml")
	public Map<String,Object> xmlToXml(@RequestBody Map<String,Object> data){
		return data;
	}
	@PostMapping(value = "/both",consumes = {"application/xml","application/json"},produces = {"application/xml","application/json"})
	public Map<String,Object> xmlToXml1(@RequestBody Map<String,Object> data){
		return data;
	}
	@GetMapping("/users/{id}")
	public Map<String,Object> getUser(@PathVariable Integer id){
		String url=baseUrl+"/{id}";
	 ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class, id);
	 
		System.out.println("status: "+ response.getStatusCode());
		System.out.println("Content-Type: "+ response.getHeaders().getContentType());
		return response.getBody();
	}
	
	@GetMapping("/get-users")
	public List<Map<String,Object>> getAllUsers(){
		String url=baseUrl;
		return restTemplate.getForObject(url, List.class);
	}
	
}
