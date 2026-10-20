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
public final class SecurityPolicyValueStringListVariant {
    @JsonProperty("type")
    private String type = "string_list";

    @JsonProperty("value")
    private List<String> value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecurityPolicyValueStringListVariant() {}

    private SecurityPolicyValueStringListVariant(Builder builder) {
        this.type = builder.type;
        this.value = Utils.copyList(builder.value);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecurityPolicyValueStringListVariant}.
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
        builder.type = type;
        builder.value = Utils.mutableList(value);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public List<String> value() {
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
        SecurityPolicyValueStringListVariant that = (SecurityPolicyValueStringListVariant) o;
        return Objects.equals(type, that.type)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "SecurityPolicyValueStringListVariant{"
                + "type="
                + type
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SecurityPolicyValueStringListVariant}. */
    public static final class Builder {
        private String type = "string_list";
        private List<String> value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(List<String> value) {
            this.value = Utils.mutableList(value);
            return this;
        }

        /**
         * Adds an item to {@code value}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addValueItem(String item) {
            if (this.value == null) {
                this.value = new ArrayList<>();
            }
            this.value.add(item);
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
         * The {@code SecurityPolicyValueStringListVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecurityPolicyValueStringListVariant build() {
            Utils.checkRequired(type, "type");
            Utils.checkRequired(value, "value");
            return new SecurityPolicyValueStringListVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecurityPolicyValueStringListVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecurityPolicyValueStringListVariant fromJson(String json) {
        return Utils.parse(json, SecurityPolicyValueStringListVariant.class);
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
