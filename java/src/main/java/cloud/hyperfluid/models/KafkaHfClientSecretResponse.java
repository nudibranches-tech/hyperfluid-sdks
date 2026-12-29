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

/**
 * The credentials of a client, shown once per secret version. Sent with <code>
 * Cache-Control: no-store</code>; never logged or audited.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaHfClientSecretResponse {
    @JsonProperty("audience")
    private String audience;

    @JsonProperty("bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bootstrapServers = JsonField.missing();

    @JsonProperty("client_secret")
    private String clientSecret;

    @JsonProperty("external_bootstrap_servers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalBootstrapServers = JsonField.missing();

    @JsonProperty("keycloak_client_id")
    private String keycloakClientId;

    @JsonProperty("token_endpoint")
    private String tokenEndpoint;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfClientSecretResponse() {}

    private KafkaHfClientSecretResponse(Builder builder) {
        this.audience = builder.audience;
        this.bootstrapServers = builder.bootstrapServers;
        this.clientSecret = builder.clientSecret;
        this.externalBootstrapServers = builder.externalBootstrapServers;
        this.keycloakClientId = builder.keycloakClientId;
        this.tokenEndpoint = builder.tokenEndpoint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaHfClientSecretResponse}.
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
        builder.audience = audience;
        builder.bootstrapServers = bootstrapServers;
        builder.clientSecret = clientSecret;
        builder.externalBootstrapServers = externalBootstrapServers;
        builder.keycloakClientId = keycloakClientId;
        builder.tokenEndpoint = tokenEndpoint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code audience} property.
     *
     * @return the value, never null
     */
    public String audience() {
        return Utils.required(audience, "audience");
    }

    /**
     * The {@code bootstrap_servers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bootstrapServers() {
        return bootstrapServers.asOptional();
    }

    /**
     * The {@code client_secret} property.
     *
     * @return the value, never null
     */
    public String clientSecret() {
        return Utils.required(clientSecret, "client_secret");
    }

    /**
     * The {@code external_bootstrap_servers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalBootstrapServers() {
        return externalBootstrapServers.asOptional();
    }

    /**
     * The {@code keycloak_client_id} property.
     *
     * @return the value, never null
     */
    public String keycloakClientId() {
        return Utils.required(keycloakClientId, "keycloak_client_id");
    }

    /**
     * The {@code token_endpoint} property.
     *
     * @return the value, never null
     */
    public String tokenEndpoint() {
        return Utils.required(tokenEndpoint, "token_endpoint");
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
        KafkaHfClientSecretResponse that = (KafkaHfClientSecretResponse) o;
        return Objects.equals(audience, that.audience)
                && Objects.equals(bootstrapServers, that.bootstrapServers)
                && Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(externalBootstrapServers, that.externalBootstrapServers)
                && Objects.equals(keycloakClientId, that.keycloakClientId)
                && Objects.equals(tokenEndpoint, that.tokenEndpoint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                audience,
                bootstrapServers,
                clientSecret,
                externalBootstrapServers,
                keycloakClientId,
                tokenEndpoint,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfClientSecretResponse{"
                + "audience="
                + audience
                + ", bootstrapServers="
                + bootstrapServers
                + ", clientSecret="
                + clientSecret
                + ", externalBootstrapServers="
                + externalBootstrapServers
                + ", keycloakClientId="
                + keycloakClientId
                + ", tokenEndpoint="
                + tokenEndpoint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaHfClientSecretResponse}. */
    public static final class Builder {
        private String audience;
        private JsonField<String> bootstrapServers = JsonField.missing();
        private String clientSecret;
        private JsonField<String> externalBootstrapServers = JsonField.missing();
        private String keycloakClientId;
        private String tokenEndpoint;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code audience} property.
         *
         * @param audience the value
         * @return this builder
         */
        public Builder audience(String audience) {
            this.audience = audience;
            return this;
        }

        /**
         * The {@code bootstrap_servers} property.
         *
         * @param bootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bootstrapServers(String bootstrapServers) {
            this.bootstrapServers = JsonField.ofNullable(bootstrapServers);
            return this;
        }

        /**
         * The {@code client_secret} property.
         *
         * @param clientSecret the value
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
            return this;
        }

        /**
         * The {@code external_bootstrap_servers} property.
         *
         * @param externalBootstrapServers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalBootstrapServers(String externalBootstrapServers) {
            this.externalBootstrapServers = JsonField.ofNullable(externalBootstrapServers);
            return this;
        }

        /**
         * The {@code keycloak_client_id} property.
         *
         * @param keycloakClientId the value
         * @return this builder
         */
        public Builder keycloakClientId(String keycloakClientId) {
            this.keycloakClientId = keycloakClientId;
            return this;
        }

        /**
         * The {@code token_endpoint} property.
         *
         * @param tokenEndpoint the value
         * @return this builder
         */
        public Builder tokenEndpoint(String tokenEndpoint) {
            this.tokenEndpoint = tokenEndpoint;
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
         * The {@code KafkaHfClientSecretResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaHfClientSecretResponse build() {
            Utils.checkRequired(audience, "audience");
            Utils.checkRequired(clientSecret, "client_secret");
            Utils.checkRequired(keycloakClientId, "keycloak_client_id");
            Utils.checkRequired(tokenEndpoint, "token_endpoint");
            return new KafkaHfClientSecretResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaHfClientSecretResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaHfClientSecretResponse fromJson(String json) {
        return Utils.parse(json, KafkaHfClientSecretResponse.class);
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
