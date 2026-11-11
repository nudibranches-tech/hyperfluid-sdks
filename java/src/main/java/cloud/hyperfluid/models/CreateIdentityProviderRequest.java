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
public final class CreateIdentityProviderRequest {
    @JsonProperty("alias")
    private String alias;

    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("client_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientSecret = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("kind")
    private IdentityProviderKind kind;

    @JsonProperty("oidc_base_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> oidcBaseUrl = JsonField.missing();

    @JsonProperty("saml")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SamlSettings> saml = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateIdentityProviderRequest() {}

    private CreateIdentityProviderRequest(Builder builder) {
        this.alias = builder.alias;
        this.clientId = builder.clientId;
        this.clientSecret = builder.clientSecret;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.kind = builder.kind;
        this.oidcBaseUrl = builder.oidcBaseUrl;
        this.saml = builder.saml;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateIdentityProviderRequest}.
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
        builder.clientSecret = clientSecret;
        builder.displayName = displayName;
        builder.enabled = enabled;
        builder.kind = kind;
        builder.oidcBaseUrl = oidcBaseUrl;
        builder.saml = saml;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code alias} property.
     *
     * @return the value, never null
     */
    public String alias() {
        return Utils.required(alias, "alias");
    }

    /**
     * Required for <code>github</code>, <code>google</code> and <code>oidc</code>; must be absent
     * for <code>saml</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * Required for <code>github</code>, <code>google</code> and <code>oidc</code>; pushed to
     * Keycloak and never stored console-side. Must be absent for <code>saml</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientSecret() {
        return clientSecret.asOptional();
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
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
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
     * Required when <code>kind</code> is <code>oidc</code>.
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
        CreateIdentityProviderRequest that = (CreateIdentityProviderRequest) o;
        return Objects.equals(alias, that.alias)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(kind, that.kind)
                && Objects.equals(oidcBaseUrl, that.oidcBaseUrl)
                && Objects.equals(saml, that.saml)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alias,
                clientId,
                clientSecret,
                displayName,
                enabled,
                kind,
                oidcBaseUrl,
                saml,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateIdentityProviderRequest{"
                + "alias="
                + alias
                + ", clientId="
                + clientId
                + ", clientSecret="
                + clientSecret
                + ", displayName="
                + displayName
                + ", enabled="
                + enabled
                + ", kind="
                + kind
                + ", oidcBaseUrl="
                + oidcBaseUrl
                + ", saml="
                + saml
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateIdentityProviderRequest}. */
    public static final class Builder {
        private String alias;
        private JsonField<String> clientId = JsonField.missing();
        private JsonField<String> clientSecret = JsonField.missing();
        private String displayName;
        private Boolean enabled;
        private IdentityProviderKind kind;
        private JsonField<String> oidcBaseUrl = JsonField.missing();
        private JsonField<SamlSettings> saml = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code alias} property.
         *
         * @param alias the value
         * @return this builder
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * Required for <code>github</code>, <code>google</code> and <code>oidc</code>; must be
         * absent for <code>saml</code>.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * Required for <code>github</code>, <code>google</code> and <code>oidc</code>; pushed to
         * Keycloak and never stored console-side. Must be absent for <code>saml</code>.
         *
         * @param clientSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = JsonField.ofNullable(clientSecret);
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
         * Required when <code>kind</code> is <code>oidc</code>.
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
         * The {@code CreateIdentityProviderRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateIdentityProviderRequest build() {
            Utils.checkRequired(alias, "alias");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(kind, "kind");
            return new CreateIdentityProviderRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateIdentityProviderRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateIdentityProviderRequest fromJson(String json) {
        return Utils.parse(json, CreateIdentityProviderRequest.class);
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
