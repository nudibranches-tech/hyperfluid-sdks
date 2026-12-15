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
 * OIDC authentication for a container app.
 *
 * <p>When present and <code>enabled</code>, the operator provisions an OIDC client in the harbor's
 * organization realm and injects its configuration into the pod as environment variables (<code>
 * OIDC_ISSUER_URL</code>, <code>OIDC_CLIENT_ID</code>, <code>OIDC_SCOPES</code>, and — for <code>
 * Confidential</code> clients — <code>OIDC_CLIENT_SECRET</code>). The container is responsible for
 * performing the OIDC flow itself against that config.
 *
 * <p>The provisioned client is deleted when the app is removed or when <code>enabled</code> flips
 * to false.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuthSpec {
    @JsonProperty("callbackPaths")
    private List<String> callbackPaths;

    @JsonProperty("clientKind")
    private OidcClientKind clientKind;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("extraRedirectUris")
    private List<String> extraRedirectUris;

    @JsonProperty("provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AuthProvider> provider = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuthSpec() {}

    private AuthSpec(Builder builder) {
        this.callbackPaths = Utils.copyList(builder.callbackPaths);
        this.clientKind = builder.clientKind;
        this.enabled = builder.enabled;
        this.extraRedirectUris = Utils.copyList(builder.extraRedirectUris);
        this.provider = builder.provider;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuthSpec}.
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
        builder.callbackPaths = Utils.mutableList(callbackPaths);
        builder.clientKind = clientKind;
        builder.enabled = enabled;
        builder.extraRedirectUris = Utils.mutableList(extraRedirectUris);
        builder.provider = provider;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Paths the identity provider may redirect back to, on each of the app's hostnames (e.g. <code>
     * /auth/callback</code>). Empty = any path on the app's own hostnames.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> callbackPaths() {
        return Optional.ofNullable(callbackPaths);
    }

    /**
     * The {@code clientKind} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OidcClientKind> clientKind() {
        return Optional.ofNullable(clientKind);
    }

    /**
     * Whether the operator provisions an OIDC client for this app.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * Absolute redirect URIs accepted on top of the app's hostnames, e.g. a local development
     * callback.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> extraRedirectUris() {
        return Optional.ofNullable(extraRedirectUris);
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AuthProvider> provider() {
        return provider.asOptional();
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
        AuthSpec that = (AuthSpec) o;
        return Objects.equals(callbackPaths, that.callbackPaths)
                && Objects.equals(clientKind, that.clientKind)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(extraRedirectUris, that.extraRedirectUris)
                && Objects.equals(provider, that.provider)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                callbackPaths,
                clientKind,
                enabled,
                extraRedirectUris,
                provider,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AuthSpec{"
                + "callbackPaths="
                + callbackPaths
                + ", clientKind="
                + clientKind
                + ", enabled="
                + enabled
                + ", extraRedirectUris="
                + extraRedirectUris
                + ", provider="
                + provider
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuthSpec}. */
    public static final class Builder {
        private List<String> callbackPaths;
        private OidcClientKind clientKind;
        private Boolean enabled;
        private List<String> extraRedirectUris;
        private JsonField<AuthProvider> provider = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Paths the identity provider may redirect back to, on each of the app's hostnames (e.g.
         * <code>/auth/callback</code>). Empty = any path on the app's own hostnames.
         *
         * @param callbackPaths the value
         * @return this builder
         */
        public Builder callbackPaths(List<String> callbackPaths) {
            this.callbackPaths = Utils.mutableList(callbackPaths);
            return this;
        }

        /**
         * Adds an item to {@code callbackPaths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCallbackPathsItem(String item) {
            if (this.callbackPaths == null) {
                this.callbackPaths = new ArrayList<>();
            }
            this.callbackPaths.add(item);
            return this;
        }

        /**
         * The {@code clientKind} property.
         *
         * @param clientKind the value
         * @return this builder
         */
        public Builder clientKind(OidcClientKind clientKind) {
            this.clientKind = clientKind;
            return this;
        }

        /**
         * Whether the operator provisions an OIDC client for this app.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Absolute redirect URIs accepted on top of the app's hostnames, e.g. a local development
         * callback.
         *
         * @param extraRedirectUris the value
         * @return this builder
         */
        public Builder extraRedirectUris(List<String> extraRedirectUris) {
            this.extraRedirectUris = Utils.mutableList(extraRedirectUris);
            return this;
        }

        /**
         * Adds an item to {@code extraRedirectUris}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraRedirectUrisItem(String item) {
            if (this.extraRedirectUris == null) {
                this.extraRedirectUris = new ArrayList<>();
            }
            this.extraRedirectUris.add(item);
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder provider(AuthProvider provider) {
            this.provider = JsonField.ofNullable(provider);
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
         * The {@code AuthSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuthSpec build() {
            return new AuthSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuthSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuthSpec fromJson(String json) {
        return Utils.parse(json, AuthSpec.class);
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
