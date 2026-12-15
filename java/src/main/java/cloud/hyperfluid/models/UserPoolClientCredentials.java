// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UserPoolClientCredentials {
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientSecret = JsonField.missing();

    @JsonProperty("issuer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> issuer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserPoolClientCredentials() {}

    private UserPoolClientCredentials(Builder builder) {
        this.clientId = builder.clientId;
        this.clientSecret = builder.clientSecret;
        this.issuer = builder.issuer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserPoolClientCredentials}.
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
        builder.clientId = clientId;
        builder.clientSecret = clientSecret;
        builder.issuer = issuer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client_id} property.
     *
     * @return the value, never null
     */
    public String clientId() {
        return Utils.required(clientId, "client_id");
    }

    /**
     * The {@code client_secret} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientSecret() {
        return clientSecret.asOptional();
    }

    /**
     * The {@code issuer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> issuer() {
        return issuer.asOptional();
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
        UserPoolClientCredentials that = (UserPoolClientCredentials) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(issuer, that.issuer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId, clientSecret, issuer, additionalProperties);
    }

    @Override
    public String toString() {
        return "UserPoolClientCredentials{"
                + "clientId="
                + clientId
                + ", clientSecret="
                + clientSecret
                + ", issuer="
                + issuer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserPoolClientCredentials}. */
    public static final class Builder {
        private String clientId;
        private JsonField<String> clientSecret = JsonField.missing();
        private JsonField<String> issuer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client_id} property.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * The {@code client_secret} property.
         *
         * @param clientSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = JsonField.ofNullable(clientSecret);
            return this;
        }

        /**
         * The {@code issuer} property.
         *
         * @param issuer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder issuer(String issuer) {
            this.issuer = JsonField.ofNullable(issuer);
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
         * The {@code UserPoolClientCredentials}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserPoolClientCredentials build() {
            Utils.checkRequired(clientId, "client_id");
            return new UserPoolClientCredentials(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserPoolClientCredentials}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserPoolClientCredentials fromJson(String json) {
        return Utils.parse(json, UserPoolClientCredentials.class);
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
