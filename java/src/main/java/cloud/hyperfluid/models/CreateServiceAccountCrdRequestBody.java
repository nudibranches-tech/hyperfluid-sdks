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
 * The Keycloak client settings that can be chosen up front.
 *
 * <p>All of them are optional and fall back to the confidential-machine-account defaults this
 * endpoint has always applied, so a caller that only sends <code>client_id</code> gets exactly the
 * account it used to get. <code>public_client</code> is worth setting here rather than editing
 * afterwards: switching a confidential client to public later destroys its stored secret and there
 * is no way to recover the old one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateServiceAccountCrdRequestBody {
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enabled = JsonField.missing();

    @JsonProperty("public_client")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> publicClient = JsonField.missing();

    @JsonProperty("redirect_uris")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> redirectUris = JsonField.missing();

    @JsonProperty("web_origins")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> webOrigins = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateServiceAccountCrdRequestBody() {}

    private CreateServiceAccountCrdRequestBody(Builder builder) {
        this.clientId = builder.clientId;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.publicClient = builder.publicClient;
        this.redirectUris = builder.redirectUris.map(Utils::copyList);
        this.webOrigins = builder.webOrigins.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateServiceAccountCrdRequestBody}.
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
        builder.displayName = displayName;
        builder.enabled = enabled;
        builder.publicClient = publicClient;
        builder.redirectUris = redirectUris.map(Utils::mutableList);
        builder.webOrigins = webOrigins.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Keycloak client id, also the name of the <code>ServiceAccount</code> resource: lowercase
     * letters, digits and hyphens. Clients usually derive it from <code>display_name</code> as a
     * slug.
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
     * Human-readable name shown in the console; any characters. Defaults to <code>client_id</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> enabled() {
        return enabled.asOptional();
    }

    /**
     * The {@code public_client} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> publicClient() {
        return publicClient.asOptional();
    }

    /**
     * The {@code redirect_uris} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> redirectUris() {
        return redirectUris.asOptional();
    }

    /**
     * The {@code web_origins} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> webOrigins() {
        return webOrigins.asOptional();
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
        CreateServiceAccountCrdRequestBody that = (CreateServiceAccountCrdRequestBody) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(publicClient, that.publicClient)
                && Objects.equals(redirectUris, that.redirectUris)
                && Objects.equals(webOrigins, that.webOrigins)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                description,
                displayName,
                enabled,
                publicClient,
                redirectUris,
                webOrigins,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateServiceAccountCrdRequestBody{"
                + "clientId="
                + clientId
                + ", description="
                + description
                + ", displayName="
                + displayName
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

    /** Builds {@link CreateServiceAccountCrdRequestBody}. */
    public static final class Builder {
        private String clientId;
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<Boolean> enabled = JsonField.missing();
        private JsonField<Boolean> publicClient = JsonField.missing();
        private JsonField<List<String>> redirectUris = JsonField.missing();
        private JsonField<List<String>> webOrigins = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Keycloak client id, also the name of the <code>ServiceAccount</code> resource:
         * lowercase letters, digits and hyphens. Clients usually derive it from <code>display_name
         * </code> as a slug.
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
         * Human-readable name shown in the console; any characters. Defaults to <code>client_id
         * </code>.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = JsonField.ofNullable(enabled);
            return this;
        }

        /**
         * The {@code public_client} property.
         *
         * @param publicClient the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder publicClient(Boolean publicClient) {
            this.publicClient = JsonField.ofNullable(publicClient);
            return this;
        }

        /**
         * The {@code redirect_uris} property.
         *
         * @param redirectUris the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder redirectUris(List<String> redirectUris) {
            this.redirectUris = JsonField.ofNullable(Utils.mutableList(redirectUris));
            return this;
        }

        /**
         * Adds an item to {@code redirect_uris}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRedirectUrisItem(String item) {
            List<String> items = this.redirectUris.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.redirectUris = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code web_origins} property.
         *
         * @param webOrigins the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder webOrigins(List<String> webOrigins) {
            this.webOrigins = JsonField.ofNullable(Utils.mutableList(webOrigins));
            return this;
        }

        /**
         * Adds an item to {@code web_origins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWebOriginsItem(String item) {
            List<String> items = this.webOrigins.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.webOrigins = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code CreateServiceAccountCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateServiceAccountCrdRequestBody build() {
            Utils.checkRequired(clientId, "client_id");
            return new CreateServiceAccountCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateServiceAccountCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateServiceAccountCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateServiceAccountCrdRequestBody.class);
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
