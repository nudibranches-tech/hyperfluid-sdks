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
 * Body of a custom-metrics query.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomMetricsQueryRequest {
    @JsonProperty("query")
    private String query;

    @JsonProperty("range")
    private MetricsRange range;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomMetricsQueryRequest() {}

    private CustomMetricsQueryRequest(Builder builder) {
        this.query = builder.query;
        this.range = builder.range;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomMetricsQueryRequest}.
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
        builder.query = query;
        builder.range = range;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A PromQL expression, at most 2000 characters. Every series selector in it is confined,
     * server-side, to this app's own series.
     *
     * @return the value, never null
     */
    public String query() {
        return Utils.required(query, "query");
    }

    /**
     * The {@code range} property.
     *
     * @return the value, never null
     */
    public MetricsRange range() {
        return Utils.required(range, "range");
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
        CustomMetricsQueryRequest that = (CustomMetricsQueryRequest) o;
        return Objects.equals(query, that.query)
                && Objects.equals(range, that.range)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(query, range, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomMetricsQueryRequest{"
                + "query="
                + query
                + ", range="
                + range
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomMetricsQueryRequest}. */
    public static final class Builder {
        private String query;
        private MetricsRange range;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A PromQL expression, at most 2000 characters. Every series selector in it is confined,
         * server-side, to this app's own series.
         *
         * @param query the value
         * @return this builder
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * The {@code range} property.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(MetricsRange range) {
            this.range = range;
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
         * The {@code CustomMetricsQueryRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomMetricsQueryRequest build() {
            Utils.checkRequired(query, "query");
            Utils.checkRequired(range, "range");
            return new CustomMetricsQueryRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomMetricsQueryRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomMetricsQueryRequest fromJson(String json) {
        return Utils.parse(json, CustomMetricsQueryRequest.class);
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
