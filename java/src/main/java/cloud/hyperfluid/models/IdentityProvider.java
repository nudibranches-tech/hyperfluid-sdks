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
 * A brokered identity provider as returned to API callers. The client secret is deliberately absent
 * — it is write-only and lives only in Keycloak.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IdentityProvider {
    @JsonProperty("alias")
    private String alias;

    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("kind")
    private IdentityProviderKind kind;

    @JsonProperty("managed_by_platform")
    private Boolean managedByPlatform;

    @JsonProperty("oidc_base_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> oidcBaseUrl = JsonField.missing();

    @JsonProperty("saml")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SamlSettings> saml = JsonField.missing();

    @JsonProperty("suspended_by_platform")
    private Boolean suspendedByPlatform;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IdentityProvider() {}

    private IdentityProvider(Builder builder) {
        this.alias = builder.alias;
        this.clientId = builder.clientId;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.kind = builder.kind;
        this.managedByPlatform = builder.managedByPlatform;
        this.oidcBaseUrl = builder.oidcBaseUrl;
        this.saml = builder.saml;
        this.suspendedByPlatform = builder.suspendedByPlatform;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IdentityProvider}.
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
        builder.alias = alias;
        builder.clientId = clientId;
        builder.displayName = displayName;
        builder.enabled = enabled;
        builder.kind = kind;
        builder.managedByPlatform = managedByPlatform;
        builder.oidcBaseUrl = oidcBaseUrl;
        builder.saml = saml;
        builder.suspendedByPlatform = suspendedByPlatform;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Stable identifier and Keycloak alias (e.g. <code>github</code>).
     *
     * @return the value, never null
     */
    public String alias() {
        return Utils.required(alias, "alias");
    }

    /**
     * OAuth client ID; absent for a SAML provider.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public IdentityProviderKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Pushed into the organization by the platform administrator: shown, but it cannot be edited or
     * deleted here.
     *
     * @return the value, never null
     */
    public Boolean managedByPlatform() {
        return Utils.required(managedByPlatform, "managed_by_platform");
    }

    /**
     * Issuer/base URL, present only for a custom OIDC provider.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> oidcBaseUrl() {
        return oidcBaseUrl.asOptional();
    }

    /**
     * The {@code saml} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SamlSettings> saml() {
        return saml.asOptional();
    }

    /**
     * Disabled by the platform while one of its providers owns this organization's sign-in;
     * re-enabled by the platform when it lets go.
     *
     * @return the value, never null
     */
    public Boolean suspendedByPlatform() {
        return Utils.required(suspendedByPlatform, "suspended_by_platform");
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
        IdentityProvider that = (IdentityProvider) o;
        return Objects.equals(alias, that.alias)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(kind, that.kind)
                && Objects.equals(managedByPlatform, that.managedByPlatform)
                && Objects.equals(oidcBaseUrl, that.oidcBaseUrl)
                && Objects.equals(saml, that.saml)
                && Objects.equals(suspendedByPlatform, that.suspendedByPlatform)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alias,
                clientId,
                displayName,
                enabled,
                kind,
                managedByPlatform,
                oidcBaseUrl,
                saml,
                suspendedByPlatform,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IdentityProvider{"
                + "alias="
                + alias
                + ", clientId="
                + clientId
                + ", displayName="
                + displayName
                + ", enabled="
                + enabled
                + ", kind="
                + kind
                + ", managedByPlatform="
                + managedByPlatform
                + ", oidcBaseUrl="
                + oidcBaseUrl
                + ", saml="
                + saml
                + ", suspendedByPlatform="
                + suspendedByPlatform
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IdentityProvider}. */
    public static final class Builder {
        private String alias;
        private JsonField<String> clientId = JsonField.missing();
        private String displayName;
        private Boolean enabled;
        private IdentityProviderKind kind;
        private Boolean managedByPlatform;
        private JsonField<String> oidcBaseUrl = JsonField.missing();
        private JsonField<SamlSettings> saml = JsonField.missing();
        private Boolean suspendedByPlatform;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Stable identifier and Keycloak alias (e.g. <code>github</code>).
         *
         * @param alias the value
         * @return this builder
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * OAuth client ID; absent for a SAML provider.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(IdentityProviderKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Pushed into the organization by the platform administrator: shown, but it cannot be
         * edited or deleted here.
         *
         * @param managedByPlatform the value
         * @return this builder
         */
        public Builder managedByPlatform(Boolean managedByPlatform) {
            this.managedByPlatform = managedByPlatform;
            return this;
        }

        /**
         * Issuer/base URL, present only for a custom OIDC provider.
         *
         * @param oidcBaseUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder oidcBaseUrl(String oidcBaseUrl) {
            this.oidcBaseUrl = JsonField.ofNullable(oidcBaseUrl);
            return this;
        }

        /**
         * The {@code saml} property.
         *
         * @param saml the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder saml(SamlSettings saml) {
            this.saml = JsonField.ofNullable(saml);
            return this;
        }

        /**
         * Disabled by the platform while one of its providers owns this organization's sign-in;
         * re-enabled by the platform when it lets go.
         *
         * @param suspendedByPlatform the value
         * @return this builder
         */
        public Builder suspendedByPlatform(Boolean suspendedByPlatform) {
            this.suspendedByPlatform = suspendedByPlatform;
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
         * The {@code IdentityProvider}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IdentityProvider build() {
            Utils.checkRequired(alias, "alias");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(managedByPlatform, "managed_by_platform");
            Utils.checkRequired(suspendedByPlatform, "suspended_by_platform");
            return new IdentityProvider(this);
        }
    }

    /**
     * Parse {@code json} as {@code IdentityProvider}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IdentityProvider fromJson(String json) {
        return Utils.parse(json, IdentityProvider.class);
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
