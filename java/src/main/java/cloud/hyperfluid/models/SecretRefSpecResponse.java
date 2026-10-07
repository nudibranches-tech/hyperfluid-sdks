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
public final class SecretRefSpecResponse {
    @JsonProperty("env_var_name")
    private String envVarName;

    @JsonProperty("secret_name")
    private String secretName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SecretRefSpecResponse() {}

    private SecretRefSpecResponse(Builder builder) {
        this.envVarName = builder.envVarName;
        this.secretName = builder.secretName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SecretRefSpecResponse}.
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
        builder.envVarName = envVarName;
        builder.secretName = secretName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code env_var_name} property.
     *
     * @return the value, never null
     */
    public String envVarName() {
        return Utils.required(envVarName, "env_var_name");
    }

    /**
     * The {@code secret_name} property.
     *
     * @return the value, never null
     */
    public String secretName() {
        return Utils.required(secretName, "secret_name");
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
        SecretRefSpecResponse that = (SecretRefSpecResponse) o;
        return Objects.equals(envVarName, that.envVarName)
                && Objects.equals(secretName, that.secretName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(envVarName, secretName, additionalProperties);
    }

    @Override
    public String toString() {
        return "SecretRefSpecResponse{"
                + "envVarName="
                + envVarName
                + ", secretName="
                + secretName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SecretRefSpecResponse}. */
    public static final class Builder {
        private String envVarName;
        private String secretName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code env_var_name} property.
         *
         * @param envVarName the value
         * @return this builder
         */
        public Builder envVarName(String envVarName) {
            this.envVarName = envVarName;
            return this;
        }

        /**
         * The {@code secret_name} property.
         *
         * @param secretName the value
         * @return this builder
         */
        public Builder secretName(String secretName) {
            this.secretName = secretName;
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
         * The {@code SecretRefSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SecretRefSpecResponse build() {
            Utils.checkRequired(envVarName, "env_var_name");
            Utils.checkRequired(secretName, "secret_name");
            return new SecretRefSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SecretRefSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecretRefSpecResponse fromJson(String json) {
        return Utils.parse(json, SecretRefSpecResponse.class);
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
