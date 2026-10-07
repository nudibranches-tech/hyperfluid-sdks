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

/**
 * Maps result-set columns to visual channels. Which fields matter depends on the chart type (<code>
 * stat</code> reads <code>value</code>, <code>pie</code> reads <code>category</code>+<code>value
 * </code>, cartesian charts read <code>x</code>+<code>y</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChartEncodings {
    @JsonProperty("category")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> category = JsonField.missing();

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> value = JsonField.missing();

    @JsonProperty("x")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> x = JsonField.missing();

    @JsonProperty("y")
    private List<String> y;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChartEncodings() {}

    private ChartEncodings(Builder builder) {
        this.category = builder.category;
        this.value = builder.value;
        this.x = builder.x;
        this.y = Utils.copyList(builder.y);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChartEncodings}.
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
        builder.category = category;
        builder.value = value;
        builder.x = x;
        builder.y = Utils.mutableList(y);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Column holding the slice/category label (pie).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> category() {
        return category.asOptional();
    }

    /**
     * Column holding the measure (pie, stat).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> value() {
        return value.asOptional();
    }

    /**
     * Column for the x axis (cartesian charts).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> x() {
        return x.asOptional();
    }

    /**
     * Columns for the y series (cartesian charts, one line/bar per column).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> y() {
        return Optional.ofNullable(y);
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
        ChartEncodings that = (ChartEncodings) o;
        return Objects.equals(category, that.category)
                && Objects.equals(value, that.value)
                && Objects.equals(x, that.x)
                && Objects.equals(y, that.y)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(category, value, x, y, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChartEncodings{"
                + "category="
                + category
                + ", value="
                + value
                + ", x="
                + x
                + ", y="
                + y
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChartEncodings}. */
    public static final class Builder {
        private JsonField<String> category = JsonField.missing();
        private JsonField<String> value = JsonField.missing();
        private JsonField<String> x = JsonField.missing();
        private List<String> y;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Column holding the slice/category label (pie).
         *
         * @param category the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder category(String category) {
            this.category = JsonField.ofNullable(category);
            return this;
        }

        /**
         * Column holding the measure (pie, stat).
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(String value) {
            this.value = JsonField.ofNullable(value);
            return this;
        }

        /**
         * Column for the x axis (cartesian charts).
         *
         * @param x the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder x(String x) {
            this.x = JsonField.ofNullable(x);
            return this;
        }

        /**
         * Columns for the y series (cartesian charts, one line/bar per column).
         *
         * @param y the value
         * @return this builder
         */
        public Builder y(List<String> y) {
            this.y = Utils.mutableList(y);
            return this;
        }

        /**
         * Adds an item to {@code y}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addYItem(String item) {
            if (this.y == null) {
                this.y = new ArrayList<>();
            }
            this.y.add(item);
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
         * The {@code ChartEncodings}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChartEncodings build() {
            return new ChartEncodings(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChartEncodings}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChartEncodings fromJson(String json) {
        return Utils.parse(json, ChartEncodings.class);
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
