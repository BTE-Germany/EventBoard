package de.nudelsuppe.eventboard.data;

import com.google.gson.Gson;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class LeaderboardDataTest {
    @Test
    public void parsesIntegerAndDecimalBasePoints() {
        Gson gson = new Gson();
        LeaderboardData data = gson.fromJson(
                "{\"users\":[],\"builds\":[{\"base_points\":1},{\"base_points\":1.67}],\"points\":2.67}",
                LeaderboardData.class);

        assertEquals(1.0, data.getBuilds()[0].getBase_points(), 0.0);
        assertEquals(1.67, data.getBuilds()[1].getBase_points(), 0.0);
        assertEquals(2.67, data.getPoints(), 0.0);

        LeaderboardData roundTripped = gson.fromJson(gson.toJson(data), LeaderboardData.class);
        assertEquals(1.67, roundTripped.getBuilds()[1].getBase_points(), 0.0);

        data.getBuilds()[0].setBase_points(2.5);
        assertEquals(2.5, data.getBuilds()[0].getBase_points(), 0.0);
    }
}
