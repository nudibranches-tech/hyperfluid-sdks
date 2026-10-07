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
 * One attribute to add.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AddServiceAccountAttributeRequest {
    @JsonProperty("attribute")
    private String attribute;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AddServiceAccountAttributeRequest() {}

    private AddServiceAccountAttributeRequest(Builder builder) {
        this.attribute = builder.attribute;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AddServiceAccountAttributeRequest}.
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
        builder.attribute = attribute;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Attribute in <code>namespace::value</code> format, e.g. <code>region::occitanie</code>.
     *
     * @return the value, never null
     */
    public String attribute() {
        return Utils.required(attribute, "attribute");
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
        AddServiceAccountAttributeRequest that = (AddServiceAccountAttributeRequest) o;
        return Objects.equals(attribute, that.attribute)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attribute, additionalProperties);
    }

    @Override
    public String toString() {
        return "AddServiceAccountAttributeRequest{"
                + "attribute="
                + attribute
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AddServiceAccountAttributeRequest}. */
    public static final class Builder {
        private String attribute;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Attribute in <code>namespace::value</code> format, e.g. <code>region::occitanie</code>.
         *
         * @param attribute the value
         * @return this builder
         */
        public Builder attribute(String attribute) {
            this.attribute = attribute;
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
         * The {@code AddServiceAccountAttributeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AddServiceAccountAttributeRequest build() {
            Utils.checkRequired(attribute, "attribute");
            return new AddServiceAccountAttributeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AddServiceAccountAttributeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AddServiceAccountAttributeRequest fromJson(String json) {
        return Utils.parse(json, AddServiceAccountAttributeRequest.class);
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
