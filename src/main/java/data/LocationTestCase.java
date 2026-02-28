package data;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LocationTestCase {

    private final String area;
    private final int expectedMinResults;
}