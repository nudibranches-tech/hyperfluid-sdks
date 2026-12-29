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
 * Curated request: the Bifrost hybrid-search knobs (fusion strategy, per-leg candidate limits,
 * precomputed vectors, column weights) stay behind server-side defaults; callers say what to
 * search, where, and how much.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockSearchRequest {
    @JsonProperty("catalog")
    private String catalog;

    @JsonProperty("columns")
    private List<String> columns;

    @JsonProperty("filters")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<DataDockSearchFilter>> filters = JsonField.missing();

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> limit = JsonField.missing();

    @JsonProperty("max_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxBytes = JsonField.missing();

    @JsonProperty("query")
    private String query;

    @JsonProperty("return_columns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> returnColumns = JsonField.missing();

    @JsonProperty("schema")
    private String schema;

    @JsonProperty("table")
    private String table;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockSearchRequest() {}

    private DataDockSearchRequest(Builder builder) {
        this.catalog = builder.catalog;
        this.columns = Utils.copyList(builder.columns);
        this.filters = builder.filters.map(Utils::copyList);
        this.limit = builder.limit;
        this.maxBytes = builder.maxBytes;
        this.query = builder.query;
        this.returnColumns = builder.returnColumns.map(Utils::copyList);
        this.schema = builder.schema;
        this.table = builder.table;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockSearchRequest}.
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
        builder.catalog = catalog;
        builder.columns = Utils.mutableList(columns);
        builder.filters = filters.map(Utils::mutableList);
        builder.limit = limit;
        builder.maxBytes = maxBytes;
        builder.query = query;
        builder.returnColumns = returnColumns.map(Utils::mutableList);
        builder.schema = schema;
        builder.table = table;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Catalog containing the table.
     *
     * @return the value, never null
     */
    public String catalog() {
        return Utils.required(catalog, "catalog");
    }

    /**
     * Text columns the index is built over.
     *
     * @return the value, never null
     */
    public List<String> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * Optional conditions on columns of the table, at most 20. A result meets all of them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<DataDockSearchFilter>> filters() {
        return filters.asOptional();
    }

    /**
     * Final number of results (default 20, max 100).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> limit() {
        return limit.asOptional();
    }

    /**
     * Optional byte budget for the returned records. Whole records are dropped from the tail of the
     * ranking until the set fits, while <code>total</code> keeps reporting how many matched — so a
     * caller can tell a bounded set from an exhausted one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxBytes() {
        return maxBytes.asOptional();
    }

    /**
     * Text to search for; used for both keyword (BM25) and semantic legs.
     *
     * @return the value, never null
     */
    public String query() {
        return Utils.required(query, "query");
    }

    /**
     * Columns each returned record carries; defaults to <code>columns</code>. List what a reader
     * needs beside the searched text, such as a document name or an id. A row's <code>rls_labels
     * </code> are never returned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> returnColumns() {
        return returnColumns.asOptional();
    }

    /**
     * Schema containing the table.
     *
     * @return the value, never null
     */
    public String schema() {
        return Utils.required(schema, "schema");
    }

    /**
     * Table to search.
     *
     * @return the value, never null
     */
    public String table() {
        return Utils.required(table, "table");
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
        DataDockSearchRequest that = (DataDockSearchRequest) o;
        return Objects.equals(catalog, that.catalog)
                && Objects.equals(columns, that.columns)
                && Objects.equals(filters, that.filters)
                && Objects.equals(limit, that.limit)
                && Objects.equals(maxBytes, that.maxBytes)
                && Objects.equals(query, that.query)
                && Objects.equals(returnColumns, that.returnColumns)
                && Objects.equals(schema, that.schema)
                && Objects.equals(table, that.table)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalog,
                columns,
                filters,
                limit,
                maxBytes,
                query,
                returnColumns,
                schema,
                table,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockSearchRequest{"
                + "catalog="
                + catalog
                + ", columns="
                + columns
                + ", filters="
                + filters
                + ", limit="
                + limit
                + ", maxBytes="
                + maxBytes
                + ", query="
                + query
                + ", returnColumns="
                + returnColumns
                + ", schema="
                + schema
                + ", table="
                + table
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockSearchRequest}. */
    public static final class Builder {
        private String catalog;
        private List<String> columns;
        private JsonField<List<DataDockSearchFilter>> filters = JsonField.missing();
        private JsonField<Integer> limit = JsonField.missing();
        private JsonField<Long> maxBytes = JsonField.missing();
        private String query;
        private JsonField<List<String>> returnColumns = JsonField.missing();
        private String schema;
        private String table;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Catalog containing the table.
         *
         * @param catalog the value
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = catalog;
            return this;
        }

        /**
         * Text columns the index is built over.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<String> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(String item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * Optional conditions on columns of the table, at most 20. A result meets all of them.
         *
         * @param filters the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filters(List<DataDockSearchFilter> filters) {
            this.filters = JsonField.ofNullable(Utils.mutableList(filters));
            return this;
        }

        /**
         * Adds an item to {@code filters}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFiltersItem(DataDockSearchFilter item) {
            List<DataDockSearchFilter> items = this.filters.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.filters = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Final number of results (default 20, max 100).
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = JsonField.ofNullable(limit);
            return this;
        }

        /**
         * Optional byte budget for the returned records. Whole records are dropped from the tail of
         * the ranking until the set fits, while <code>total</code> keeps reporting how many matched
         * — so a caller can tell a bounded set from an exhausted one.
         *
         * @param maxBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxBytes(Long maxBytes) {
            this.maxBytes = JsonField.ofNullable(maxBytes);
            return this;
        }

        /**
         * Text to search for; used for both keyword (BM25) and semantic legs.
         *
         * @param query the value
         * @return this builder
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * Columns each returned record carries; defaults to <code>columns</code>. List what a
         * reader needs beside the searched text, such as a document name or an id. A row's <code>
         * rls_labels</code> are never returned.
         *
         * @param returnColumns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder returnColumns(List<String> returnColumns) {
            this.returnColumns = JsonField.ofNullable(Utils.mutableList(returnColumns));
            return this;
        }

        /**
         * Adds an item to {@code return_columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReturnColumnsItem(String item) {
            List<String> items = this.returnColumns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.returnColumns = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Schema containing the table.
         *
         * @param schema the value
         * @return this builder
         */
        public Builder schema(String schema) {
            this.schema = schema;
            return this;
        }

        /**
         * Table to search.
         *
         * @param table the value
         * @return this builder
         */
        public Builder table(String table) {
            this.table = table;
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
         * The {@code DataDockSearchRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockSearchRequest build() {
            Utils.checkRequired(catalog, "catalog");
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(query, "query");
            Utils.checkRequired(schema, "schema");
            Utils.checkRequired(table, "table");
            return new DataDockSearchRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockSearchRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockSearchRequest fromJson(String json) {
        return Utils.parse(json, DataDockSearchRequest.class);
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
