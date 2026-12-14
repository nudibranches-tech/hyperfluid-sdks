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
public final class OrganizationConnectionSpec {
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_secret")
    private String clientSecret;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("issuer_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> issuerUrl = JsonField.missing();

    @JsonProperty("preset")
    private ConnectionPreset preset;

    @JsonProperty("scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationConnectionSpec() {}

    private OrganizationConnectionSpec(Builder builder) {
        this.clientId = builder.clientId;
        this.clientSecret = builder.clientSecret;
        this.displayName = builder.displayName;
        this.issuerUrl = builder.issuerUrl;
        this.preset = builder.preset;
        this.scopes = builder.scopes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationConnectionSpec}.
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
        builder.displayName = displayName;
        builder.issuerUrl = issuerUrl;
        builder.preset = preset;
        builder.scopes = scopes;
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
     * @return the value, never null
     */
    public String clientSecret() {
        return Utils.required(clientSecret, "client_secret");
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
     * The {@code issuer_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> issuerUrl() {
        return issuerUrl.asOptional();
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, never null
     */
    public ConnectionPreset preset() {
        return Utils.required(preset, "preset");
    }

    /**
     * The {@code scopes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopes() {
        return scopes.asOptional();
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
        OrganizationConnectionSpec that = (OrganizationConnectionSpec) o;
        return Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecret, that.clientSecret)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(issuerUrl, that.issuerUrl)
                && Objects.equals(preset, that.preset)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientId,
                clientSecret,
                displayName,
                issuerUrl,
                preset,
                scopes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationConnectionSpec{"
                + "clientId="
                + clientId
                + ", clientSecret="
                + clientSecret
                + ", displayName="
                + displayName
                + ", issuerUrl="
                + issuerUrl
                + ", preset="
                + preset
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationConnectionSpec}. */
    public static final class Builder {
        private String clientId;
        private String clientSecret;
        private String displayName;
        private JsonField<String> issuerUrl = JsonField.missing();
        private ConnectionPreset preset;
        private JsonField<String> scopes = JsonField.missing();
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
         * @param clientSecret the value
         * @return this builder
         */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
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
         * The {@code issuer_url} property.
         *
         * @param issuerUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder issuerUrl(String issuerUrl) {
            this.issuerUrl = JsonField.ofNullable(issuerUrl);
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(ConnectionPreset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * The {@code scopes} property.
         *
         * @param scopes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopes(String scopes) {
            this.scopes = JsonField.ofNullable(scopes);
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
         * The {@code OrganizationConnectionSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationConnectionSpec build() {
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(clientSecret, "client_secret");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(preset, "preset");
            return new OrganizationConnectionSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationConnectionSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationConnectionSpec fromJson(String json) {
        return Utils.parse(json, OrganizationConnectionSpec.class);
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
