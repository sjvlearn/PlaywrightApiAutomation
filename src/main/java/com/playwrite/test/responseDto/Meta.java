package com.playwrite.test.responseDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Meta {
    @JsonProperty("has_more")
    public String hasMore;
    @JsonProperty("next_cursor")
    public String nextCursor;
    @JsonProperty("total")
    public String total;
}
