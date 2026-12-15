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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PoolConnectionSpec {
    @JsonProperty("allowedGroups")
    private List<String> allowedGroups;

    @JsonProperty("clientId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("clientSecretName")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientSecretName = JsonField.missing();

    @JsonProperty("displayName")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("issuerUrl")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> issuerUrl = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("preset")
    private ConnectionPreset preset;

    @JsonProperty("scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PoolConnectionSpec() {}

    private PoolConnectionSpec(Builder builder) {
        this.allowedGroups = Utils.copyList(builder.allowedGroups);
        this.clientId = builder.clientId;
        this.clientSecretName = builder.clientSecretName;
        this.displayName = builder.displayName;
        this.issuerUrl = builder.issuerUrl;
        this.name = builder.name;
        this.preset = builder.preset;
        this.scopes = builder.scopes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PoolConnectionSpec}.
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
        builder.allowedGroups = Utils.mutableList(allowedGroups);
        builder.clientId = clientId;
        builder.clientSecretName = clientSecretName;
        builder.displayName = displayName;
        builder.issuerUrl = issuerUrl;
        builder.name = name;
        builder.preset = preset;
        builder.scopes = scopes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>HyperfluidOrganization</code> only: groups allowed in. Empty = every member.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedGroups() {
        return Optional.ofNullable(allowedGroups);
    }

    /**
     * Not used by <code>HyperfluidOrganization</code>, whose client the operator manages.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * Secret Manager secret of the organization holding the client secret, resolved by the operator
     * like a container app's env secret reference.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientSecretName() {
        return clientSecretName.asOptional();
    }

    /**
     * Label of the sign-in button. Absent = the preset's name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * Required for <code>Oidc</code>; ignored by presets with a fixed issuer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> issuerUrl() {
        return issuerUrl.asOptional();
    }

    /**
     * Stable identifier, part of the callback URL registered at the provider.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
     * Space-separated scopes. Absent = the preset's scopes.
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
        PoolConnectionSpec that = (PoolConnectionSpec) o;
        return Objects.equals(allowedGroups, that.allowedGroups)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(clientSecretName, that.clientSecretName)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(issuerUrl, that.issuerUrl)
                && Objects.equals(name, that.name)
                && Objects.equals(preset, that.preset)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowedGroups,
                clientId,
                clientSecretName,
                displayName,
                issuerUrl,
                name,
                preset,
                scopes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PoolConnectionSpec{"
                + "allowedGroups="
                + allowedGroups
                + ", clientId="
                + clientId
                + ", clientSecretName="
                + clientSecretName
                + ", displayName="
                + displayName
                + ", issuerUrl="
                + issuerUrl
                + ", name="
                + name
                + ", preset="
                + preset
                + ", scopes="
                + scopes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PoolConnectionSpec}. */
    public static final class Builder {
        private List<String> allowedGroups;
        private JsonField<String> clientId = JsonField.missing();
        private JsonField<String> clientSecretName = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> issuerUrl = JsonField.missing();
        private String name;
        private ConnectionPreset preset;
        private JsonField<String> scopes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>HyperfluidOrganization</code> only: groups allowed in. Empty = every member.
         *
         * @param allowedGroups the value
         * @return this builder
         */
        public Builder allowedGroups(List<String> allowedGroups) {
            this.allowedGroups = Utils.mutableList(allowedGroups);
            return this;
        }

        /**
         * Adds an item to {@code allowedGroups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedGroupsItem(String item) {
            if (this.allowedGroups == null) {
                this.allowedGroups = new ArrayList<>();
            }
            this.allowedGroups.add(item);
            return this;
        }

        /**
         * Not used by <code>HyperfluidOrganization</code>, whose client the operator manages.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * Secret Manager secret of the organization holding the client secret, resolved by the
         * operator like a container app's env secret reference.
         *
         * @param clientSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSecretName(String clientSecretName) {
            this.clientSecretName = JsonField.ofNullable(clientSecretName);
            return this;
        }

        /**
         * Label of the sign-in button. Absent = the preset's name.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * Required for <code>Oidc</code>; ignored by presets with a fixed issuer.
         *
         * @param issuerUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder issuerUrl(String issuerUrl) {
            this.issuerUrl = JsonField.ofNullable(issuerUrl);
            return this;
        }

        /**
         * Stable identifier, part of the callback URL registered at the provider.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * Space-separated scopes. Absent = the preset's scopes.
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
         * The {@code PoolConnectionSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PoolConnectionSpec build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(preset, "preset");
            return new PoolConnectionSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code PoolConnectionSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PoolConnectionSpec fromJson(String json) {
        return Utils.parse(json, PoolConnectionSpec.class);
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
