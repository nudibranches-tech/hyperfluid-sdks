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

import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class WidgetChart {
    @JsonProperty("chart_type")
    private ChartType chartType;

    @JsonProperty("encodings")
    private ChartEncodings encodings;

    @JsonProperty("options")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChartOptions> options = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WidgetChart() {}

    private WidgetChart(Builder builder) {
        this.chartType = builder.chartType;
        this.encodings = builder.encodings;
        this.options = builder.options;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WidgetChart}.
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
        builder.chartType = chartType;
        builder.encodings = encodings;
        builder.options = options;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code chart_type} property.
     *
     * @return the value, never null
     */
    public ChartType chartType() {
        return Utils.required(chartType, "chart_type");
    }

    /**
     * The {@code encodings} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ChartEncodings> encodings() {
        return Optional.ofNullable(encodings);
    }

    /**
     * The {@code options} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChartOptions> options() {
        return options.asOptional();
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
        WidgetChart that = (WidgetChart) o;
        return Objects.equals(chartType, that.chartType)
                && Objects.equals(encodings, that.encodings)
                && Objects.equals(options, that.options)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chartType, encodings, options, additionalProperties);
    }

    @Override
    public String toString() {
        return "WidgetChart{"
                + "chartType="
                + chartType
                + ", encodings="
                + encodings
                + ", options="
                + options
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WidgetChart}. */
    public static final class Builder {
        private ChartType chartType;
        private ChartEncodings encodings;
        private JsonField<ChartOptions> options = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code chart_type} property.
         *
         * @param chartType the value
         * @return this builder
         */
        public Builder chartType(ChartType chartType) {
            this.chartType = chartType;
            return this;
        }

        /**
         * The {@code encodings} property.
         *
         * @param encodings the value
         * @return this builder
         */
        public Builder encodings(ChartEncodings encodings) {
            this.encodings = encodings;
            return this;
        }

        /**
         * The {@code options} property.
         *
         * @param options the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder options(ChartOptions options) {
            this.options = JsonField.ofNullable(options);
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
         * The {@code WidgetChart}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WidgetChart build() {
            Utils.checkRequired(chartType, "chart_type");
            return new WidgetChart(this);
        }
    }

    /**
     * Parse {@code json} as {@code WidgetChart}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WidgetChart fromJson(String json) {
        return Utils.parse(json, WidgetChart.class);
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
