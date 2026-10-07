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
public final class BucketObject {
    @JsonProperty("etag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> etag = JsonField.missing();

    @JsonProperty("key")
    private String key;

    @JsonProperty("last_modified")
    private String lastModified;

    @JsonProperty("size")
    private Long size;

    @JsonProperty("storage_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageClass = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketObject() {}

    private BucketObject(Builder builder) {
        this.etag = builder.etag;
        this.key = builder.key;
        this.lastModified = builder.lastModified;
        this.size = builder.size;
        this.storageClass = builder.storageClass;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketObject}.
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
        builder.key = key;
        builder.lastModified = lastModified;
        builder.size = size;
        builder.storageClass = storageClass;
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
     * The {@code size} property.
     *
     * @return the value, never null
     */
    public Long size() {
        return Utils.required(size, "size");
    }

    /**
     * The {@code storage_class} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageClass() {
        return storageClass.asOptional();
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
        BucketObject that = (BucketObject) o;
        return Objects.equals(etag, that.etag)
                && Objects.equals(key, that.key)
                && Objects.equals(lastModified, that.lastModified)
                && Objects.equals(size, that.size)
                && Objects.equals(storageClass, that.storageClass)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(etag, key, lastModified, size, storageClass, additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketObject{"
                + "etag="
                + etag
                + ", key="
                + key
                + ", lastModified="
                + lastModified
                + ", size="
                + size
                + ", storageClass="
                + storageClass
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketObject}. */
    public static final class Builder {
        private JsonField<String> etag = JsonField.missing();
        private String key;
        private String lastModified;
        private Long size;
        private JsonField<String> storageClass = JsonField.missing();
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
         * The {@code size} property.
         *
         * @param size the value
         * @return this builder
         */
        public Builder size(Long size) {
            this.size = size;
            return this;
        }

        /**
         * The {@code storage_class} property.
         *
         * @param storageClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageClass(String storageClass) {
            this.storageClass = JsonField.ofNullable(storageClass);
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
         * The {@code BucketObject}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketObject build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(lastModified, "last_modified");
            Utils.checkRequired(size, "size");
            return new BucketObject(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketObject}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketObject fromJson(String json) {
        return Utils.parse(json, BucketObject.class);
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
