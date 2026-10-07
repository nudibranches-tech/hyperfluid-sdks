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

/**
 * Request to create Iceberg table metadata.
 *
 * <p>The modern flow is structured: the client sends <code>columns</code>, <code>medallion_tier
 * </code>, and optional partitioning/sort/properties; the backend generates the DDL, executes it,
 * saves metadata, and materializes the TrinoTable CRD from the same structured input. <code>
 * ddl_statement</code> is kept as an optional backward-compatibility field for callers that still
 * generate DDL client-side. When both are present, structured fields win and <code>ddl_statement
 * </code> is ignored.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateIcebergTableMetadataRequest {
    @JsonProperty("columns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<IcebergColumnDefinition>> columns = JsonField.missing();

    @JsonProperty("ddl_statement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ddlStatement = JsonField.missing();

    @JsonProperty("description")
    private String description;

    @JsonProperty("medallion_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MedallionTier> medallionTier = JsonField.missing();

    @JsonProperty("partition_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> partitionBy = JsonField.missing();

    @JsonProperty("primary_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> primaryKey = JsonField.missing();

    @JsonProperty("schema_id")
    private UUID schemaId;

    @JsonProperty("sort_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> sortOrder = JsonField.missing();

    @JsonProperty("table_name")
    private String tableName;

    @JsonProperty("table_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Object> tableProperties = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateIcebergTableMetadataRequest() {}

    private CreateIcebergTableMetadataRequest(Builder builder) {
        this.columns = builder.columns.map(Utils::copyList);
        this.ddlStatement = builder.ddlStatement;
        this.description = builder.description;
        this.medallionTier = builder.medallionTier;
        this.partitionBy = builder.partitionBy.map(Utils::copyList);
        this.primaryKey = builder.primaryKey.map(Utils::copyList);
        this.schemaId = builder.schemaId;
        this.sortOrder = builder.sortOrder.map(Utils::copyList);
        this.tableName = builder.tableName;
        this.tableProperties = builder.tableProperties;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateIcebergTableMetadataRequest}.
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
        builder.columns = columns.map(Utils::mutableList);
        builder.ddlStatement = ddlStatement;
        builder.description = description;
        builder.medallionTier = medallionTier;
        builder.partitionBy = partitionBy.map(Utils::mutableList);
        builder.primaryKey = primaryKey.map(Utils::mutableList);
        builder.schemaId = schemaId;
        builder.sortOrder = sortOrder.map(Utils::mutableList);
        builder.tableName = tableName;
        builder.tableProperties = tableProperties;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<IcebergColumnDefinition>> columns() {
        return columns.asOptional();
    }

    /**
     * The {@code ddl_statement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ddlStatement() {
        return ddlStatement.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code medallion_tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MedallionTier> medallionTier() {
        return medallionTier.asOptional();
    }

    /**
     * The {@code partition_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> partitionBy() {
        return partitionBy.asOptional();
    }

    /**
     * The {@code primary_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> primaryKey() {
        return primaryKey.asOptional();
    }

    /**
     * The {@code schema_id} property.
     *
     * @return the value, never null
     */
    public UUID schemaId() {
        return Utils.required(schemaId, "schema_id");
    }

    /**
     * The {@code sort_order} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> sortOrder() {
        return sortOrder.asOptional();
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
     * The {@code table_properties} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Object> tableProperties() {
        return tableProperties.asOptional();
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
        CreateIcebergTableMetadataRequest that = (CreateIcebergTableMetadataRequest) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(ddlStatement, that.ddlStatement)
                && Objects.equals(description, that.description)
                && Objects.equals(medallionTier, that.medallionTier)
                && Objects.equals(partitionBy, that.partitionBy)
                && Objects.equals(primaryKey, that.primaryKey)
                && Objects.equals(schemaId, that.schemaId)
                && Objects.equals(sortOrder, that.sortOrder)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(tableProperties, that.tableProperties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columns,
                ddlStatement,
                description,
                medallionTier,
                partitionBy,
                primaryKey,
                schemaId,
                sortOrder,
                tableName,
                tableProperties,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateIcebergTableMetadataRequest{"
                + "columns="
                + columns
                + ", ddlStatement="
                + ddlStatement
                + ", description="
                + description
                + ", medallionTier="
                + medallionTier
                + ", partitionBy="
                + partitionBy
                + ", primaryKey="
                + primaryKey
                + ", schemaId="
                + schemaId
                + ", sortOrder="
                + sortOrder
                + ", tableName="
                + tableName
                + ", tableProperties="
                + tableProperties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateIcebergTableMetadataRequest}. */
    public static final class Builder {
        private JsonField<List<IcebergColumnDefinition>> columns = JsonField.missing();
        private JsonField<String> ddlStatement = JsonField.missing();
        private String description;
        private JsonField<MedallionTier> medallionTier = JsonField.missing();
        private JsonField<List<String>> partitionBy = JsonField.missing();
        private JsonField<List<String>> primaryKey = JsonField.missing();
        private UUID schemaId;
        private JsonField<List<String>> sortOrder = JsonField.missing();
        private String tableName;
        private JsonField<Object> tableProperties = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code columns} property.
         *
         * @param columns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder columns(List<IcebergColumnDefinition> columns) {
            this.columns = JsonField.ofNullable(Utils.mutableList(columns));
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(IcebergColumnDefinition item) {
            List<IcebergColumnDefinition> items = this.columns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.columns = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code ddl_statement} property.
         *
         * @param ddlStatement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ddlStatement(String ddlStatement) {
            this.ddlStatement = JsonField.ofNullable(ddlStatement);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code medallion_tier} property.
         *
         * @param medallionTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder medallionTier(MedallionTier medallionTier) {
            this.medallionTier = JsonField.ofNullable(medallionTier);
            return this;
        }

        /**
         * The {@code partition_by} property.
         *
         * @param partitionBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partitionBy(List<String> partitionBy) {
            this.partitionBy = JsonField.ofNullable(Utils.mutableList(partitionBy));
            return this;
        }

        /**
         * Adds an item to {@code partition_by}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartitionByItem(String item) {
            List<String> items = this.partitionBy.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.partitionBy = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code primary_key} property.
         *
         * @param primaryKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder primaryKey(List<String> primaryKey) {
            this.primaryKey = JsonField.ofNullable(Utils.mutableList(primaryKey));
            return this;
        }

        /**
         * Adds an item to {@code primary_key}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPrimaryKeyItem(String item) {
            List<String> items = this.primaryKey.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.primaryKey = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code schema_id} property.
         *
         * @param schemaId the value
         * @return this builder
         */
        public Builder schemaId(UUID schemaId) {
            this.schemaId = schemaId;
            return this;
        }

        /**
         * The {@code sort_order} property.
         *
         * @param sortOrder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sortOrder(List<String> sortOrder) {
            this.sortOrder = JsonField.ofNullable(Utils.mutableList(sortOrder));
            return this;
        }

        /**
         * Adds an item to {@code sort_order}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSortOrderItem(String item) {
            List<String> items = this.sortOrder.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.sortOrder = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code table_properties} property.
         *
         * @param tableProperties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tableProperties(Object tableProperties) {
            this.tableProperties = JsonField.ofNullable(tableProperties);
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
         * The {@code CreateIcebergTableMetadataRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateIcebergTableMetadataRequest build() {
            Utils.checkRequired(description, "description");
            Utils.checkRequired(schemaId, "schema_id");
            Utils.checkRequired(tableName, "table_name");
            return new CreateIcebergTableMetadataRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateIcebergTableMetadataRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateIcebergTableMetadataRequest fromJson(String json) {
        return Utils.parse(json, CreateIcebergTableMetadataRequest.class);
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
