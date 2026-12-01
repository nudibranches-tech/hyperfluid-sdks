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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiUsageSeries {
    @JsonProperty("key")
    private String key;

    @JsonProperty("label")
    private String label;

    @JsonProperty("points")
    private List<AiUsagePoint> points;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiUsageSeries() {}

    private AiUsageSeries(Builder builder) {
        this.key = builder.key;
        this.label = builder.label;
        this.points = Utils.copyList(builder.points);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiUsageSeries}.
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
        builder.key = key;
        builder.label = label;
        builder.points = Utils.mutableList(points);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Organization id, model name or <code>{principal_type}:{principal_id}</code>; <code>__other__
     * </code> for the folded remainder.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * One point per step of the window, ascending, zero-filled.
     *
     * @return the value, never null
     */
    public List<AiUsagePoint> points() {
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
        AiUsageSeries that = (AiUsageSeries) o;
        return Objects.equals(key, that.key)
                && Objects.equals(label, that.label)
                && Objects.equals(points, that.points)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, label, points, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiUsageSeries{"
                + "key="
                + key
                + ", label="
                + label
                + ", points="
                + points
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiUsageSeries}. */
    public static final class Builder {
        private String key;
        private String label;
        private List<AiUsagePoint> points;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Organization id, model name or <code>{principal_type}:{principal_id}</code>; <code>
         * __other__</code> for the folded remainder.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * One point per step of the window, ascending, zero-filled.
         *
         * @param points the value
         * @return this builder
         */
        public Builder points(List<AiUsagePoint> points) {
            this.points = Utils.mutableList(points);
            return this;
        }

        /**
         * Adds an item to {@code points}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPointsItem(AiUsagePoint item) {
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
         * The {@code AiUsageSeries}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiUsageSeries build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(points, "points");
            return new AiUsageSeries(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiUsageSeries}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiUsageSeries fromJson(String json) {
        return Utils.parse(json, AiUsageSeries.class);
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
