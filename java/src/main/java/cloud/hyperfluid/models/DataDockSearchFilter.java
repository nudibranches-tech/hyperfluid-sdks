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
 * A condition on one column that a result must meet, besides matching the query. The column does
 * not have to be one of <code>columns</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockSearchFilter {
    @JsonProperty("column")
    private String column;

    @JsonProperty("operator")
    private DataDockSearchFilterOperator operator;

    @JsonProperty("value")
    private String value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockSearchFilter() {}

    private DataDockSearchFilter(Builder builder) {
        this.column = builder.column;
        this.operator = builder.operator;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockSearchFilter}.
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
        builder.column = column;
        builder.operator = operator;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of a column of the searched table.
     *
     * @return the value, never null
     */
    public String column() {
        return Utils.required(column, "column");
    }

    /**
     * The {@code operator} property.
     *
     * @return the value, never null
     */
    public DataDockSearchFilterOperator operator() {
        return Utils.required(operator, "operator");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public String value() {
        return Utils.required(value, "value");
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
        DataDockSearchFilter that = (DataDockSearchFilter) o;
        return Objects.equals(column, that.column)
                && Objects.equals(operator, that.operator)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(column, operator, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockSearchFilter{"
                + "column="
                + column
                + ", operator="
                + operator
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockSearchFilter}. */
    public static final class Builder {
        private String column;
        private DataDockSearchFilterOperator operator;
        private String value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of a column of the searched table.
         *
         * @param column the value
         * @return this builder
         */
        public Builder column(String column) {
            this.column = column;
            return this;
        }

        /**
         * The {@code operator} property.
         *
         * @param operator the value
         * @return this builder
         */
        public Builder operator(DataDockSearchFilterOperator operator) {
            this.operator = operator;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(String value) {
            this.value = value;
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
         * The {@code DataDockSearchFilter}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockSearchFilter build() {
            Utils.checkRequired(column, "column");
            Utils.checkRequired(operator, "operator");
            Utils.checkRequired(value, "value");
            return new DataDockSearchFilter(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockSearchFilter}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockSearchFilter fromJson(String json) {
        return Utils.parse(json, DataDockSearchFilter.class);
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
