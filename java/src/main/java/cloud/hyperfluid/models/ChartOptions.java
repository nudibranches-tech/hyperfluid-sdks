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
public final class ChartOptions {
    @JsonProperty("format")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ValueFormat> format = JsonField.missing();

    @JsonProperty("legend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> legend = JsonField.missing();

    @JsonProperty("stacked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> stacked = JsonField.missing();

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> target = JsonField.missing();

    @JsonProperty("text")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> text = JsonField.missing();

    @JsonProperty("thresholds")
    private List<KpiThreshold> thresholds;

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    @JsonProperty("x_is_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> xIsTime = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChartOptions() {}

    private ChartOptions(Builder builder) {
        this.format = builder.format;
        this.legend = builder.legend;
        this.stacked = builder.stacked;
        this.target = builder.target;
        this.text = builder.text;
        this.thresholds = Utils.copyList(builder.thresholds);
        this.unit = builder.unit;
        this.xIsTime = builder.xIsTime;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChartOptions}.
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
        builder.format = format;
        builder.legend = legend;
        builder.stacked = stacked;
        builder.target = target;
        builder.text = text;
        builder.thresholds = Utils.mutableList(thresholds);
        builder.unit = unit;
        builder.xIsTime = xIsTime;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code format} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ValueFormat> format() {
        return format.asOptional();
    }

    /**
     * Show the legend (default true when there is more than one series).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> legend() {
        return legend.asOptional();
    }

    /**
     * Stack the y series instead of grouping them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> stacked() {
        return stacked.asOptional();
    }

    /**
     * Target line drawn on cartesian charts (issue #2959).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> target() {
        return target.asOptional();
    }

    /**
     * Markdown body for a <code>text</code> widget (issue #2959).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> text() {
        return text.asOptional();
    }

    /**
     * KPI thresholds for a <code>stat</code> widget, ascending by <code>at</code> (issue #2959).
     *
     * @return the value, empty when unset
     */
    public Optional<List<KpiThreshold>> thresholds() {
        return Optional.ofNullable(thresholds);
    }

    /**
     * Unit suffix rendered next to values (e.g. "€", "ms", "%").
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unit() {
        return unit.asOptional();
    }

    /**
     * Treat the x column as time (temporal axis formatting).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> xIsTime() {
        return xIsTime.asOptional();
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
        ChartOptions that = (ChartOptions) o;
        return Objects.equals(format, that.format)
                && Objects.equals(legend, that.legend)
                && Objects.equals(stacked, that.stacked)
                && Objects.equals(target, that.target)
                && Objects.equals(text, that.text)
                && Objects.equals(thresholds, that.thresholds)
                && Objects.equals(unit, that.unit)
                && Objects.equals(xIsTime, that.xIsTime)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                format,
                legend,
                stacked,
                target,
                text,
                thresholds,
                unit,
                xIsTime,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ChartOptions{"
                + "format="
                + format
                + ", legend="
                + legend
                + ", stacked="
                + stacked
                + ", target="
                + target
                + ", text="
                + text
                + ", thresholds="
                + thresholds
                + ", unit="
                + unit
                + ", xIsTime="
                + xIsTime
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChartOptions}. */
    public static final class Builder {
        private JsonField<ValueFormat> format = JsonField.missing();
        private JsonField<Boolean> legend = JsonField.missing();
        private JsonField<Boolean> stacked = JsonField.missing();
        private JsonField<Double> target = JsonField.missing();
        private JsonField<String> text = JsonField.missing();
        private List<KpiThreshold> thresholds;
        private JsonField<String> unit = JsonField.missing();
        private JsonField<Boolean> xIsTime = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code format} property.
         *
         * @param format the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder format(ValueFormat format) {
            this.format = JsonField.ofNullable(format);
            return this;
        }

        /**
         * Show the legend (default true when there is more than one series).
         *
         * @param legend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder legend(Boolean legend) {
            this.legend = JsonField.ofNullable(legend);
            return this;
        }

        /**
         * Stack the y series instead of grouping them.
         *
         * @param stacked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stacked(Boolean stacked) {
            this.stacked = JsonField.ofNullable(stacked);
            return this;
        }

        /**
         * Target line drawn on cartesian charts (issue #2959).
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(Double target) {
            this.target = JsonField.ofNullable(target);
            return this;
        }

        /**
         * Markdown body for a <code>text</code> widget (issue #2959).
         *
         * @param text the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder text(String text) {
            this.text = JsonField.ofNullable(text);
            return this;
        }

        /**
         * KPI thresholds for a <code>stat</code> widget, ascending by <code>at</code> (issue
         * #2959).
         *
         * @param thresholds the value
         * @return this builder
         */
        public Builder thresholds(List<KpiThreshold> thresholds) {
            this.thresholds = Utils.mutableList(thresholds);
            return this;
        }

        /**
         * Adds an item to {@code thresholds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addThresholdsItem(KpiThreshold item) {
            if (this.thresholds == null) {
                this.thresholds = new ArrayList<>();
            }
            this.thresholds.add(item);
            return this;
        }

        /**
         * Unit suffix rendered next to values (e.g. "€", "ms", "%").
         *
         * @param unit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = JsonField.ofNullable(unit);
            return this;
        }

        /**
         * Treat the x column as time (temporal axis formatting).
         *
         * @param xIsTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder xIsTime(Boolean xIsTime) {
            this.xIsTime = JsonField.ofNullable(xIsTime);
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
         * The {@code ChartOptions}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChartOptions build() {
            return new ChartOptions(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChartOptions}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChartOptions fromJson(String json) {
        return Utils.parse(json, ChartOptions.class);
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
