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
public final class TableDataProductResponse {
    @JsonProperty("catalog_name")
    private String catalogName;

    @JsonProperty("column_count")
    private Integer columnCount;

    @JsonProperty("columns")
    private List<TableColumnResponse> columns;

    @JsonProperty("data_dock_host")
    private String dataDockHost;

    @JsonProperty("data_dock_id")
    private String dataDockId;

    @JsonProperty("data_dock_name")
    private String dataDockName;

    @JsonProperty("data_dock_port")
    private Integer dataDockPort;

    @JsonProperty("data_dock_type")
    private String dataDockType;

    @JsonProperty("id")
    private String id;

    @JsonProperty("last_refreshed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastRefreshed = JsonField.missing();

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("status")
    private String status;

    @JsonProperty("table_name")
    private String tableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TableDataProductResponse() {}

    private TableDataProductResponse(Builder builder) {
        this.catalogName = builder.catalogName;
        this.columnCount = builder.columnCount;
        this.columns = Utils.copyList(builder.columns);
        this.dataDockHost = builder.dataDockHost;
        this.dataDockId = builder.dataDockId;
        this.dataDockName = builder.dataDockName;
        this.dataDockPort = builder.dataDockPort;
        this.dataDockType = builder.dataDockType;
        this.id = builder.id;
        this.lastRefreshed = builder.lastRefreshed;
        this.schemaName = builder.schemaName;
        this.status = builder.status;
        this.tableName = builder.tableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TableDataProductResponse}.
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
        builder.catalogName = catalogName;
        builder.columnCount = columnCount;
        builder.columns = Utils.mutableList(columns);
        builder.dataDockHost = dataDockHost;
        builder.dataDockId = dataDockId;
        builder.dataDockName = dataDockName;
        builder.dataDockPort = dataDockPort;
        builder.dataDockType = dataDockType;
        builder.id = id;
        builder.lastRefreshed = lastRefreshed;
        builder.schemaName = schemaName;
        builder.status = status;
        builder.tableName = tableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog_name} property.
     *
     * @return the value, never null
     */
    public String catalogName() {
        return Utils.required(catalogName, "catalog_name");
    }

    /**
     * The {@code column_count} property.
     *
     * @return the value, never null
     */
    public Integer columnCount() {
        return Utils.required(columnCount, "column_count");
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<TableColumnResponse> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The {@code data_dock_host} property.
     *
     * @return the value, never null
     */
    public String dataDockHost() {
        return Utils.required(dataDockHost, "data_dock_host");
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public String dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code data_dock_name} property.
     *
     * @return the value, never null
     */
    public String dataDockName() {
        return Utils.required(dataDockName, "data_dock_name");
    }

    /**
     * The {@code data_dock_port} property.
     *
     * @return the value, never null
     */
    public Integer dataDockPort() {
        return Utils.required(dataDockPort, "data_dock_port");
    }

    /**
     * The {@code data_dock_type} property.
     *
     * @return the value, never null
     */
    public String dataDockType() {
        return Utils.required(dataDockType, "data_dock_type");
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
     * The {@code last_refreshed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastRefreshed() {
        return lastRefreshed.asOptional();
    }

    /**
     * The {@code schema_name} property.
     *
     * @return the value, never null
     */
    public String schemaName() {
        return Utils.required(schemaName, "schema_name");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code table_name} property.
     *
     * @return the value, never null
     */
    public String tableName() {
        return Utils.required(tableName, "table_name");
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
        TableDataProductResponse that = (TableDataProductResponse) o;
        return Objects.equals(catalogName, that.catalogName)
                && Objects.equals(columnCount, that.columnCount)
                && Objects.equals(columns, that.columns)
                && Objects.equals(dataDockHost, that.dataDockHost)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(dataDockName, that.dataDockName)
                && Objects.equals(dataDockPort, that.dataDockPort)
                && Objects.equals(dataDockType, that.dataDockType)
                && Objects.equals(id, that.id)
                && Objects.equals(lastRefreshed, that.lastRefreshed)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(status, that.status)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalogName,
                columnCount,
                columns,
                dataDockHost,
                dataDockId,
                dataDockName,
                dataDockPort,
                dataDockType,
                id,
                lastRefreshed,
                schemaName,
                status,
                tableName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TableDataProductResponse{"
                + "catalogName="
                + catalogName
                + ", columnCount="
                + columnCount
                + ", columns="
                + columns
                + ", dataDockHost="
                + dataDockHost
                + ", dataDockId="
                + dataDockId
                + ", dataDockName="
                + dataDockName
                + ", dataDockPort="
                + dataDockPort
                + ", dataDockType="
                + dataDockType
                + ", id="
                + id
                + ", lastRefreshed="
                + lastRefreshed
                + ", schemaName="
                + schemaName
                + ", status="
                + status
                + ", tableName="
                + tableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TableDataProductResponse}. */
    public static final class Builder {
        private String catalogName;
        private Integer columnCount;
        private List<TableColumnResponse> columns;
        private String dataDockHost;
        private String dataDockId;
        private String dataDockName;
        private Integer dataDockPort;
        private String dataDockType;
        private String id;
        private JsonField<OffsetDateTime> lastRefreshed = JsonField.missing();
        private String schemaName;
        private String status;
        private String tableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog_name} property.
         *
         * @param catalogName the value
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * The {@code column_count} property.
         *
         * @param columnCount the value
         * @return this builder
         */
        public Builder columnCount(Integer columnCount) {
            this.columnCount = columnCount;
            return this;
        }

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<TableColumnResponse> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(TableColumnResponse item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The {@code data_dock_host} property.
         *
         * @param dataDockHost the value
         * @return this builder
         */
        public Builder dataDockHost(String dataDockHost) {
            this.dataDockHost = dataDockHost;
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(String dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code data_dock_name} property.
         *
         * @param dataDockName the value
         * @return this builder
         */
        public Builder dataDockName(String dataDockName) {
            this.dataDockName = dataDockName;
            return this;
        }

        /**
         * The {@code data_dock_port} property.
         *
         * @param dataDockPort the value
         * @return this builder
         */
        public Builder dataDockPort(Integer dataDockPort) {
            this.dataDockPort = dataDockPort;
            return this;
        }

        /**
         * The {@code data_dock_type} property.
         *
         * @param dataDockType the value
         * @return this builder
         */
        public Builder dataDockType(String dataDockType) {
            this.dataDockType = dataDockType;
            return this;
        }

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
         * The {@code last_refreshed} property.
         *
         * @param lastRefreshed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRefreshed(OffsetDateTime lastRefreshed) {
            this.lastRefreshed = JsonField.ofNullable(lastRefreshed);
            return this;
        }

        /**
         * The {@code schema_name} property.
         *
         * @param schemaName the value
         * @return this builder
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code table_name} property.
         *
         * @param tableName the value
         * @return this builder
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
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
         * The {@code TableDataProductResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TableDataProductResponse build() {
            Utils.checkRequired(catalogName, "catalog_name");
            Utils.checkRequired(columnCount, "column_count");
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(dataDockHost, "data_dock_host");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(dataDockName, "data_dock_name");
            Utils.checkRequired(dataDockPort, "data_dock_port");
            Utils.checkRequired(dataDockType, "data_dock_type");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(tableName, "table_name");
            return new TableDataProductResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TableDataProductResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TableDataProductResponse fromJson(String json) {
        return Utils.parse(json, TableDataProductResponse.class);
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
