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
public final class BucketObjectListing {
    @JsonProperty("common_prefixes")
    private List<String> commonPrefixes;

    @JsonProperty("continuation_token")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> continuationToken = JsonField.missing();

    @JsonProperty("is_truncated")
    private Boolean isTruncated;

    @JsonProperty("objects")
    private List<BucketObject> objects;

    @JsonProperty("prefix")
    private String prefix;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketObjectListing() {}

    private BucketObjectListing(Builder builder) {
        this.commonPrefixes = Utils.copyList(builder.commonPrefixes);
        this.continuationToken = builder.continuationToken;
        this.isTruncated = builder.isTruncated;
        this.objects = Utils.copyList(builder.objects);
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketObjectListing}.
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
        builder.continuationToken = continuationToken;
        builder.isTruncated = isTruncated;
        builder.objects = Utils.mutableList(objects);
        builder.prefix = prefix;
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
     * The {@code continuation_token} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> continuationToken() {
        return continuationToken.asOptional();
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
     * The {@code objects} property.
     *
     * @return the value, never null
     */
    public List<BucketObject> objects() {
        return Utils.required(objects, "objects");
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
        BucketObjectListing that = (BucketObjectListing) o;
        return Objects.equals(commonPrefixes, that.commonPrefixes)
                && Objects.equals(continuationToken, that.continuationToken)
                && Objects.equals(isTruncated, that.isTruncated)
                && Objects.equals(objects, that.objects)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commonPrefixes,
                continuationToken,
                isTruncated,
                objects,
                prefix,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketObjectListing{"
                + "commonPrefixes="
                + commonPrefixes
                + ", continuationToken="
                + continuationToken
                + ", isTruncated="
                + isTruncated
                + ", objects="
                + objects
                + ", prefix="
                + prefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketObjectListing}. */
    public static final class Builder {
        private List<String> commonPrefixes;
        private JsonField<String> continuationToken = JsonField.missing();
        private Boolean isTruncated;
        private List<BucketObject> objects;
        private String prefix;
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
         * The {@code continuation_token} property.
         *
         * @param continuationToken the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder continuationToken(String continuationToken) {
            this.continuationToken = JsonField.ofNullable(continuationToken);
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
         * The {@code objects} property.
         *
         * @param objects the value
         * @return this builder
         */
        public Builder objects(List<BucketObject> objects) {
            this.objects = Utils.mutableList(objects);
            return this;
        }

        /**
         * Adds an item to {@code objects}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addObjectsItem(BucketObject item) {
            if (this.objects == null) {
                this.objects = new ArrayList<>();
            }
            this.objects.add(item);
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
         * The {@code BucketObjectListing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketObjectListing build() {
            Utils.checkRequired(commonPrefixes, "common_prefixes");
            Utils.checkRequired(isTruncated, "is_truncated");
            Utils.checkRequired(objects, "objects");
            Utils.checkRequired(prefix, "prefix");
            return new BucketObjectListing(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketObjectListing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketObjectListing fromJson(String json) {
        return Utils.parse(json, BucketObjectListing.class);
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
