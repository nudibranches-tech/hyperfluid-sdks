// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BifrostTopResponse {
    @JsonProperty("dimension")
    private TopDimension dimension;

    @JsonProperty("end")
    private Long end;

    @JsonProperty("range")
    private String range;

    @JsonProperty("rows")
    private List<BifrostTopRowDto> rows;

    @JsonProperty("start")
    private Long start;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostTopResponse() {}

    private BifrostTopResponse(Builder builder) {
        this.dimension = builder.dimension;
        this.end = builder.end;
        this.range = builder.range;
        this.rows = Utils.copyList(builder.rows);
        this.start = builder.start;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostTopResponse}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.dimension = dimension;
        builder.end = end;
        builder.range = range;
        builder.rows = Utils.mutableList(rows);
        builder.start = start;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dimension} property.
     *
     * @return the value, never null
     */
    public TopDimension dimension() {
        return Utils.required(dimension, "dimension");
    }

    /**
     * The {@code end} property.
     *
     * @return the value, never null
     */
    public Long end() {
        return Utils.required(end, "end");
    }

    /**
     * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
    }

    /**
     * The {@code rows} property.
     *
     * @return the value, never null
     */
    public List<BifrostTopRowDto> rows() {
        return Utils.required(rows, "rows");
    }

    /**
     * The {@code start} property.
     *
     * @return the value, never null
     */
    public Long start() {
        return Utils.required(start, "start");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BifrostTopResponse that = (BifrostTopResponse) o;
        return Objects.equals(dimension, that.dimension)
                && Objects.equals(end, that.end)
                && Objects.equals(range, that.range)
                && Objects.equals(rows, that.rows)
                && Objects.equals(start, that.start)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dimension, end, range, rows, start, additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostTopResponse{"
                + "dimension="
                + dimension
                + ", end="
                + end
                + ", range="
                + range
                + ", rows="
                + rows
                + ", start="
                + start
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostTopResponse}. */
    public static final class Builder {
        private TopDimension dimension;
        private Long end;
        private String range;
        private List<BifrostTopRowDto> rows;
        private Long start;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dimension} property.
         *
         * @param dimension the value
         * @return this builder
         */
        public Builder dimension(TopDimension dimension) {
            this.dimension = dimension;
            return this;
        }

        /**
         * The {@code end} property.
         *
         * @param end the value
         * @return this builder
         */
        public Builder end(Long end) {
            this.end = end;
            return this;
        }

        /**
         * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from
         * </code>/<code>to</code>.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
            return this;
        }

        /**
         * The {@code rows} property.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<BifrostTopRowDto> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(BifrostTopRowDto item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
            return this;
        }

        /**
         * The {@code start} property.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(Long start) {
            this.start = start;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code BifrostTopResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostTopResponse build() {
            Utils.checkRequired(dimension, "dimension");
            Utils.checkRequired(end, "end");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(rows, "rows");
            Utils.checkRequired(start, "start");
            return new BifrostTopResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostTopResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostTopResponse fromJson(String json) {
        return Utils.parse(json, BifrostTopResponse.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
