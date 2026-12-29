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
public final class BucketObjectDetails {
    @JsonProperty("cache_control")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cacheControl = JsonField.missing();

    @JsonProperty("content_disposition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> contentDisposition = JsonField.missing();

    @JsonProperty("content_encoding")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> contentEncoding = JsonField.missing();

    @JsonProperty("content_language")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> contentLanguage = JsonField.missing();

    @JsonProperty("content_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> contentType = JsonField.missing();

    @JsonProperty("etag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> etag = JsonField.missing();

    @JsonProperty("metadata")
    private Map<String, String> metadata;

    @JsonProperty("storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClass = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<BucketTagInput>> tags = JsonField.missing();

    @JsonProperty("version_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> versionId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketObjectDetails() {}

    private BucketObjectDetails(Builder builder) {
        this.cacheControl = builder.cacheControl;
        this.contentDisposition = builder.contentDisposition;
        this.contentEncoding = builder.contentEncoding;
        this.contentLanguage = builder.contentLanguage;
        this.contentType = builder.contentType;
        this.etag = builder.etag;
        this.metadata = Utils.copyMap(builder.metadata);
        this.storageClass = builder.storageClass;
        this.tags = builder.tags.map(Utils::copyList);
        this.versionId = builder.versionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketObjectDetails}.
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
        builder.cacheControl = cacheControl;
        builder.contentDisposition = contentDisposition;
        builder.contentEncoding = contentEncoding;
        builder.contentLanguage = contentLanguage;
        builder.contentType = contentType;
        builder.etag = etag;
        builder.metadata = Utils.mutableMap(metadata);
        builder.storageClass = storageClass;
        builder.tags = tags.map(Utils::mutableList);
        builder.versionId = versionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cache_control} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cacheControl() {
        return cacheControl.asOptional();
    }

    /**
     * The {@code content_disposition} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> contentDisposition() {
        return contentDisposition.asOptional();
    }

    /**
     * The {@code content_encoding} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> contentEncoding() {
        return contentEncoding.asOptional();
    }

    /**
     * The {@code content_language} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> contentLanguage() {
        return contentLanguage.asOptional();
    }

    /**
     * The {@code content_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> contentType() {
        return contentType.asOptional();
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
     * The object's <code>x-amz-meta-*</code> headers, without this prefix.
     *
     * @return the value, never null
     */
    public Map<String, String> metadata() {
        return Utils.required(metadata, "metadata");
    }

    /**
     * Absent when the storage names none: its default class.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClass() {
        return storageClass.asOptional();
    }

    /**
     * Absent when the storage did not return them, for instance because it has no object tags.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<BucketTagInput>> tags() {
        return tags.asOptional();
    }

    /**
     * Absent on a bucket that was never versioned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> versionId() {
        return versionId.asOptional();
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
        BucketObjectDetails that = (BucketObjectDetails) o;
        return Objects.equals(cacheControl, that.cacheControl)
                && Objects.equals(contentDisposition, that.contentDisposition)
                && Objects.equals(contentEncoding, that.contentEncoding)
                && Objects.equals(contentLanguage, that.contentLanguage)
                && Objects.equals(contentType, that.contentType)
                && Objects.equals(etag, that.etag)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(tags, that.tags)
                && Objects.equals(versionId, that.versionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cacheControl,
                contentDisposition,
                contentEncoding,
                contentLanguage,
                contentType,
                etag,
                metadata,
                storageClass,
                tags,
                versionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketObjectDetails{"
                + "cacheControl="
                + cacheControl
                + ", contentDisposition="
                + contentDisposition
                + ", contentEncoding="
                + contentEncoding
                + ", contentLanguage="
                + contentLanguage
                + ", contentType="
                + contentType
                + ", etag="
                + etag
                + ", metadata="
                + metadata
                + ", storageClass="
                + storageClass
                + ", tags="
                + tags
                + ", versionId="
                + versionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketObjectDetails}. */
    public static final class Builder {
        private JsonField<String> cacheControl = JsonField.missing();
        private JsonField<String> contentDisposition = JsonField.missing();
        private JsonField<String> contentEncoding = JsonField.missing();
        private JsonField<String> contentLanguage = JsonField.missing();
        private JsonField<String> contentType = JsonField.missing();
        private JsonField<String> etag = JsonField.missing();
        private Map<String, String> metadata;
        private JsonField<String> storageClass = JsonField.missing();
        private JsonField<List<BucketTagInput>> tags = JsonField.missing();
        private JsonField<String> versionId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cache_control} property.
         *
         * @param cacheControl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cacheControl(String cacheControl) {
            this.cacheControl = JsonField.ofNullable(cacheControl);
            return this;
        }

        /**
         * The {@code content_disposition} property.
         *
         * @param contentDisposition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contentDisposition(String contentDisposition) {
            this.contentDisposition = JsonField.ofNullable(contentDisposition);
            return this;
        }

        /**
         * The {@code content_encoding} property.
         *
         * @param contentEncoding the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contentEncoding(String contentEncoding) {
            this.contentEncoding = JsonField.ofNullable(contentEncoding);
            return this;
        }

        /**
         * The {@code content_language} property.
         *
         * @param contentLanguage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contentLanguage(String contentLanguage) {
            this.contentLanguage = JsonField.ofNullable(contentLanguage);
            return this;
        }

        /**
         * The {@code content_type} property.
         *
         * @param contentType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contentType(String contentType) {
            this.contentType = JsonField.ofNullable(contentType);
            return this;
        }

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
         * The object's <code>x-amz-meta-*</code> headers, without this prefix.
         *
         * @param metadata the value
         * @return this builder
         */
        public Builder metadata(Map<String, String> metadata) {
            this.metadata = Utils.mutableMap(metadata);
            return this;
        }

        /**
         * Puts an entry in {@code metadata}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putMetadataItem(String key, String item) {
            if (this.metadata == null) {
                this.metadata = new LinkedHashMap<>();
            }
            this.metadata.put(key, item);
            return this;
        }

        /**
         * Absent when the storage names none: its default class.
         *
         * @param storageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = JsonField.ofNullable(storageClass);
            return this;
        }

        /**
         * Absent when the storage did not return them, for instance because it has no object tags.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<BucketTagInput> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(BucketTagInput item) {
            List<BucketTagInput> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Absent on a bucket that was never versioned.
         *
         * @param versionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder versionId(String versionId) {
            this.versionId = JsonField.ofNullable(versionId);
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
         * The {@code BucketObjectDetails}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketObjectDetails build() {
            Utils.checkRequired(metadata, "metadata");
            return new BucketObjectDetails(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketObjectDetails}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketObjectDetails fromJson(String json) {
        return Utils.parse(json, BucketObjectDetails.class);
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
