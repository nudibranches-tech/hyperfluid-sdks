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
import java.util.UUID;

/**
 * Who a write is for.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrincipalRef {
    @JsonProperty("display")
    private String display;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("principal_type")
    private String principalType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrincipalRef() {}

    private PrincipalRef(Builder builder) {
        this.display = builder.display;
        this.id = builder.id;
        this.principalType = builder.principalType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrincipalRef}.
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
        builder.display = display;
        builder.id = id;
        builder.principalType = principalType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code display} property.
     *
     * @return the value, never null
     */
    public String display() {
        return Utils.required(display, "display");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * <code>user</code>: requests are made by, and grant to, people.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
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
        PrincipalRef that = (PrincipalRef) o;
        return Objects.equals(display, that.display)
                && Objects.equals(id, that.id)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(display, id, principalType, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrincipalRef{"
                + "display="
                + display
                + ", id="
                + id
                + ", principalType="
                + principalType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrincipalRef}. */
    public static final class Builder {
        private String display;
        private UUID id;
        private String principalType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code display} property.
         *
         * @param display the value
         * @return this builder
         */
        public Builder display(String display) {
            this.display = display;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * <code>user</code>: requests are made by, and grant to, people.
         *
         * @param principalType the value
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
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
         * The {@code PrincipalRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrincipalRef build() {
            Utils.checkRequired(display, "display");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(principalType, "principal_type");
            return new PrincipalRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrincipalRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrincipalRef fromJson(String json) {
        return Utils.parse(json, PrincipalRef.class);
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
