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
 * A new credential, for the target the caller saw.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetMcpCredentialBody {
    @JsonProperty("target_generation")
    private Long targetGeneration;

    @JsonProperty("token")
    private String token;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetMcpCredentialBody() {}

    private SetMcpCredentialBody(Builder builder) {
        this.targetGeneration = builder.targetGeneration;
        this.token = builder.token;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetMcpCredentialBody}.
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
        builder.targetGeneration = targetGeneration;
        builder.token = token;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>target_generation</code> of the screen the token was typed in. Another current value
     * refuses it: the token would go to another address.
     *
     * @return the value, never null
     */
    public Long targetGeneration() {
        return Utils.required(targetGeneration, "target_generation");
    }

    /**
     * Sent as <code>Authorization: Bearer</code>. Never answered back.
     *
     * @return the value, never null
     */
    public String token() {
        return Utils.required(token, "token");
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
        SetMcpCredentialBody that = (SetMcpCredentialBody) o;
        return Objects.equals(targetGeneration, that.targetGeneration)
                && Objects.equals(token, that.token)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetGeneration, token, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetMcpCredentialBody{"
                + "targetGeneration="
                + targetGeneration
                + ", token="
                + token
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetMcpCredentialBody}. */
    public static final class Builder {
        private Long targetGeneration;
        private String token;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>target_generation</code> of the screen the token was typed in. Another current
         * value refuses it: the token would go to another address.
         *
         * @param targetGeneration the value
         * @return this builder
         */
        public Builder targetGeneration(Long targetGeneration) {
            this.targetGeneration = targetGeneration;
            return this;
        }

        /**
         * Sent as <code>Authorization: Bearer</code>. Never answered back.
         *
         * @param token the value
         * @return this builder
         */
        public Builder token(String token) {
            this.token = token;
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
         * The {@code SetMcpCredentialBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetMcpCredentialBody build() {
            Utils.checkRequired(targetGeneration, "target_generation");
            Utils.checkRequired(token, "token");
            return new SetMcpCredentialBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetMcpCredentialBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetMcpCredentialBody fromJson(String json) {
        return Utils.parse(json, SetMcpCredentialBody.class);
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
