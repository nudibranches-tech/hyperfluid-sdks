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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QueryResult {
    @JsonProperty("columns")
    private List<QueryResultColumn> columns;

    @JsonProperty("execution_time_ms")
    private Long executionTimeMs;

    @JsonProperty("has_more")
    private Boolean hasMore;

    @JsonProperty("query_id")
    private UUID queryId;

    @JsonProperty("rows")
    private List<List<Object>> rows;

    @JsonProperty("total_rows")
    private Long totalRows;

    @JsonProperty("trino_query_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trinoQueryId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QueryResult() {}

    private QueryResult(Builder builder) {
        this.columns = Utils.copyList(builder.columns);
        this.executionTimeMs = builder.executionTimeMs;
        this.hasMore = builder.hasMore;
        this.queryId = builder.queryId;
        this.rows = Utils.copyList(builder.rows);
        this.totalRows = builder.totalRows;
        this.trinoQueryId = builder.trinoQueryId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QueryResult}.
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
        builder.executionTimeMs = executionTimeMs;
        builder.hasMore = hasMore;
        builder.queryId = queryId;
        builder.rows = Utils.mutableList(rows);
        builder.totalRows = totalRows;
        builder.trinoQueryId = trinoQueryId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<QueryResultColumn> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The {@code execution_time_ms} property.
     *
     * @return the value, never null
     */
    public Long executionTimeMs() {
        return Utils.required(executionTimeMs, "execution_time_ms");
    }

    /**
     * Whether the result holds more rows than <code>rows</code> does.
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return Utils.required(hasMore, "has_more");
    }

    /**
     * The {@code query_id} property.
     *
     * @return the value, never null
     */
    public UUID queryId() {
        return Utils.required(queryId, "query_id");
    }

    /**
     * The {@code rows} property.
     *
     * @return the value, never null
     */
    public List<List<Object>> rows() {
        return Utils.required(rows, "rows");
    }

    /**
     * Rows read from the statement. It is stopped at 10,000 rows, so 10,000 here means that it may
     * have had more.
     *
     * @return the value, never null
     */
    public Long totalRows() {
        return Utils.required(totalRows, "total_rows");
    }

    /**
     * The {@code trino_query_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trinoQueryId() {
        return trinoQueryId.asOptional();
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
        QueryResult that = (QueryResult) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(executionTimeMs, that.executionTimeMs)
                && Objects.equals(hasMore, that.hasMore)
                && Objects.equals(queryId, that.queryId)
                && Objects.equals(rows, that.rows)
                && Objects.equals(totalRows, that.totalRows)
                && Objects.equals(trinoQueryId, that.trinoQueryId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columns,
                executionTimeMs,
                hasMore,
                queryId,
                rows,
                totalRows,
                trinoQueryId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QueryResult{"
                + "columns="
                + columns
                + ", executionTimeMs="
                + executionTimeMs
                + ", hasMore="
                + hasMore
                + ", queryId="
                + queryId
                + ", rows="
                + rows
                + ", totalRows="
                + totalRows
                + ", trinoQueryId="
                + trinoQueryId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QueryResult}. */
    public static final class Builder {
        private List<QueryResultColumn> columns;
        private Long executionTimeMs;
        private Boolean hasMore;
        private UUID queryId;
        private List<List<Object>> rows;
        private Long totalRows;
        private JsonField<String> trinoQueryId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<QueryResultColumn> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(QueryResultColumn item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The {@code execution_time_ms} property.
         *
         * @param executionTimeMs the value
         * @return this builder
         */
        public Builder executionTimeMs(Long executionTimeMs) {
            this.executionTimeMs = executionTimeMs;
            return this;
        }

        /**
         * Whether the result holds more rows than <code>rows</code> does.
         *
         * @param hasMore the value
         * @return this builder
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * The {@code query_id} property.
         *
         * @param queryId the value
         * @return this builder
         */
        public Builder queryId(UUID queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * The {@code rows} property.
         *
         * @param rows the value
         * @return this builder
         */
        public Builder rows(List<List<Object>> rows) {
            this.rows = Utils.mutableList(rows);
            return this;
        }

        /**
         * Adds an item to {@code rows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRowsItem(List<Object> item) {
            if (this.rows == null) {
                this.rows = new ArrayList<>();
            }
            this.rows.add(item);
            return this;
        }

        /**
         * Rows read from the statement. It is stopped at 10,000 rows, so 10,000 here means that it
         * may have had more.
         *
         * @param totalRows the value
         * @return this builder
         */
        public Builder totalRows(Long totalRows) {
            this.totalRows = totalRows;
            return this;
        }

        /**
         * The {@code trino_query_id} property.
         *
         * @param trinoQueryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trinoQueryId(String trinoQueryId) {
            this.trinoQueryId = JsonField.ofNullable(trinoQueryId);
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
         * The {@code QueryResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QueryResult build() {
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(executionTimeMs, "execution_time_ms");
            Utils.checkRequired(hasMore, "has_more");
            Utils.checkRequired(queryId, "query_id");
            Utils.checkRequired(rows, "rows");
            Utils.checkRequired(totalRows, "total_rows");
            return new QueryResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code QueryResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QueryResult fromJson(String json) {
        return Utils.parse(json, QueryResult.class);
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
