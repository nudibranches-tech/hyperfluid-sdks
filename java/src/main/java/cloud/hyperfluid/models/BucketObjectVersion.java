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

/**
 * One version of an object, or the delete marker a delete left in its place.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketObjectVersion {
    @JsonProperty("etag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> etag = JsonField.missing();

    @JsonProperty("is_delete_marker")
    private Boolean isDeleteMarker;

    @JsonProperty("is_latest")
    private Boolean isLatest;

    @JsonProperty("key")
    private String key;

    @JsonProperty("last_modified")
    private String lastModified;

    @JsonProperty("size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> size = JsonField.missing();

    @JsonProperty("version_id")
    private String versionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketObjectVersion() {}

    private BucketObjectVersion(Builder builder) {
        this.etag = builder.etag;
        this.isDeleteMarker = builder.isDeleteMarker;
        this.isLatest = builder.isLatest;
        this.key = builder.key;
        this.lastModified = builder.lastModified;
        this.size = builder.size;
        this.versionId = builder.versionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketObjectVersion}.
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
        builder.etag = etag;
        builder.isDeleteMarker = isDeleteMarker;
        builder.isLatest = isLatest;
        builder.key = key;
        builder.lastModified = lastModified;
        builder.size = size;
        builder.versionId = versionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code etag} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> etag() {
        return etag.asOptional();
    }

    /**
     * The {@code is_delete_marker} property.
     *
     * @return the value, never null
     */
    public Boolean isDeleteMarker() {
        return Utils.required(isDeleteMarker, "is_delete_marker");
    }

    /**
     * Whether this is what a plain read of the key answers. A latest delete marker means the key
     * reads as deleted.
     *
     * @return the value, never null
     */
    public Boolean isLatest() {
        return Utils.required(isLatest, "is_latest");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code last_modified} property.
     *
     * @return the value, never null
     */
    public String lastModified() {
        return Utils.required(lastModified, "last_modified");
    }

    /**
     * Absent on a delete marker.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> size() {
        return size.asOptional();
    }

    /**
     * <code>null</code> names the version written before versioning was enabled.
     *
     * @return the value, never null
     */
    public String versionId() {
        return Utils.required(versionId, "version_id");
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
        BucketObjectVersion that = (BucketObjectVersion) o;
        return Objects.equals(etag, that.etag)
                && Objects.equals(isDeleteMarker, that.isDeleteMarker)
                && Objects.equals(isLatest, that.isLatest)
                && Objects.equals(key, that.key)
                && Objects.equals(lastModified, that.lastModified)
                && Objects.equals(size, that.size)
                && Objects.equals(versionId, that.versionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                etag,
                isDeleteMarker,
                isLatest,
                key,
                lastModified,
                size,
                versionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketObjectVersion{"
                + "etag="
                + etag
                + ", isDeleteMarker="
                + isDeleteMarker
                + ", isLatest="
                + isLatest
                + ", key="
                + key
                + ", lastModified="
                + lastModified
                + ", size="
                + size
                + ", versionId="
                + versionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketObjectVersion}. */
    public static final class Builder {
        private JsonField<String> etag = JsonField.missing();
        private Boolean isDeleteMarker;
        private Boolean isLatest;
        private String key;
        private String lastModified;
        private JsonField<Long> size = JsonField.missing();
        private String versionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code etag} property.
         *
         * @param etag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = JsonField.ofNullable(etag);
            return this;
        }

        /**
         * The {@code is_delete_marker} property.
         *
         * @param isDeleteMarker the value
         * @return this builder
         */
        public Builder isDeleteMarker(Boolean isDeleteMarker) {
            this.isDeleteMarker = isDeleteMarker;
            return this;
        }

        /**
         * Whether this is what a plain read of the key answers. A latest delete marker means the
         * key reads as deleted.
         *
         * @param isLatest the value
         * @return this builder
         */
        public Builder isLatest(Boolean isLatest) {
            this.isLatest = isLatest;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code last_modified} property.
         *
         * @param lastModified the value
         * @return this builder
         */
        public Builder lastModified(String lastModified) {
            this.lastModified = lastModified;
            return this;
        }

        /**
         * Absent on a delete marker.
         *
         * @param size the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder size(Long size) {
            this.size = JsonField.ofNullable(size);
            return this;
        }

        /**
         * <code>null</code> names the version written before versioning was enabled.
         *
         * @param versionId the value
         * @return this builder
         */
        public Builder versionId(String versionId) {
            this.versionId = versionId;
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
         * The {@code BucketObjectVersion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketObjectVersion build() {
            Utils.checkRequired(isDeleteMarker, "is_delete_marker");
            Utils.checkRequired(isLatest, "is_latest");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(lastModified, "last_modified");
            Utils.checkRequired(versionId, "version_id");
            return new BucketObjectVersion(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketObjectVersion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketObjectVersion fromJson(String json) {
        return Utils.parse(json, BucketObjectVersion.class);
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
