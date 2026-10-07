// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AtlasWorkspace {
    @JsonProperty("caller_id")
    private UUID callerId;

    @JsonProperty("can_publish")
    private Boolean canPublish;

    @JsonProperty("entries")
    private List<AtlasEntry> entries;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasWorkspace() {}

    private AtlasWorkspace(Builder builder) {
        this.callerId = builder.callerId;
        this.canPublish = builder.canPublish;
        this.entries = Utils.copyList(builder.entries);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasWorkspace}.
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
        builder.callerId = callerId;
        builder.canPublish = canPublish;
        builder.entries = Utils.mutableList(entries);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Database user id, distinct from the authentication provider's subject.
     *
     * @return the value, never null
     */
    public UUID callerId() {
        return Utils.required(callerId, "caller_id");
    }

    /**
     * The {@code can_publish} property.
     *
     * @return the value, never null
     */
    public Boolean canPublish() {
        return Utils.required(canPublish, "can_publish");
    }

    /**
     * The {@code entries} property.
     *
     * @return the value, never null
     */
    public List<AtlasEntry> entries() {
        return Utils.required(entries, "entries");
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
        AtlasWorkspace that = (AtlasWorkspace) o;
        return Objects.equals(callerId, that.callerId)
                && Objects.equals(canPublish, that.canPublish)
                && Objects.equals(entries, that.entries)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(callerId, canPublish, entries, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasWorkspace{"
                + "callerId="
                + callerId
                + ", canPublish="
                + canPublish
                + ", entries="
                + entries
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasWorkspace}. */
    public static final class Builder {
        private UUID callerId;
        private Boolean canPublish;
        private List<AtlasEntry> entries;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Database user id, distinct from the authentication provider's subject.
         *
         * @param callerId the value
         * @return this builder
         */
        public Builder callerId(UUID callerId) {
            this.callerId = callerId;
            return this;
        }

        /**
         * The {@code can_publish} property.
         *
         * @param canPublish the value
         * @return this builder
         */
        public Builder canPublish(Boolean canPublish) {
            this.canPublish = canPublish;
            return this;
        }

        /**
         * The {@code entries} property.
         *
         * @param entries the value
         * @return this builder
         */
        public Builder entries(List<AtlasEntry> entries) {
            this.entries = Utils.mutableList(entries);
            return this;
        }

        /**
         * Adds an item to {@code entries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntriesItem(AtlasEntry item) {
            if (this.entries == null) {
                this.entries = new ArrayList<>();
            }
            this.entries.add(item);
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
         * The {@code AtlasWorkspace}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasWorkspace build() {
            Utils.checkRequired(callerId, "caller_id");
            Utils.checkRequired(canPublish, "can_publish");
            Utils.checkRequired(entries, "entries");
            return new AtlasWorkspace(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasWorkspace}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasWorkspace fromJson(String json) {
        return Utils.parse(json, AtlasWorkspace.class);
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
