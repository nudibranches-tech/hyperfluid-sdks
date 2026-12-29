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
public final class SetHarborEgressRequest {
    @JsonProperty("entries")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<HarborEgressEntryDto>> entries = JsonField.missing();

    @JsonProperty("follows_organization")
    private Boolean followsOrganization;

    @JsonProperty("resource_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceVersion = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetHarborEgressRequest() {}

    private SetHarborEgressRequest(Builder builder) {
        this.entries = builder.entries.map(Utils::copyList);
        this.followsOrganization = builder.followsOrganization;
        this.resourceVersion = builder.resourceVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetHarborEgressRequest}.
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
        builder.entries = entries.map(Utils::mutableList);
        builder.followsOrganization = followsOrganization;
        builder.resourceVersion = resourceVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entries} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<HarborEgressEntryDto>> entries() {
        return entries.asOptional();
    }

    /**
     * The {@code follows_organization} property.
     *
     * @return the value, never null
     */
    public Boolean followsOrganization() {
        return Utils.required(followsOrganization, "follows_organization");
    }

    /**
     * The version the environment's list was read at. When given and the list changed since,
     * nothing is written: 409 <code>concurrent_write</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceVersion() {
        return resourceVersion.asOptional();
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
        SetHarborEgressRequest that = (SetHarborEgressRequest) o;
        return Objects.equals(entries, that.entries)
                && Objects.equals(followsOrganization, that.followsOrganization)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entries, followsOrganization, resourceVersion, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetHarborEgressRequest{"
                + "entries="
                + entries
                + ", followsOrganization="
                + followsOrganization
                + ", resourceVersion="
                + resourceVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetHarborEgressRequest}. */
    public static final class Builder {
        private JsonField<List<HarborEgressEntryDto>> entries = JsonField.missing();
        private Boolean followsOrganization;
        private JsonField<String> resourceVersion = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entries} property.
         *
         * @param entries the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entries(List<HarborEgressEntryDto> entries) {
            this.entries = JsonField.ofNullable(Utils.mutableList(entries));
            return this;
        }

        /**
         * Adds an item to {@code entries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntriesItem(HarborEgressEntryDto item) {
            List<HarborEgressEntryDto> items = this.entries.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.entries = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code follows_organization} property.
         *
         * @param followsOrganization the value
         * @return this builder
         */
        public Builder followsOrganization(Boolean followsOrganization) {
            this.followsOrganization = followsOrganization;
            return this;
        }

        /**
         * The version the environment's list was read at. When given and the list changed since,
         * nothing is written: 409 <code>concurrent_write</code>.
         *
         * @param resourceVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceVersion(String resourceVersion) {
            this.resourceVersion = JsonField.ofNullable(resourceVersion);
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
         * The {@code SetHarborEgressRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetHarborEgressRequest build() {
            Utils.checkRequired(followsOrganization, "follows_organization");
            return new SetHarborEgressRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetHarborEgressRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetHarborEgressRequest fromJson(String json) {
        return Utils.parse(json, SetHarborEgressRequest.class);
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
