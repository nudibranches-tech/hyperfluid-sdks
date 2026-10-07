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
 * One series of a custom-metrics query: a panel series (<code>label</code> + <code>points</code>)
 * plus the labels the store returned, for the legend.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomMetricSeriesDto {
    @JsonProperty("label")
    private String label;

    @JsonProperty("labels")
    private Map<String, String> labels;

    @JsonProperty("points")
    private List<MetricPointDto> points;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomMetricSeriesDto() {}

    private CustomMetricSeriesDto(Builder builder) {
        this.label = builder.label;
        this.labels = Utils.copyMap(builder.labels);
        this.points = Utils.copyList(builder.points);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomMetricSeriesDto}.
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
        builder.label = label;
        builder.labels = Utils.mutableMap(labels);
        builder.points = Utils.mutableList(points);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Legend text, without the platform's own scope labels.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * Every label of the series (<code>__name__</code> included when present).
     *
     * @return the value, never null
     */
    public Map<String, String> labels() {
        return Utils.required(labels, "labels");
    }

    /**
     * The {@code points} property.
     *
     * @return the value, never null
     */
    public List<MetricPointDto> points() {
        return Utils.required(points, "points");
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
        CustomMetricSeriesDto that = (CustomMetricSeriesDto) o;
        return Objects.equals(label, that.label)
                && Objects.equals(labels, that.labels)
                && Objects.equals(points, that.points)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, labels, points, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomMetricSeriesDto{"
                + "label="
                + label
                + ", labels="
                + labels
                + ", points="
                + points
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomMetricSeriesDto}. */
    public static final class Builder {
        private String label;
        private Map<String, String> labels;
        private List<MetricPointDto> points;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Legend text, without the platform's own scope labels.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * Every label of the series (<code>__name__</code> included when present).
         *
         * @param labels the value
         * @return this builder
         */
        public Builder labels(Map<String, String> labels) {
            this.labels = Utils.mutableMap(labels);
            return this;
        }

        /**
         * Puts an entry in {@code labels}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putLabelsItem(String key, String item) {
            if (this.labels == null) {
                this.labels = new LinkedHashMap<>();
            }
            this.labels.put(key, item);
            return this;
        }

        /**
         * The {@code points} property.
         *
         * @param points the value
         * @return this builder
         */
        public Builder points(List<MetricPointDto> points) {
            this.points = Utils.mutableList(points);
            return this;
        }

        /**
         * Adds an item to {@code points}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPointsItem(MetricPointDto item) {
            if (this.points == null) {
                this.points = new ArrayList<>();
            }
            this.points.add(item);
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
         * The {@code CustomMetricSeriesDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomMetricSeriesDto build() {
            Utils.checkRequired(label, "label");
            Utils.checkRequired(labels, "labels");
            Utils.checkRequired(points, "points");
            return new CustomMetricSeriesDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomMetricSeriesDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomMetricSeriesDto fromJson(String json) {
        return Utils.parse(json, CustomMetricSeriesDto.class);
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
