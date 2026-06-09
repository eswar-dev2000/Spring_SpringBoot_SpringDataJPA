package com.nit.beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("bDart")
@Lazy(true)
public final class BlueDart implements ICourier {
    public BlueDart() {
    	System.out.println("BlueDart.BlueDart():: 0-param constractor");
    }
	@Override
	public String deliver(int oid) {
				return "BlueDart courier is ready to deliver "+oid+"order number products";
					
	}

}
