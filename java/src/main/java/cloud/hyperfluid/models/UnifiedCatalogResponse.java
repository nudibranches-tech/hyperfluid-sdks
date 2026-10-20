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

import java.time.OffsetDateTime;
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
public final class UnifiedCatalogResponse {
    @JsonProperty("by_catalog")
    private Map<String, List<String>> byCatalog;

    @JsonProperty("by_data_dock")
    private Map<String, List<String>> byDataDock;

    @JsonProperty("by_schema")
    private Map<String, List<String>> bySchema;

    @JsonProperty("data_dock_counts")
    private Map<String, Integer> dataDockCounts;

    @JsonProperty("last_updated")
    private OffsetDateTime lastUpdated;

    @JsonProperty("search_index")
    private Map<String, List<String>> searchIndex;

    @JsonProperty("tables")
    private Map<String, TableDataProductResponse> tables;

    @JsonProperty("total_count")
    private Integer totalCount;

    @JsonProperty("unavailable_data_docks")
    private List<String> unavailableDataDocks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UnifiedCatalogResponse() {}

    private UnifiedCatalogResponse(Builder builder) {
        this.byCatalog = Utils.copyMap(builder.byCatalog);
        this.byDataDock = Utils.copyMap(builder.byDataDock);
        this.bySchema = Utils.copyMap(builder.bySchema);
        this.dataDockCounts = Utils.copyMap(builder.dataDockCounts);
        this.lastUpdated = builder.lastUpdated;
        this.searchIndex = Utils.copyMap(builder.searchIndex);
        this.tables = Utils.copyMap(builder.tables);
        this.totalCount = builder.totalCount;
        this.unavailableDataDocks = Utils.copyList(builder.unavailableDataDocks);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UnifiedCatalogResponse}.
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
        builder.byCatalog = Utils.mutableMap(byCatalog);
        builder.byDataDock = Utils.mutableMap(byDataDock);
        builder.bySchema = Utils.mutableMap(bySchema);
        builder.dataDockCounts = Utils.mutableMap(dataDockCounts);
        builder.lastUpdated = lastUpdated;
        builder.searchIndex = Utils.mutableMap(searchIndex);
        builder.tables = Utils.mutableMap(tables);
        builder.totalCount = totalCount;
        builder.unavailableDataDocks = Utils.mutableList(unavailableDataDocks);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code by_catalog} property.
     *
     * @return the value, never null
     */
    public Map<String, List<String>> byCatalog() {
        return Utils.required(byCatalog, "by_catalog");
    }

    /**
     * The {@code by_data_dock} property.
     *
     * @return the value, never null
     */
    public Map<String, List<String>> byDataDock() {
        return Utils.required(byDataDock, "by_data_dock");
    }

    /**
     * The {@code by_schema} property.
     *
     * @return the value, never null
     */
    public Map<String, List<String>> bySchema() {
        return Utils.required(bySchema, "by_schema");
    }

    /**
     * The {@code data_dock_counts} property.
     *
     * @return the value, never null
     */
    public Map<String, Integer> dataDockCounts() {
        return Utils.required(dataDockCounts, "data_dock_counts");
    }

    /**
     * The {@code last_updated} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastUpdated() {
        return Utils.required(lastUpdated, "last_updated");
    }

    /**
     * The {@code search_index} property.
     *
     * @return the value, never null
     */
    public Map<String, List<String>> searchIndex() {
        return Utils.required(searchIndex, "search_index");
    }

    /**
     * The {@code tables} property.
     *
     * @return the value, never null
     */
    public Map<String, TableDataProductResponse> tables() {
        return Utils.required(tables, "tables");
    }

    /**
     * The {@code total_count} property.
     *
     * @return the value, never null
     */
    public Integer totalCount() {
        return Utils.required(totalCount, "total_count");
    }

    /**
     * Docks left out because their policy engine could not say what the caller may see.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> unavailableDataDocks() {
        return Optional.ofNullable(unavailableDataDocks);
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
        UnifiedCatalogResponse that = (UnifiedCatalogResponse) o;
        return Objects.equals(byCatalog, that.byCatalog)
                && Objects.equals(byDataDock, that.byDataDock)
                && Objects.equals(bySchema, that.bySchema)
                && Objects.equals(dataDockCounts, that.dataDockCounts)
                && Objects.equals(lastUpdated, that.lastUpdated)
                && Objects.equals(searchIndex, that.searchIndex)
                && Objects.equals(tables, that.tables)
                && Objects.equals(totalCount, that.totalCount)
                && Objects.equals(unavailableDataDocks, that.unavailableDataDocks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                byCatalog,
                byDataDock,
                bySchema,
                dataDockCounts,
                lastUpdated,
                searchIndex,
                tables,
                totalCount,
                unavailableDataDocks,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UnifiedCatalogResponse{"
                + "byCatalog="
                + byCatalog
                + ", byDataDock="
                + byDataDock
                + ", bySchema="
                + bySchema
                + ", dataDockCounts="
                + dataDockCounts
                + ", lastUpdated="
                + lastUpdated
                + ", searchIndex="
                + searchIndex
                + ", tables="
                + tables
                + ", totalCount="
                + totalCount
                + ", unavailableDataDocks="
                + unavailableDataDocks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UnifiedCatalogResponse}. */
    public static final class Builder {
        private Map<String, List<String>> byCatalog;
        private Map<String, List<String>> byDataDock;
        private Map<String, List<String>> bySchema;
        private Map<String, Integer> dataDockCounts;
        private OffsetDateTime lastUpdated;
        private Map<String, List<String>> searchIndex;
        private Map<String, TableDataProductResponse> tables;
        private Integer totalCount;
        private List<String> unavailableDataDocks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code by_catalog} property.
         *
         * @param byCatalog the value
         * @return this builder
         */
        public Builder byCatalog(Map<String, List<String>> byCatalog) {
            this.byCatalog = Utils.mutableMap(byCatalog);
            return this;
        }

        /**
         * Puts an entry in {@code by_catalog}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putByCatalogItem(String key, List<String> item) {
            if (this.byCatalog == null) {
                this.byCatalog = new LinkedHashMap<>();
            }
            this.byCatalog.put(key, item);
            return this;
        }

        /**
         * The {@code by_data_dock} property.
         *
         * @param byDataDock the value
         * @return this builder
         */
        public Builder byDataDock(Map<String, List<String>> byDataDock) {
            this.byDataDock = Utils.mutableMap(byDataDock);
            return this;
        }

        /**
         * Puts an entry in {@code by_data_dock}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putByDataDockItem(String key, List<String> item) {
            if (this.byDataDock == null) {
                this.byDataDock = new LinkedHashMap<>();
            }
            this.byDataDock.put(key, item);
            return this;
        }

        /**
         * The {@code by_schema} property.
         *
         * @param bySchema the value
         * @return this builder
         */
        public Builder bySchema(Map<String, List<String>> bySchema) {
            this.bySchema = Utils.mutableMap(bySchema);
            return this;
        }

        /**
         * Puts an entry in {@code by_schema}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putBySchemaItem(String key, List<String> item) {
            if (this.bySchema == null) {
                this.bySchema = new LinkedHashMap<>();
            }
            this.bySchema.put(key, item);
            return this;
        }

        /**
         * The {@code data_dock_counts} property.
         *
         * @param dataDockCounts the value
         * @return this builder
         */
        public Builder dataDockCounts(Map<String, Integer> dataDockCounts) {
            this.dataDockCounts = Utils.mutableMap(dataDockCounts);
            return this;
        }

        /**
         * Puts an entry in {@code data_dock_counts}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDataDockCountsItem(String key, Integer item) {
            if (this.dataDockCounts == null) {
                this.dataDockCounts = new LinkedHashMap<>();
            }
            this.dataDockCounts.put(key, item);
            return this;
        }

        /**
         * The {@code last_updated} property.
         *
         * @param lastUpdated the value
         * @return this builder
         */
        public Builder lastUpdated(OffsetDateTime lastUpdated) {
            this.lastUpdated = lastUpdated;
            return this;
        }

        /**
         * The {@code search_index} property.
         *
         * @param searchIndex the value
         * @return this builder
         */
        public Builder searchIndex(Map<String, List<String>> searchIndex) {
            this.searchIndex = Utils.mutableMap(searchIndex);
            return this;
        }

        /**
         * Puts an entry in {@code search_index}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putSearchIndexItem(String key, List<String> item) {
            if (this.searchIndex == null) {
                this.searchIndex = new LinkedHashMap<>();
            }
            this.searchIndex.put(key, item);
            return this;
        }

        /**
         * The {@code tables} property.
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(Map<String, TableDataProductResponse> tables) {
            this.tables = Utils.mutableMap(tables);
            return this;
        }

        /**
         * Puts an entry in {@code tables}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putTablesItem(String key, TableDataProductResponse item) {
            if (this.tables == null) {
                this.tables = new LinkedHashMap<>();
            }
            this.tables.put(key, item);
            return this;
        }

        /**
         * The {@code total_count} property.
         *
         * @param totalCount the value
         * @return this builder
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * Docks left out because their policy engine could not say what the caller may see.
         *
         * @param unavailableDataDocks the value
         * @return this builder
         */
        public Builder unavailableDataDocks(List<String> unavailableDataDocks) {
            this.unavailableDataDocks = Utils.mutableList(unavailableDataDocks);
            return this;
        }

        /**
         * Adds an item to {@code unavailable_data_docks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnavailableDataDocksItem(String item) {
            if (this.unavailableDataDocks == null) {
                this.unavailableDataDocks = new ArrayList<>();
            }
            this.unavailableDataDocks.add(item);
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
         * The {@code UnifiedCatalogResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UnifiedCatalogResponse build() {
            Utils.checkRequired(byCatalog, "by_catalog");
            Utils.checkRequired(byDataDock, "by_data_dock");
            Utils.checkRequired(bySchema, "by_schema");
            Utils.checkRequired(dataDockCounts, "data_dock_counts");
            Utils.checkRequired(lastUpdated, "last_updated");
            Utils.checkRequired(searchIndex, "search_index");
            Utils.checkRequired(tables, "tables");
            Utils.checkRequired(totalCount, "total_count");
            return new UnifiedCatalogResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code UnifiedCatalogResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UnifiedCatalogResponse fromJson(String json) {
        return Utils.parse(json, UnifiedCatalogResponse.class);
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
