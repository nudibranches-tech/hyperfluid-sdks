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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScopedBucketRequest {
    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("prefixes")
    private List<String> prefixes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScopedBucketRequest() {}

    private ScopedBucketRequest(Builder builder) {
        this.bucket = builder.bucket;
        this.prefixes = Utils.copyList(builder.prefixes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScopedBucketRequest}.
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
        builder.bucket = bucket;
        builder.prefixes = Utils.mutableList(prefixes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * Object-key prefixes the key is confined to within <code>bucket</code>. Empty means the whole
     * bucket. One grant set is written per prefix.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> prefixes() {
        return Optional.ofNullable(prefixes);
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
        ScopedBucketRequest that = (ScopedBucketRequest) o;
        return Objects.equals(bucket, that.bucket)
                && Objects.equals(prefixes, that.prefixes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucket, prefixes, additionalProperties);
    }

    @Override
    public String toString() {
        return "ScopedBucketRequest{"
                + "bucket="
                + bucket
                + ", prefixes="
                + prefixes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScopedBucketRequest}. */
    public static final class Builder {
        private String bucket;
        private List<String> prefixes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * Object-key prefixes the key is confined to within <code>bucket</code>. Empty means the
         * whole bucket. One grant set is written per prefix.
         *
         * @param prefixes the value
         * @return this builder
         */
        public Builder prefixes(List<String> prefixes) {
            this.prefixes = Utils.mutableList(prefixes);
            return this;
        }

        /**
         * Adds an item to {@code prefixes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPrefixesItem(String item) {
            if (this.prefixes == null) {
                this.prefixes = new ArrayList<>();
            }
            this.prefixes.add(item);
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
         * The {@code ScopedBucketRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScopedBucketRequest build() {
            Utils.checkRequired(bucket, "bucket");
            return new ScopedBucketRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScopedBucketRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScopedBucketRequest fromJson(String json) {
        return Utils.parse(json, ScopedBucketRequest.class);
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
