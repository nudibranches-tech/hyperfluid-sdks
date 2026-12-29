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
 * One page of an operation's results.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkSqlResultsResponse {
    @JsonProperty("columns")
    private List<FlinkSqlColumnDto> columns;

    @JsonProperty("end_of_stream")
    private Boolean endOfStream;

    @JsonProperty("next_token")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextToken = JsonField.missing();

    @JsonProperty("rows")
    private List<List<Map<String, Object>>> rows;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkSqlResultsResponse() {}

    private FlinkSqlResultsResponse(Builder builder) {
        this.columns = Utils.copyList(builder.columns);
        this.endOfStream = builder.endOfStream;
        this.nextToken = builder.nextToken;
        this.rows = Utils.copyList(builder.rows);
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkSqlResultsResponse}.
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
        builder.columns = Utils.mutableList(columns);
        builder.endOfStream = endOfStream;
        builder.nextToken = nextToken;
        builder.rows = Utils.mutableList(rows);
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<FlinkSqlColumnDto> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The {@code end_of_stream} property.
     *
     * @return the value, never null
     */
    public Boolean endOfStream() {
        return Utils.required(endOfStream, "end_of_stream");
    }

    /**
     * Pass it as <code>token</code> to fetch the next page; absent when there is no next page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextToken() {
        return nextToken.asOptional();
    }

    /**
     * One array per row, one JSON value per column. At most 1000 rows per operation.
     *
     * @return the value, never null
     */
    public List<List<Map<String, Object>>> rows() {
        return Utils.required(rows, "rows");
    }

    /**
     * Rows were dropped to stay within the 1000-row cap. No page follows.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        FlinkSqlResultsResponse that = (FlinkSqlResultsResponse) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(endOfStream, that.endOfStream)
                && Objects.equals(nextToken, that.nextToken)
                && Objects.equals(rows, that.rows)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(columns, endOfStream, nextToken, rows, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkSqlResultsResponse{"
                + "columns="
                + columns
                + ", endOfStream="
                + endOfStream
                + ", nextToken="
                + nextToken
                + ", rows="
                + rows
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkSqlResultsResponse}. */
    public static final class Builder {
        private List<FlinkSqlColumnDto> columns;
        private Boolean endOfStream;
        private JsonField<String> nextToken = JsonField.missing();
        private List<List<Map<String, Object>>> rows;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<FlinkSqlColumnDto> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(FlinkSqlColumnDto item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The {@code end_of_stream} property.
         *
         * @param endOfStream the value
         * @return this builder
         */
        public Builder endOfStream(Boolean endOfStream) {
            this.endOfStream = endOfStream;
            return this;
        }

        /**
         * Pass it as <code>token</code> to fetch the next page; absent when there is no next page.
         *
         * @param nextToken the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = JsonField.ofNullable(nextToken);
            return this;
        }

        /**
         * One array per row, one JSON value per column. At most 1000 rows per operation.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<List<Map<String, Object>>> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(List<Map<String, Object>> item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
            return this;
        }

        /**
         * Rows were dropped to stay within the 1000-row cap. No page follows.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code FlinkSqlResultsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkSqlResultsResponse build() {
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(endOfStream, "end_of_stream");
            Utils.checkRequired(rows, "rows");
            Utils.checkRequired(truncated, "truncated");
            return new FlinkSqlResultsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkSqlResultsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkSqlResultsResponse fromJson(String json) {
        return Utils.parse(json, FlinkSqlResultsResponse.class);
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
