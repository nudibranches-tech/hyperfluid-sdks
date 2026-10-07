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
public final class MetricPanelDto {
    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private PanelKind kind;

    @JsonProperty("series")
    private List<MetricSeriesDto> series;

    @JsonProperty("title")
    private String title;

    @JsonProperty("unit")
    private Unit unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MetricPanelDto() {}

    private MetricPanelDto(Builder builder) {
        this.id = builder.id;
        this.kind = builder.kind;
        this.series = Utils.copyList(builder.series);
        this.title = builder.title;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MetricPanelDto}.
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
        builder.id = id;
        builder.kind = kind;
        builder.series = Utils.mutableList(series);
        builder.title = title;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public PanelKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code series} property.
     *
     * @return the value, never null
     */
    public List<MetricSeriesDto> series() {
        return Utils.required(series, "series");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code unit} property.
     *
     * @return the value, never null
     */
    public Unit unit() {
        return Utils.required(unit, "unit");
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
        MetricPanelDto that = (MetricPanelDto) o;
        return Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(series, that.series)
                && Objects.equals(title, that.title)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, kind, series, title, unit, additionalProperties);
    }

    @Override
    public String toString() {
        return "MetricPanelDto{"
                + "id="
                + id
                + ", kind="
                + kind
                + ", series="
                + series
                + ", title="
                + title
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MetricPanelDto}. */
    public static final class Builder {
        private String id;
        private PanelKind kind;
        private List<MetricSeriesDto> series;
        private String title;
        private Unit unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(PanelKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code series} property.
         *
         * @param series the value
         * @return this builder
         */
        public Builder series(List<MetricSeriesDto> series) {
            this.series = Utils.mutableList(series);
            return this;
        }

        /**
         * Adds an item to {@code series}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSeriesItem(MetricSeriesDto item) {
            if (this.series == null) {
                this.series = new ArrayList<>();
            }
            this.series.add(item);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code unit} property.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(Unit unit) {
            this.unit = unit;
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
         * The {@code MetricPanelDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MetricPanelDto build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(series, "series");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(unit, "unit");
            return new MetricPanelDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code MetricPanelDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MetricPanelDto fromJson(String json) {
        return Utils.parse(json, MetricPanelDto.class);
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
