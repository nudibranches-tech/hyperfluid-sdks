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
 * An environment variable read from a secret; the value is never echoed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSecretVariableDto {
    @JsonProperty("name")
    private String name;

    @JsonProperty("secret")
    private CodeSecretRefDto secret;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSecretVariableDto() {}

    private CodeSecretVariableDto(Builder builder) {
        this.name = builder.name;
        this.secret = builder.secret;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSecretVariableDto}.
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
        builder.name = name;
        builder.secret = secret;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code secret} property.
     *
     * @return the value, never null
     */
    public CodeSecretRefDto secret() {
        return Utils.required(secret, "secret");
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
        CodeSecretVariableDto that = (CodeSecretVariableDto) o;
        return Objects.equals(name, that.name)
                && Objects.equals(secret, that.secret)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, secret, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSecretVariableDto{"
                + "name="
                + name
                + ", secret="
                + secret
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSecretVariableDto}. */
    public static final class Builder {
        private String name;
        private CodeSecretRefDto secret;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code secret} property.
         *
         * @param secret the value
         * @return this builder
         */
        public Builder secret(CodeSecretRefDto secret) {
            this.secret = secret;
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
         * The {@code CodeSecretVariableDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSecretVariableDto build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(secret, "secret");
            return new CodeSecretVariableDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSecretVariableDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSecretVariableDto fromJson(String json) {
        return Utils.parse(json, CodeSecretVariableDto.class);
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
