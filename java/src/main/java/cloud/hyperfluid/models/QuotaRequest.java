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
 * A higher value for one limit of the organization's plan.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuotaRequest {
    @JsonProperty("field")
    private CustomLimitField field;

    @JsonProperty("requested")
    private Long requested;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuotaRequest() {}

    private QuotaRequest(Builder builder) {
        this.field = builder.field;
        this.requested = builder.requested;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuotaRequest}.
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
        builder.field = field;
        builder.requested = requested;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code field} property.
     *
     * @return the value, never null
     */
    public CustomLimitField field() {
        return Utils.required(field, "field");
    }

    /**
     * The value asked for, at least 1 and within the width of the field.
     *
     * @return the value, never null
     */
    public Long requested() {
        return Utils.required(requested, "requested");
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
        QuotaRequest that = (QuotaRequest) o;
        return Objects.equals(field, that.field)
                && Objects.equals(requested, that.requested)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, requested, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuotaRequest{"
                + "field="
                + field
                + ", requested="
                + requested
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuotaRequest}. */
    public static final class Builder {
        private CustomLimitField field;
        private Long requested;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code field} property.
         *
         * @param field the value
         * @return this builder
         */
        public Builder field(CustomLimitField field) {
            this.field = field;
            return this;
        }

        /**
         * The value asked for, at least 1 and within the width of the field.
         *
         * @param requested the value
         * @return this builder
         */
        public Builder requested(Long requested) {
            this.requested = requested;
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
         * The {@code QuotaRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuotaRequest build() {
            Utils.checkRequired(field, "field");
            Utils.checkRequired(requested, "requested");
            return new QuotaRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuotaRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QuotaRequest fromJson(String json) {
        return Utils.parse(json, QuotaRequest.class);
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
