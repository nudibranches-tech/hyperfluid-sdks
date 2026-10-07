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

/**
 * Response for AI classification operation.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiClassifyResponseBody {
    @JsonProperty("classified_count")
    private Long classifiedCount;

    @JsonProperty("failed_count")
    private Long failedCount;

    @JsonProperty("results")
    private List<AiClassificationResultResponse> results;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiClassifyResponseBody() {}

    private AiClassifyResponseBody(Builder builder) {
        this.classifiedCount = builder.classifiedCount;
        this.failedCount = builder.failedCount;
        this.results = Utils.copyList(builder.results);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiClassifyResponseBody}.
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
        builder.classifiedCount = classifiedCount;
        builder.failedCount = failedCount;
        builder.results = Utils.mutableList(results);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code classified_count} property.
     *
     * @return the value, never null
     */
    public Long classifiedCount() {
        return Utils.required(classifiedCount, "classified_count");
    }

    /**
     * The {@code failed_count} property.
     *
     * @return the value, never null
     */
    public Long failedCount() {
        return Utils.required(failedCount, "failed_count");
    }

    /**
     * The {@code results} property.
     *
     * @return the value, never null
     */
    public List<AiClassificationResultResponse> results() {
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
        AiClassifyResponseBody that = (AiClassifyResponseBody) o;
        return Objects.equals(classifiedCount, that.classifiedCount)
                && Objects.equals(failedCount, that.failedCount)
                && Objects.equals(results, that.results)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(classifiedCount, failedCount, results, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiClassifyResponseBody{"
                + "classifiedCount="
                + classifiedCount
                + ", failedCount="
                + failedCount
                + ", results="
                + results
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiClassifyResponseBody}. */
    public static final class Builder {
        private Long classifiedCount;
        private Long failedCount;
        private List<AiClassificationResultResponse> results;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code classified_count} property.
         *
         * @param classifiedCount the value
         * @return this builder
         */
        public Builder classifiedCount(Long classifiedCount) {
            this.classifiedCount = classifiedCount;
            return this;
        }

        /**
         * The {@code failed_count} property.
         *
         * @param failedCount the value
         * @return this builder
         */
        public Builder failedCount(Long failedCount) {
            this.failedCount = failedCount;
            return this;
        }

        /**
         * The {@code results} property.
         *
         * @param results the value
         * @return this builder
         */
        public Builder results(List<AiClassificationResultResponse> results) {
            this.results = Utils.mutableList(results);
            return this;
        }

        /**
         * Adds an item to {@code results}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResultsItem(AiClassificationResultResponse item) {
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
         * The {@code AiClassifyResponseBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiClassifyResponseBody build() {
            Utils.checkRequired(classifiedCount, "classified_count");
            Utils.checkRequired(failedCount, "failed_count");
            Utils.checkRequired(results, "results");
            return new AiClassifyResponseBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiClassifyResponseBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiClassifyResponseBody fromJson(String json) {
        return Utils.parse(json, AiClassifyResponseBody.class);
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
