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
 * Records the OIDC client the operator provisioned for a container app.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppAuthStatus {
    @JsonProperty("clientId")
    private String clientId;

    @JsonProperty("realm")
    private String realm;

    @JsonProperty("userPool")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userPool = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppAuthStatus() {}

    private ContainerAppAuthStatus(Builder builder) {
        this.clientId = builder.clientId;
        this.realm = builder.realm;
        this.userPool = builder.userPool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppAuthStatus}.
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
        builder.realm = realm;
        builder.userPool = userPool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>client_id</code> of the Keycloak client this app uses: <code>
     * ca_&lt;harbor&gt;_&lt;app&gt;</code>, or a recorded <code>ca-&lt;app&gt;</code>, kept while
     * no older app of another harbor records it.
     *
     * @return the value, never null
     */
    public String clientId() {
        return Utils.required(clientId, "clientId");
    }

    /**
     * Organization realm the client lives in, or the pool id when the app signs in through a user
     * pool.
     *
     * @return the value, never null
     */
    public String realm() {
        return Utils.required(realm, "realm");
    }

    /**
     * The <code>UserPool</code> the app signs in through; absent for the organization realm. Its
     * client is the app's owned <code>UserPoolClient</code>, not a Keycloak client of the platform.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userPool() {
        return userPool.asOptional();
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
        ContainerAppAuthStatus that = (ContainerAppAuthStatus) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(realm, that.realm)
                && Objects.equals(userPool, that.userPool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId, realm, userPool, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppAuthStatus{"
                + "clientId="
                + clientId
                + ", realm="
                + realm
                + ", userPool="
                + userPool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppAuthStatus}. */
    public static final class Builder {
        private String clientId;
        private String realm;
        private JsonField<String> userPool = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>client_id</code> of the Keycloak client this app uses: <code>
         * ca_&lt;harbor&gt;_&lt;app&gt;</code>, or a recorded <code>ca-&lt;app&gt;</code>, kept
         * while no older app of another harbor records it.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * Organization realm the client lives in, or the pool id when the app signs in through a
         * user pool.
         *
         * @param realm the value
         * @return this builder
         */
        public Builder realm(String realm) {
            this.realm = realm;
            return this;
        }

        /**
         * The <code>UserPool</code> the app signs in through; absent for the organization realm.
         * Its client is the app's owned <code>UserPoolClient</code>, not a Keycloak client of the
         * platform.
         *
         * @param userPool the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userPool(String userPool) {
            this.userPool = JsonField.ofNullable(userPool);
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
         * The {@code ContainerAppAuthStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppAuthStatus build() {
            Utils.checkRequired(clientId, "clientId");
            Utils.checkRequired(realm, "realm");
            return new ContainerAppAuthStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppAuthStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppAuthStatus fromJson(String json) {
        return Utils.parse(json, ContainerAppAuthStatus.class);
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
