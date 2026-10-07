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
 * Editable Keycloak-client settings. <code>client_id</code> is not among them — the CRD marks it
 * immutable, since changing it would re-point the account's grants.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateServiceAccountCrdRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("public_client")
    private Boolean publicClient;

    @JsonProperty("redirect_uris")
    private List<String> redirectUris;

    @JsonProperty("web_origins")
    private List<String> webOrigins;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateServiceAccountCrdRequestBody() {}

    private UpdateServiceAccountCrdRequestBody(Builder builder) {
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.publicClient = builder.publicClient;
        this.redirectUris = Utils.copyList(builder.redirectUris);
        this.webOrigins = Utils.copyList(builder.webOrigins);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateServiceAccountCrdRequestBody}.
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
        builder.description = description;
        builder.enabled = enabled;
        builder.publicClient = publicClient;
        builder.redirectUris = Utils.mutableList(redirectUris);
        builder.webOrigins = Utils.mutableList(webOrigins);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * <code>true</code> switches the client to browser flow: it authenticates without a secret, and
     * its stored credentials are dropped.
     *
     * @return the value, never null
     */
    public Boolean publicClient() {
        return Utils.required(publicClient, "public_client");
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
        UpdateServiceAccountCrdRequestBody that = (UpdateServiceAccountCrdRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(publicClient, that.publicClient)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(webOrigins, that.webOrigins)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description, enabled, publicClient, redirectUris, webOrigins, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateServiceAccountCrdRequestBody{"
                + "description="
                + description
                + ", enabled="
                + enabled
                + ", publicClient="
                + publicClient
                + ", redirectUris="
                + redirectUris
                + ", webOrigins="
                + webOrigins
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateServiceAccountCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private Boolean publicClient;
        private List<String> redirectUris;
        private List<String> webOrigins;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * <code>true</code> switches the client to browser flow: it authenticates without a secret,
         * and its stored credentials are dropped.
         *
         * @param publicClient the value
         * @return this builder
         */
        public Builder publicClient(Boolean publicClient) {
            this.publicClient = publicClient;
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
         * The {@code UpdateServiceAccountCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateServiceAccountCrdRequestBody build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(publicClient, "public_client");
            Utils.checkRequired(redirectUris, "redirect_uris");
            Utils.checkRequired(webOrigins, "web_origins");
            return new UpdateServiceAccountCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateServiceAccountCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateServiceAccountCrdRequestBody fromJson(String json) {
        return Utils.parse(json, UpdateServiceAccountCrdRequestBody.class);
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
