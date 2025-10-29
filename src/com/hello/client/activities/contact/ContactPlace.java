package com.hello.client.activities.home;

import com.google.gwt.place.shared.PlaceTokenizer;
import com.hello.client.activities.PlaceToken;
import com.hello.client.activities.basic.BasicPlace;

public class ContactPlace extends BasicPlace {
	
	public ContactPlace() {
		super();
	}
	
	@Override
	public String getToken() {
		return PlaceToken.HOME;
	}
	
	public static class Tokenizer implements PlaceTokenizer<ContactPlace> {
        @Override
        public String getToken(ContactPlace place) {
            return place.getToken();
        }

        @Override
        public ContactPlace getPlace(String token) {
            return new ContactPlace();
        }
    }
}
