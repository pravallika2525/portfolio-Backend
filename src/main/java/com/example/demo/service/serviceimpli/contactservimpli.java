package com.example.demo.service.serviceimpli;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.contactmodel;
import com.example.demo.repository.contactrepo;
import com.example.demo.service.contactserv;

@Service
public class contactservimpli implements contactserv {
@Autowired
contactrepo cr;
	@Override
	public contactmodel adding(contactmodel cm) {
		return cr.save(cm);
	}

}
