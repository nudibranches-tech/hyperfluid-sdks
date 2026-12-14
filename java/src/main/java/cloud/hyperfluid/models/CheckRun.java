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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * The results of one run on Preview, bound to the release it ran against.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckRun {
    @JsonProperty("content_hash")
    private String contentHash;

    @JsonProperty("ran_at")
    private OffsetDateTime ranAt;

    @JsonProperty("ran_by")
    private UUID ranBy;

    @JsonProperty("release_id")
    private UUID releaseId;

    @JsonProperty("results")
    private List<CheckResult> results;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckRun() {}

    private CheckRun(Builder builder) {
        this.contentHash = builder.contentHash;
        this.ranAt = builder.ranAt;
        this.ranBy = builder.ranBy;
        this.releaseId = builder.releaseId;
        this.results = Utils.copyList(builder.results);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckRun}.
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
        builder.contentHash = contentHash;
        builder.ranAt = ranAt;
        builder.ranBy = ranBy;
        builder.releaseId = releaseId;
        builder.results = Utils.mutableList(results);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code content_hash} property.
     *
     * @return the value, never null
     */
    public String contentHash() {
        return Utils.required(contentHash, "content_hash");
    }

    /**
     * The {@code ran_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime ranAt() {
        return Utils.required(ranAt, "ran_at");
    }

    /**
     * The {@code ran_by} property.
     *
     * @return the value, never null
     */
    public UUID ranBy() {
        return Utils.required(ranBy, "ran_by");
    }

    /**
     * The {@code release_id} property.
     *
     * @return the value, never null
     */
    public UUID releaseId() {
        return Utils.required(releaseId, "release_id");
    }

    /**
     * The {@code results} property.
     *
     * @return the value, never null
     */
    public List<CheckResult> results() {
        return Utils.required(results, "results");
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
        CheckRun that = (CheckRun) o;
        return Objects.equals(contentHash, that.contentHash)
                && Objects.equals(ranAt, that.ranAt)
                && Objects.equals(ranBy, that.ranBy)
                && Objects.equals(releaseId, that.releaseId)
                && Objects.equals(results, that.results)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contentHash, ranAt, ranBy, releaseId, results, additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckRun{"
                + "contentHash="
                + contentHash
                + ", ranAt="
                + ranAt
                + ", ranBy="
                + ranBy
                + ", releaseId="
                + releaseId
                + ", results="
                + results
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckRun}. */
    public static final class Builder {
        private String contentHash;
        private OffsetDateTime ranAt;
        private UUID ranBy;
        private UUID releaseId;
        private List<CheckResult> results;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code content_hash} property.
         *
         * @param contentHash the value
         * @return this builder
         */
        public Builder contentHash(String contentHash) {
            this.contentHash = contentHash;
            return this;
        }

        /**
         * The {@code ran_at} property.
         *
         * @param ranAt the value
         * @return this builder
         */
        public Builder ranAt(OffsetDateTime ranAt) {
            this.ranAt = ranAt;
            return this;
        }

        /**
         * The {@code ran_by} property.
         *
         * @param ranBy the value
         * @return this builder
         */
        public Builder ranBy(UUID ranBy) {
            this.ranBy = ranBy;
            return this;
        }

        /**
         * The {@code release_id} property.
         *
         * @param releaseId the value
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = releaseId;
            return this;
        }

        /**
         * The {@code results} property.
         *
         * @param results the value
         * @return this builder
         */
        public Builder results(List<CheckResult> results) {
            this.results = Utils.mutableList(results);
            return this;
        }

        /**
         * Adds an item to {@code results}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResultsItem(CheckResult item) {
            if (this.results == null) {
                this.results = new ArrayList<>();
            }
            this.results.add(item);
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
         * The {@code CheckRun}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckRun build() {
            Utils.checkRequired(contentHash, "content_hash");
            Utils.checkRequired(ranAt, "ran_at");
            Utils.checkRequired(ranBy, "ran_by");
            Utils.checkRequired(releaseId, "release_id");
            Utils.checkRequired(results, "results");
            return new CheckRun(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckRun}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CheckRun fromJson(String json) {
        return Utils.parse(json, CheckRun.class);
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
