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
 * A single volume-histogram bucket — a line count for one fixed time bucket. Powers the logs
 * explorer's volume-over-time bar chart above the entries (ADR-0020). Unlike the sources facet, the
 * histogram DOES reflect the active search/level/pod/container filters and the query window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HistogramBucketDto {
    @JsonProperty("count")
    private Long count;

    @JsonProperty("ts")
    private Long ts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HistogramBucketDto() {}

    private HistogramBucketDto(Builder builder) {
        this.count = builder.count;
        this.ts = builder.ts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HistogramBucketDto}.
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
        builder.count = count;
        builder.ts = ts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Number of matching log lines in this bucket.
     *
     * @return the value, never null
     */
    public Long count() {
        return Utils.required(count, "count");
    }

    /**
     * Bucket start (unix epoch seconds).
     *
     * @return the value, never null
     */
    public Long ts() {
        return Utils.required(ts, "ts");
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
        HistogramBucketDto that = (HistogramBucketDto) o;
        return Objects.equals(count, that.count)
                && Objects.equals(ts, that.ts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count, ts, additionalProperties);
    }

    @Override
    public String toString() {
        return "HistogramBucketDto{"
                + "count="
                + count
                + ", ts="
                + ts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HistogramBucketDto}. */
    public static final class Builder {
        private Long count;
        private Long ts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Number of matching log lines in this bucket.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * Bucket start (unix epoch seconds).
         *
         * @param ts the value
         * @return this builder
         */
        public Builder ts(Long ts) {
            this.ts = ts;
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
         * The {@code HistogramBucketDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HistogramBucketDto build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(ts, "ts");
            return new HistogramBucketDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code HistogramBucketDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HistogramBucketDto fromJson(String json) {
        return Utils.parse(json, HistogramBucketDto.class);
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
