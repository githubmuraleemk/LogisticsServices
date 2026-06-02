package com.logistics.parcel.util;

import java.util.*;

public class ParcelStateMachine {

	/*
	private static final Map<String, List<String>> transitions = new HashMap<>();
    
    static {

        transitions.put("BOOKED", List.of("IN_TRANSIT"));

        transitions.put("IN_TRANSIT", List.of(
                "ARRIVED_REGIONAL",
                "ARRIVED_DESTINATION",
                "IN_DEST_BRANCH"
        ));

        transitions.put("ARRIVED_REGIONAL", List.of(
                "IN_TRANSIT" // move to destination regional
        ));

        // ✅ UPDATED
        transitions.put("ARRIVED_DESTINATION", List.of(
                "IN_TRANSIT"      // 🔥 NEW (dispatch to branch)
                
        ));

        transitions.put("IN_DEST_BRANCH", List.of(
                "OUT_FOR_DELIVERY"
        ));

        transitions.put("OUT_FOR_DELIVERY", List.of(
                "DELIVERED",
                "CUSTOMER_PICKUP"
        ));

        transitions.put("DELIVERED", List.of()); // terminal state
    }    

    public static boolean isValidTransition(String current, String next) {
        return transitions.getOrDefault(current, Collections.emptyList())
                .contains(next);
    }
    */
	
	private static final Map<String, List<String>>
    transitions = new HashMap<>();

static {

// -----------------------------------------
// Parcel Booking
// -----------------------------------------

transitions.put(
        "BOOKED",

        List.of(
                "IN_TRANSIT_TO_REGIONAL"
        )
);

// -----------------------------------------
// Branch -> Origin Regional
// -----------------------------------------

transitions.put(
        "IN_TRANSIT_TO_REGIONAL",

        List.of(
                "ARRIVED_AT_REGIONAL"
        )
);

// -----------------------------------------
// Arrived Origin Regional
// -----------------------------------------

transitions.put(
        "ARRIVED_AT_REGIONAL",

        List.of(
                "IN_TRANSIT_TO_DESTINATION_REGION"
        )
);

// -----------------------------------------
// Origin Regional -> Destination Regional
// -----------------------------------------

transitions.put(
        "IN_TRANSIT_TO_DESTINATION_REGION",

        List.of(
                "ARRIVED_AT_DESTINATION_REGION"
        )
);

// -----------------------------------------
// Arrived Destination Regional
// -----------------------------------------

transitions.put(
        "ARRIVED_AT_DESTINATION_REGION",

        List.of(
                "IN_TRANSIT_TO_BRANCH"
        )
);

// -----------------------------------------
// Destination Regional -> Destination Branch
// -----------------------------------------

transitions.put(
        "IN_TRANSIT_TO_BRANCH",

        List.of(
                "ARRIVED_AT_BRANCH"
        )
);

// -----------------------------------------
// Arrived Destination Branch
// -----------------------------------------

transitions.put(
        "ARRIVED_AT_BRANCH",

        List.of(
                "OUT_FOR_DELIVERY",
                //"CUSTOMER_PICKUP"
                "DELIVERED"          // Customer Pickup
        )
);

// -----------------------------------------
// Out For Delivery
// -----------------------------------------

transitions.put(
        "OUT_FOR_DELIVERY",

        List.of(
                "IN_TRANSIT_DOOR_DELIVERY",
                "DELIVERED"
        )
);

transitions.put(
	    "IN_TRANSIT_DOOR_DELIVERY",
	    List.of(
	        "DELIVERED"
	    )
	);

// -----------------------------------------
// Terminal States
// -----------------------------------------

transitions.put(
        "DELIVERED",

        List.of()
);

transitions.put(
        "CUSTOMER_PICKUP",

        List.of()
);
}

public static boolean isValidTransition(
    String current,
    String next) {

return transitions
        .getOrDefault(
                current,
                Collections.emptyList()
        )
        .contains(next);
}
    
    
}