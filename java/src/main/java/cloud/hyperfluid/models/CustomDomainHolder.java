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
import java.util.UUID;

/**
 * Who holds an FQDN. Identity is filled in only for holders in the caller's own org.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomDomainHolder {
    @JsonProperty("app_slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> appSlug = JsonField.missing();

    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("harbor_slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> harborSlug = JsonField.missing();

    @JsonProperty("same_organization")
    private Boolean sameOrganization;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomDomainHolder() {}

    private CustomDomainHolder(Builder builder) {
        this.appSlug = builder.appSlug;
        this.containerAppId = builder.containerAppId;
        this.harborSlug = builder.harborSlug;
        this.sameOrganization = builder.sameOrganization;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomDomainHolder}.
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
        builder.appSlug = appSlug;
        builder.containerAppId = containerAppId;
        builder.harborSlug = harborSlug;
        builder.sameOrganization = sameOrganization;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Slug of the holding app. <code>None</code> for holders in another organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> appSlug() {
        return appSlug.asOptional();
    }

    /**
     * Console id of the holding app. <code>None</code> for holders in another organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * Harbor the holding app lives in, needed to link to it. <code>None</code> for holders in
     * another organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> harborSlug() {
        return harborSlug.asOptional();
    }

    /**
     * True when the holding app belongs to the caller's organization.
     *
     * @return the value, never null
     */
    public Boolean sameOrganization() {
        return Utils.required(sameOrganization, "same_organization");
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
        CustomDomainHolder that = (CustomDomainHolder) o;
        return Objects.equals(appSlug, that.appSlug)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(sameOrganization, that.sameOrganization)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appSlug, containerAppId, harborSlug, sameOrganization, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomDomainHolder{"
                + "appSlug="
                + appSlug
                + ", containerAppId="
                + containerAppId
                + ", harborSlug="
                + harborSlug
                + ", sameOrganization="
                + sameOrganization
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomDomainHolder}. */
    public static final class Builder {
        private JsonField<String> appSlug = JsonField.missing();
        private JsonField<UUID> containerAppId = JsonField.missing();
        private JsonField<String> harborSlug = JsonField.missing();
        private Boolean sameOrganization;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Slug of the holding app. <code>None</code> for holders in another organization.
         *
         * @param appSlug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appSlug(String appSlug) {
            this.appSlug = JsonField.ofNullable(appSlug);
            return this;
        }

        /**
         * Console id of the holding app. <code>None</code> for holders in another organization.
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * Harbor the holding app lives in, needed to link to it. <code>None</code> for holders in
         * another organization.
         *
         * @param harborSlug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = JsonField.ofNullable(harborSlug);
            return this;
        }

        /**
         * True when the holding app belongs to the caller's organization.
         *
         * @param sameOrganization the value
         * @return this builder
         */
        public Builder sameOrganization(Boolean sameOrganization) {
            this.sameOrganization = sameOrganization;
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
         * The {@code CustomDomainHolder}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomDomainHolder build() {
            Utils.checkRequired(sameOrganization, "same_organization");
            return new CustomDomainHolder(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomDomainHolder}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomDomainHolder fromJson(String json) {
        return Utils.parse(json, CustomDomainHolder.class);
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
