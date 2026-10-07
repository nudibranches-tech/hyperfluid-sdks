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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Keycloak-client settings read back from the <code>ServiceAccount</code> CRD, for the console's
 * configuration screen. These live only on the CRD — the console database row carries identity and
 * credentials, not client settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountCrdConfig {
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("direct_access_grants_enabled")
    private Boolean directAccessGrantsEnabled;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("public_client")
    private Boolean publicClient;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("redirect_uris")
    private List<String> redirectUris;

    @JsonProperty("secret_rotation_pending")
    private Boolean secretRotationPending;

    @JsonProperty("service_accounts_enabled")
    private Boolean serviceAccountsEnabled;

    @JsonProperty("web_origins")
    private List<String> webOrigins;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountCrdConfig() {}

    private ServiceAccountCrdConfig(Builder builder) {
        this.clientId = builder.clientId;
        this.description = builder.description;
        this.directAccessGrantsEnabled = builder.directAccessGrantsEnabled;
        this.enabled = builder.enabled;
        this.publicClient = builder.publicClient;
        this.ready = builder.ready;
        this.redirectUris = Utils.copyList(builder.redirectUris);
        this.secretRotationPending = builder.secretRotationPending;
        this.serviceAccountsEnabled = builder.serviceAccountsEnabled;
        this.webOrigins = Utils.copyList(builder.webOrigins);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountCrdConfig}.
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
        builder.description = description;
        builder.directAccessGrantsEnabled = directAccessGrantsEnabled;
        builder.enabled = enabled;
        builder.publicClient = publicClient;
        builder.ready = ready;
        builder.redirectUris = Utils.mutableList(redirectUris);
        builder.secretRotationPending = secretRotationPending;
        builder.serviceAccountsEnabled = serviceAccountsEnabled;
        builder.webOrigins = Utils.mutableList(webOrigins);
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
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code direct_access_grants_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean directAccessGrantsEnabled() {
        return Utils.required(directAccessGrantsEnabled, "direct_access_grants_enabled");
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * <code>true</code> means a browser-flow (public) client that authenticates without a secret.
     * Such an account has no downloadable credentials.
     *
     * @return the value, never null
     */
    public Boolean publicClient() {
        return Utils.required(publicClient, "public_client");
    }

    /**
     * <code>true</code> once the operator has reconciled the spec into Keycloak.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code redirect_uris} property.
     *
     * @return the value, never null
     */
    public List<String> redirectUris() {
        return Utils.required(redirectUris, "redirect_uris");
    }

    /**
     * Set while a requested secret rotation has not been applied yet.
     *
     * @return the value, never null
     */
    public Boolean secretRotationPending() {
        return Utils.required(secretRotationPending, "secret_rotation_pending");
    }

    /**
     * The {@code service_accounts_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean serviceAccountsEnabled() {
        return Utils.required(serviceAccountsEnabled, "service_accounts_enabled");
    }

    /**
     * The {@code web_origins} property.
     *
     * @return the value, never null
     */
    public List<String> webOrigins() {
        return Utils.required(webOrigins, "web_origins");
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
        ServiceAccountCrdConfig that = (ServiceAccountCrdConfig) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(description, that.description)
                && Objects.equals(directAccessGrantsEnabled, that.directAccessGrantsEnabled)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(publicClient, that.publicClient)
                && Objects.equals(ready, that.ready)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(secretRotationPending, that.secretRotationPending)
                && Objects.equals(serviceAccountsEnabled, that.serviceAccountsEnabled)
                && Objects.equals(webOrigins, that.webOrigins)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                description,
                directAccessGrantsEnabled,
                enabled,
                publicClient,
                ready,
                redirectUris,
                secretRotationPending,
                serviceAccountsEnabled,
                webOrigins,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountCrdConfig{"
                + "clientId="
                + clientId
                + ", description="
                + description
                + ", directAccessGrantsEnabled="
                + directAccessGrantsEnabled
                + ", enabled="
                + enabled
                + ", publicClient="
                + publicClient
                + ", ready="
                + ready
                + ", redirectUris="
                + redirectUris
                + ", secretRotationPending="
                + secretRotationPending
                + ", serviceAccountsEnabled="
                + serviceAccountsEnabled
                + ", webOrigins="
                + webOrigins
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountCrdConfig}. */
    public static final class Builder {
        private String clientId;
        private JsonField<String> description = JsonField.missing();
        private Boolean directAccessGrantsEnabled;
        private Boolean enabled;
        private Boolean publicClient;
        private Boolean ready;
        private List<String> redirectUris;
        private Boolean secretRotationPending;
        private Boolean serviceAccountsEnabled;
        private List<String> webOrigins;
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
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code direct_access_grants_enabled} property.
         *
         * @param directAccessGrantsEnabled the value
         * @return this builder
         */
        public Builder directAccessGrantsEnabled(Boolean directAccessGrantsEnabled) {
            this.directAccessGrantsEnabled = directAccessGrantsEnabled;
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <code>true</code> means a browser-flow (public) client that authenticates without a
         * secret. Such an account has no downloadable credentials.
         *
         * @param publicClient the value
         * @return this builder
         */
        public Builder publicClient(Boolean publicClient) {
            this.publicClient = publicClient;
            return this;
        }

        /**
         * <code>true</code> once the operator has reconciled the spec into Keycloak.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code redirect_uris} property.
         *
         * @param redirectUris the value
         * @return this builder
         */
        public Builder redirectUris(List<String> redirectUris) {
            this.redirectUris = Utils.mutableList(redirectUris);
            return this;
        }

        /**
         * Adds an item to {@code redirect_uris}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRedirectUrisItem(String item) {
            if (this.redirectUris == null) {
                this.redirectUris = new ArrayList<>();
            }
            this.redirectUris.add(item);
            return this;
        }

        /**
         * Set while a requested secret rotation has not been applied yet.
         *
         * @param secretRotationPending the value
         * @return this builder
         */
        public Builder secretRotationPending(Boolean secretRotationPending) {
            this.secretRotationPending = secretRotationPending;
            return this;
        }

        /**
         * The {@code service_accounts_enabled} property.
         *
         * @param serviceAccountsEnabled the value
         * @return this builder
         */
        public Builder serviceAccountsEnabled(Boolean serviceAccountsEnabled) {
            this.serviceAccountsEnabled = serviceAccountsEnabled;
            return this;
        }

        /**
         * The {@code web_origins} property.
         *
         * @param webOrigins the value
         * @return this builder
         */
        public Builder webOrigins(List<String> webOrigins) {
            this.webOrigins = Utils.mutableList(webOrigins);
            return this;
        }

        /**
         * Adds an item to {@code web_origins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWebOriginsItem(String item) {
            if (this.webOrigins == null) {
                this.webOrigins = new ArrayList<>();
            }
            this.webOrigins.add(item);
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
         * The {@code ServiceAccountCrdConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountCrdConfig build() {
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(directAccessGrantsEnabled, "direct_access_grants_enabled");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(publicClient, "public_client");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(redirectUris, "redirect_uris");
            Utils.checkRequired(secretRotationPending, "secret_rotation_pending");
            Utils.checkRequired(serviceAccountsEnabled, "service_accounts_enabled");
            Utils.checkRequired(webOrigins, "web_origins");
            return new ServiceAccountCrdConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountCrdConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountCrdConfig fromJson(String json) {
        return Utils.parse(json, ServiceAccountCrdConfig.class);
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
