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
public final class BucketObjectVersionListing {
    @JsonProperty("common_prefixes")
    private List<String> commonPrefixes;

    @JsonProperty("is_truncated")
    private Boolean isTruncated;

    @JsonProperty("next_key_marker")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextKeyMarker = JsonField.missing();

    @JsonProperty("next_version_id_marker")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextVersionIdMarker = JsonField.missing();

    @JsonProperty("prefix")
    private String prefix;

    @JsonProperty("versions")
    private List<BucketObjectVersion> versions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketObjectVersionListing() {}

    private BucketObjectVersionListing(Builder builder) {
        this.commonPrefixes = Utils.copyList(builder.commonPrefixes);
        this.isTruncated = builder.isTruncated;
        this.nextKeyMarker = builder.nextKeyMarker;
        this.nextVersionIdMarker = builder.nextVersionIdMarker;
        this.prefix = builder.prefix;
        this.versions = Utils.copyList(builder.versions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketObjectVersionListing}.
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
        builder.commonPrefixes = Utils.mutableList(commonPrefixes);
        builder.isTruncated = isTruncated;
        builder.nextKeyMarker = nextKeyMarker;
        builder.nextVersionIdMarker = nextVersionIdMarker;
        builder.prefix = prefix;
        builder.versions = Utils.mutableList(versions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Folder-like prefixes returned when listing with <code>delimiter=/</code>.
     *
     * @return the value, never null
     */
    public List<String> commonPrefixes() {
        return Utils.required(commonPrefixes, "common_prefixes");
    }

    /**
     * The {@code is_truncated} property.
     *
     * @return the value, never null
     */
    public Boolean isTruncated() {
        return Utils.required(isTruncated, "is_truncated");
    }

    /**
     * Pass both markers back to read the next page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextKeyMarker() {
        return nextKeyMarker.asOptional();
    }

    /**
     * The {@code next_version_id_marker} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextVersionIdMarker() {
        return nextVersionIdMarker.asOptional();
    }

    /**
     * The {@code prefix} property.
     *
     * @return the value, never null
     */
    public String prefix() {
        return Utils.required(prefix, "prefix");
    }

    /**
     * By key, newest first within a key.
     *
     * @return the value, never null
     */
    public List<BucketObjectVersion> versions() {
        return Utils.required(versions, "versions");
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
        BucketObjectVersionListing that = (BucketObjectVersionListing) o;
        return Objects.equals(commonPrefixes, that.commonPrefixes)
                && Objects.equals(isTruncated, that.isTruncated)
                && Objects.equals(nextKeyMarker, that.nextKeyMarker)
                && Objects.equals(nextVersionIdMarker, that.nextVersionIdMarker)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(versions, that.versions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commonPrefixes,
                isTruncated,
                nextKeyMarker,
                nextVersionIdMarker,
                prefix,
                versions,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketObjectVersionListing{"
                + "commonPrefixes="
                + commonPrefixes
                + ", isTruncated="
                + isTruncated
                + ", nextKeyMarker="
                + nextKeyMarker
                + ", nextVersionIdMarker="
                + nextVersionIdMarker
                + ", prefix="
                + prefix
                + ", versions="
                + versions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketObjectVersionListing}. */
    public static final class Builder {
        private List<String> commonPrefixes;
        private Boolean isTruncated;
        private JsonField<String> nextKeyMarker = JsonField.missing();
        private JsonField<String> nextVersionIdMarker = JsonField.missing();
        private String prefix;
        private List<BucketObjectVersion> versions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Folder-like prefixes returned when listing with <code>delimiter=/</code>.
         *
         * @param commonPrefixes the value
         * @return this builder
         */
        public Builder commonPrefixes(List<String> commonPrefixes) {
            this.commonPrefixes = Utils.mutableList(commonPrefixes);
            return this;
        }

        /**
         * Adds an item to {@code common_prefixes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCommonPrefixesItem(String item) {
            if (this.commonPrefixes == null) {
                this.commonPrefixes = new ArrayList<>();
            }
            this.commonPrefixes.add(item);
            return this;
        }

        /**
         * The {@code is_truncated} property.
         *
         * @param isTruncated the value
         * @return this builder
         */
        public Builder isTruncated(Boolean isTruncated) {
            this.isTruncated = isTruncated;
            return this;
        }

        /**
         * Pass both markers back to read the next page.
         *
         * @param nextKeyMarker the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextKeyMarker(String nextKeyMarker) {
            this.nextKeyMarker = JsonField.ofNullable(nextKeyMarker);
            return this;
        }

        /**
         * The {@code next_version_id_marker} property.
         *
         * @param nextVersionIdMarker the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextVersionIdMarker(String nextVersionIdMarker) {
            this.nextVersionIdMarker = JsonField.ofNullable(nextVersionIdMarker);
            return this;
        }

        /**
         * The {@code prefix} property.
         *
         * @param prefix the value
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
            return this;
        }

        /**
         * By key, newest first within a key.
         *
         * @param versions the value
         * @return this builder
         */
        public Builder versions(List<BucketObjectVersion> versions) {
            this.versions = Utils.mutableList(versions);
            return this;
        }

        /**
         * Adds an item to {@code versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVersionsItem(BucketObjectVersion item) {
            if (this.versions == null) {
                this.versions = new ArrayList<>();
            }
            this.versions.add(item);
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
         * The {@code BucketObjectVersionListing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketObjectVersionListing build() {
            Utils.checkRequired(commonPrefixes, "common_prefixes");
            Utils.checkRequired(isTruncated, "is_truncated");
            Utils.checkRequired(prefix, "prefix");
            Utils.checkRequired(versions, "versions");
            return new BucketObjectVersionListing(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketObjectVersionListing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketObjectVersionListing fromJson(String json) {
        return Utils.parse(json, BucketObjectVersionListing.class);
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
