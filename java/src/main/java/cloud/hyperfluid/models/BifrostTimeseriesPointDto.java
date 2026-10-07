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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BifrostTimeseriesPointDto {
    @JsonProperty("protocol")
    private String protocol;

    @JsonProperty("ts")
    private Long ts;

    @JsonProperty("value")
    private Double value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostTimeseriesPointDto() {}

    private BifrostTimeseriesPointDto(Builder builder) {
        this.protocol = builder.protocol;
        this.ts = builder.ts;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostTimeseriesPointDto}.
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
        builder.protocol = protocol;
        builder.ts = ts;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, never null
     */
    public String protocol() {
        return Utils.required(protocol, "protocol");
    }

    /**
     * The {@code ts} property.
     *
     * @return the value, never null
     */
    public Long ts() {
        return Utils.required(ts, "ts");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public Double value() {
        return Utils.required(value, "value");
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
        BifrostTimeseriesPointDto that = (BifrostTimeseriesPointDto) o;
        return Objects.equals(protocol, that.protocol)
                && Objects.equals(ts, that.ts)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(protocol, ts, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostTimeseriesPointDto{"
                + "protocol="
                + protocol
                + ", ts="
                + ts
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostTimeseriesPointDto}. */
    public static final class Builder {
        private String protocol;
        private Long ts;
        private Double value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * The {@code ts} property.
         *
         * @param ts the value
         * @return this builder
         */
        public Builder ts(Long ts) {
            this.ts = ts;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(Double value) {
            this.value = value;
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
         * The {@code BifrostTimeseriesPointDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostTimeseriesPointDto build() {
            Utils.checkRequired(protocol, "protocol");
            Utils.checkRequired(ts, "ts");
            Utils.checkRequired(value, "value");
            return new BifrostTimeseriesPointDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostTimeseriesPointDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostTimeseriesPointDto fromJson(String json) {
        return Utils.parse(json, BifrostTimeseriesPointDto.class);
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
