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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * How many batches, async requests and files an organization has: the totals of the three lists of
 * the Deferred page, which show every row still stored (a row whose content is deleted stays as
 * metadata until the metadata retention ends, and still counts).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmAsyncCounts {
    @JsonProperty("batches")
    private Long batches;

    @JsonProperty("files")
    private Long files;

    @JsonProperty("requests")
    private Long requests;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmAsyncCounts() {}

    private LlmAsyncCounts(Builder builder) {
        this.batches = builder.batches;
        this.files = builder.files;
        this.requests = builder.requests;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmAsyncCounts}.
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
        builder.batches = batches;
        builder.files = files;
        builder.requests = requests;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code batches} property.
     *
     * @return the value, never null
     */
    public Long batches() {
        return Utils.required(batches, "batches");
    }

    /**
     * The {@code files} property.
     *
     * @return the value, never null
     */
    public Long files() {
        return Utils.required(files, "files");
    }

    /**
     * The {@code requests} property.
     *
     * @return the value, never null
     */
    public Long requests() {
        return Utils.required(requests, "requests");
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
        LlmAsyncCounts that = (LlmAsyncCounts) o;
        return Objects.equals(batches, that.batches)
                && Objects.equals(files, that.files)
                && Objects.equals(requests, that.requests)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(batches, files, requests, additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmAsyncCounts{"
                + "batches="
                + batches
                + ", files="
                + files
                + ", requests="
                + requests
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmAsyncCounts}. */
    public static final class Builder {
        private Long batches;
        private Long files;
        private Long requests;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code batches} property.
         *
         * @param batches the value
         * @return this builder
         */
        public Builder batches(Long batches) {
            this.batches = batches;
            return this;
        }

        /**
         * The {@code files} property.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(Long files) {
            this.files = files;
            return this;
        }

        /**
         * The {@code requests} property.
         *
         * @param requests the value
         * @return this builder
         */
        public Builder requests(Long requests) {
            this.requests = requests;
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
         * The {@code LlmAsyncCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmAsyncCounts build() {
            Utils.checkRequired(batches, "batches");
            Utils.checkRequired(files, "files");
            Utils.checkRequired(requests, "requests");
            return new LlmAsyncCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmAsyncCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmAsyncCounts fromJson(String json) {
        return Utils.parse(json, LlmAsyncCounts.class);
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
