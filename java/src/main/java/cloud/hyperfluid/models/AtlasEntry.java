// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Unions;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class AtlasEntry {
    @JsonProperty("id")
    private UUID id;

    @JsonProperty("owner_id")
    private UUID ownerId;

    @JsonProperty("revision")
    private Long revision;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasEntry() {}

    private AtlasEntry(Builder builder) {
        this.id = builder.id;
        this.ownerId = builder.ownerId;
        this.revision = builder.revision;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasEntry}.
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
        builder.id = id;
        builder.ownerId = ownerId;
        builder.revision = revision;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link AtlasSaveEntry}, which this schema extends.
     *
     * @return the properties of this part
     */
    public AtlasSaveEntry atlasSaveEntry() {
        return Unions.convert(additionalProperties, AtlasSaveEntry.class);
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code owner_id} property.
     *
     * @return the value, never null
     */
    public UUID ownerId() {
        return Utils.required(ownerId, "owner_id");
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Long revision() {
        return Utils.required(revision, "revision");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(atlasSaveEntry().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        AtlasEntry that = (AtlasEntry) o;
        return Objects.equals(id, that.id)
                && Objects.equals(ownerId, that.ownerId)
                && Objects.equals(revision, that.revision)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, ownerId, revision, updatedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasEntry{"
                + "id="
                + id
                + ", ownerId="
                + ownerId
                + ", revision="
                + revision
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasEntry}. */
    public static final class Builder {
        private UUID id;
        private UUID ownerId;
        private Long revision;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link AtlasSaveEntry}, which this schema extends.
         *
         * @param atlasSaveEntry the properties
         * @return this builder
         */
        public Builder atlasSaveEntry(AtlasSaveEntry atlasSaveEntry) {
            additionalProperties.putAll(Utils.properties(atlasSaveEntry));
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code owner_id} property.
         *
         * @param ownerId the value
         * @return this builder
         */
        public Builder ownerId(UUID ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code AtlasEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasEntry build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(ownerId, "owner_id");
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(updatedAt, "updated_at");
            return new AtlasEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasEntry fromJson(String json) {
        return Utils.parse(json, AtlasEntry.class);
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
