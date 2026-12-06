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

/**
 * The organization's own typical use of a model for one hour of the week.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OwnUsageCell {
    @JsonProperty("average_tokens")
    private Double averageTokens;

    @JsonProperty("hour")
    private Integer hour;

    @JsonProperty("weekday")
    private Integer weekday;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OwnUsageCell() {}

    private OwnUsageCell(Builder builder) {
        this.averageTokens = builder.averageTokens;
        this.hour = builder.hour;
        this.weekday = builder.weekday;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OwnUsageCell}.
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
        builder.averageTokens = averageTokens;
        builder.hour = hour;
        builder.weekday = weekday;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Average tokens per week-hour over the window.
     *
     * @return the value, never null
     */
    public Double averageTokens() {
        return Utils.required(averageTokens, "average_tokens");
    }

    /**
     * The {@code hour} property.
     *
     * @return the value, never null
     */
    public Integer hour() {
        return Utils.required(hour, "hour");
    }

    /**
     * The {@code weekday} property.
     *
     * @return the value, never null
     */
    public Integer weekday() {
        return Utils.required(weekday, "weekday");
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
        OwnUsageCell that = (OwnUsageCell) o;
        return Objects.equals(averageTokens, that.averageTokens)
                && Objects.equals(hour, that.hour)
                && Objects.equals(weekday, that.weekday)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(averageTokens, hour, weekday, additionalProperties);
    }

    @Override
    public String toString() {
        return "OwnUsageCell{"
                + "averageTokens="
                + averageTokens
                + ", hour="
                + hour
                + ", weekday="
                + weekday
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OwnUsageCell}. */
    public static final class Builder {
        private Double averageTokens;
        private Integer hour;
        private Integer weekday;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Average tokens per week-hour over the window.
         *
         * @param averageTokens the value
         * @return this builder
         */
        public Builder averageTokens(Double averageTokens) {
            this.averageTokens = averageTokens;
            return this;
        }

        /**
         * The {@code hour} property.
         *
         * @param hour the value
         * @return this builder
         */
        public Builder hour(Integer hour) {
            this.hour = hour;
            return this;
        }

        /**
         * The {@code weekday} property.
         *
         * @param weekday the value
         * @return this builder
         */
        public Builder weekday(Integer weekday) {
            this.weekday = weekday;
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
         * The {@code OwnUsageCell}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OwnUsageCell build() {
            Utils.checkRequired(averageTokens, "average_tokens");
            Utils.checkRequired(hour, "hour");
            Utils.checkRequired(weekday, "weekday");
            return new OwnUsageCell(this);
        }
    }

    /**
     * Parse {@code json} as {@code OwnUsageCell}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OwnUsageCell fromJson(String json) {
        return Utils.parse(json, OwnUsageCell.class);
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
