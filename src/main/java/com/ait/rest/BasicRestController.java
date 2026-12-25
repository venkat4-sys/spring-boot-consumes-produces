package com.ait.rest;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/formats")
public class BasicRestController {
	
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
}
