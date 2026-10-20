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
import java.util.UUID;

/**
 * Response for datadock security settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockSecuritySettingsResponse {
    @JsonProperty("column_label_matching")
    private Boolean columnLabelMatching;

    @JsonProperty("contextual_restrictions_enabled")
    private Boolean contextualRestrictionsEnabled;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_access_baseline")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DataAccessBaseline> dataAccessBaseline = JsonField.missing();

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("office_hours_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> officeHoursEnabled = JsonField.missing();

    @JsonProperty("read_only_mode")
    private Boolean readOnlyMode;

    @JsonProperty("rls_enabled_catalogs")
    private List<String> rlsEnabledCatalogs;

    @JsonProperty("rls_enabled_schemas")
    private List<String> rlsEnabledSchemas;

    @JsonProperty("rls_enabled_tables")
    private List<String> rlsEnabledTables;

    @JsonProperty("rls_label_column")
    private String rlsLabelColumn;

    @JsonProperty("sensitivity_enforcement")
    private Boolean sensitivityEnforcement;

    @JsonProperty("table_label_matching")
    private Boolean tableLabelMatching;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockSecuritySettingsResponse() {}

    private DataDockSecuritySettingsResponse(Builder builder) {
        this.columnLabelMatching = builder.columnLabelMatching;
        this.contextualRestrictionsEnabled = builder.contextualRestrictionsEnabled;
        this.createdAt = builder.createdAt;
        this.dataAccessBaseline = builder.dataAccessBaseline;
        this.dataDockId = builder.dataDockId;
        this.officeHoursEnabled = builder.officeHoursEnabled;
        this.readOnlyMode = builder.readOnlyMode;
        this.rlsEnabledCatalogs = Utils.copyList(builder.rlsEnabledCatalogs);
        this.rlsEnabledSchemas = Utils.copyList(builder.rlsEnabledSchemas);
        this.rlsEnabledTables = Utils.copyList(builder.rlsEnabledTables);
        this.rlsLabelColumn = builder.rlsLabelColumn;
        this.sensitivityEnforcement = builder.sensitivityEnforcement;
        this.tableLabelMatching = builder.tableLabelMatching;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockSecuritySettingsResponse}.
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
        builder.columnLabelMatching = columnLabelMatching;
        builder.contextualRestrictionsEnabled = contextualRestrictionsEnabled;
        builder.createdAt = createdAt;
        builder.dataAccessBaseline = dataAccessBaseline;
        builder.dataDockId = dataDockId;
        builder.officeHoursEnabled = officeHoursEnabled;
        builder.readOnlyMode = readOnlyMode;
        builder.rlsEnabledCatalogs = Utils.mutableList(rlsEnabledCatalogs);
        builder.rlsEnabledSchemas = Utils.mutableList(rlsEnabledSchemas);
        builder.rlsEnabledTables = Utils.mutableList(rlsEnabledTables);
        builder.rlsLabelColumn = rlsLabelColumn;
        builder.sensitivityEnforcement = sensitivityEnforcement;
        builder.tableLabelMatching = tableLabelMatching;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code column_label_matching} property.
     *
     * @return the value, never null
     */
    public Boolean columnLabelMatching() {
        return Utils.required(columnLabelMatching, "column_label_matching");
    }

    /**
     * The {@code contextual_restrictions_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean contextualRestrictionsEnabled() {
        return Utils.required(contextualRestrictionsEnabled, "contextual_restrictions_enabled");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code data_access_baseline} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DataAccessBaseline> dataAccessBaseline() {
        return dataAccessBaseline.asOptional();
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code office_hours_enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> officeHoursEnabled() {
        return officeHoursEnabled.asOptional();
    }

    /**
     * The {@code read_only_mode} property.
     *
     * @return the value, never null
     */
    public Boolean readOnlyMode() {
        return Utils.required(readOnlyMode, "read_only_mode");
    }

    /**
     * The {@code rls_enabled_catalogs} property.
     *
     * @return the value, never null
     */
    public List<String> rlsEnabledCatalogs() {
        return Utils.required(rlsEnabledCatalogs, "rls_enabled_catalogs");
    }

    /**
     * The {@code rls_enabled_schemas} property.
     *
     * @return the value, never null
     */
    public List<String> rlsEnabledSchemas() {
        return Utils.required(rlsEnabledSchemas, "rls_enabled_schemas");
    }

    /**
     * The {@code rls_enabled_tables} property.
     *
     * @return the value, never null
     */
    public List<String> rlsEnabledTables() {
        return Utils.required(rlsEnabledTables, "rls_enabled_tables");
    }

    /**
     * The {@code rls_label_column} property.
     *
     * @return the value, never null
     */
    public String rlsLabelColumn() {
        return Utils.required(rlsLabelColumn, "rls_label_column");
    }

    /**
     * The {@code sensitivity_enforcement} property.
     *
     * @return the value, never null
     */
    public Boolean sensitivityEnforcement() {
        return Utils.required(sensitivityEnforcement, "sensitivity_enforcement");
    }

    /**
     * The {@code table_label_matching} property.
     *
     * @return the value, never null
     */
    public Boolean tableLabelMatching() {
        return Utils.required(tableLabelMatching, "table_label_matching");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        DataDockSecuritySettingsResponse that = (DataDockSecuritySettingsResponse) o;
        return Objects.equals(columnLabelMatching, that.columnLabelMatching)
                && Objects.equals(contextualRestrictionsEnabled, that.contextualRestrictionsEnabled)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataAccessBaseline, that.dataAccessBaseline)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(officeHoursEnabled, that.officeHoursEnabled)
                && Objects.equals(readOnlyMode, that.readOnlyMode)
                && Objects.equals(rlsEnabledCatalogs, that.rlsEnabledCatalogs)
                && Objects.equals(rlsEnabledSchemas, that.rlsEnabledSchemas)
                && Objects.equals(rlsEnabledTables, that.rlsEnabledTables)
                && Objects.equals(rlsLabelColumn, that.rlsLabelColumn)
                && Objects.equals(sensitivityEnforcement, that.sensitivityEnforcement)
                && Objects.equals(tableLabelMatching, that.tableLabelMatching)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columnLabelMatching,
                contextualRestrictionsEnabled,
                createdAt,
                dataAccessBaseline,
                dataDockId,
                officeHoursEnabled,
                readOnlyMode,
                rlsEnabledCatalogs,
                rlsEnabledSchemas,
                rlsEnabledTables,
                rlsLabelColumn,
                sensitivityEnforcement,
                tableLabelMatching,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockSecuritySettingsResponse{"
                + "columnLabelMatching="
                + columnLabelMatching
                + ", contextualRestrictionsEnabled="
                + contextualRestrictionsEnabled
                + ", createdAt="
                + createdAt
                + ", dataAccessBaseline="
                + dataAccessBaseline
                + ", dataDockId="
                + dataDockId
                + ", officeHoursEnabled="
                + officeHoursEnabled
                + ", readOnlyMode="
                + readOnlyMode
                + ", rlsEnabledCatalogs="
                + rlsEnabledCatalogs
                + ", rlsEnabledSchemas="
                + rlsEnabledSchemas
                + ", rlsEnabledTables="
                + rlsEnabledTables
                + ", rlsLabelColumn="
                + rlsLabelColumn
                + ", sensitivityEnforcement="
                + sensitivityEnforcement
                + ", tableLabelMatching="
                + tableLabelMatching
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockSecuritySettingsResponse}. */
    public static final class Builder {
        private Boolean columnLabelMatching;
        private Boolean contextualRestrictionsEnabled;
        private OffsetDateTime createdAt;
        private JsonField<DataAccessBaseline> dataAccessBaseline = JsonField.missing();
        private UUID dataDockId;
        private JsonField<Boolean> officeHoursEnabled = JsonField.missing();
        private Boolean readOnlyMode;
        private List<String> rlsEnabledCatalogs;
        private List<String> rlsEnabledSchemas;
        private List<String> rlsEnabledTables;
        private String rlsLabelColumn;
        private Boolean sensitivityEnforcement;
        private Boolean tableLabelMatching;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code column_label_matching} property.
         *
         * @param columnLabelMatching the value
         * @return this builder
         */
        public Builder columnLabelMatching(Boolean columnLabelMatching) {
            this.columnLabelMatching = columnLabelMatching;
            return this;
        }

        /**
         * The {@code contextual_restrictions_enabled} property.
         *
         * @param contextualRestrictionsEnabled the value
         * @return this builder
         */
        public Builder contextualRestrictionsEnabled(Boolean contextualRestrictionsEnabled) {
            this.contextualRestrictionsEnabled = contextualRestrictionsEnabled;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code data_access_baseline} property.
         *
         * @param dataAccessBaseline the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataAccessBaseline(DataAccessBaseline dataAccessBaseline) {
            this.dataAccessBaseline = JsonField.ofNullable(dataAccessBaseline);
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code office_hours_enabled} property.
         *
         * @param officeHoursEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursEnabled(Boolean officeHoursEnabled) {
            this.officeHoursEnabled = JsonField.ofNullable(officeHoursEnabled);
            return this;
        }

        /**
         * The {@code read_only_mode} property.
         *
         * @param readOnlyMode the value
         * @return this builder
         */
        public Builder readOnlyMode(Boolean readOnlyMode) {
            this.readOnlyMode = readOnlyMode;
            return this;
        }

        /**
         * The {@code rls_enabled_catalogs} property.
         *
         * @param rlsEnabledCatalogs the value
         * @return this builder
         */
        public Builder rlsEnabledCatalogs(List<String> rlsEnabledCatalogs) {
            this.rlsEnabledCatalogs = Utils.mutableList(rlsEnabledCatalogs);
            return this;
        }

        /**
         * Adds an item to {@code rls_enabled_catalogs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRlsEnabledCatalogsItem(String item) {
            if (this.rlsEnabledCatalogs == null) {
                this.rlsEnabledCatalogs = new ArrayList<>();
            }
            this.rlsEnabledCatalogs.add(item);
            return this;
        }

        /**
         * The {@code rls_enabled_schemas} property.
         *
         * @param rlsEnabledSchemas the value
         * @return this builder
         */
        public Builder rlsEnabledSchemas(List<String> rlsEnabledSchemas) {
            this.rlsEnabledSchemas = Utils.mutableList(rlsEnabledSchemas);
            return this;
        }

        /**
         * Adds an item to {@code rls_enabled_schemas}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRlsEnabledSchemasItem(String item) {
            if (this.rlsEnabledSchemas == null) {
                this.rlsEnabledSchemas = new ArrayList<>();
            }
            this.rlsEnabledSchemas.add(item);
            return this;
        }

        /**
         * The {@code rls_enabled_tables} property.
         *
         * @param rlsEnabledTables the value
         * @return this builder
         */
        public Builder rlsEnabledTables(List<String> rlsEnabledTables) {
            this.rlsEnabledTables = Utils.mutableList(rlsEnabledTables);
            return this;
        }

        /**
         * Adds an item to {@code rls_enabled_tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRlsEnabledTablesItem(String item) {
            if (this.rlsEnabledTables == null) {
                this.rlsEnabledTables = new ArrayList<>();
            }
            this.rlsEnabledTables.add(item);
            return this;
        }

        /**
         * The {@code rls_label_column} property.
         *
         * @param rlsLabelColumn the value
         * @return this builder
         */
        public Builder rlsLabelColumn(String rlsLabelColumn) {
            this.rlsLabelColumn = rlsLabelColumn;
            return this;
        }

        /**
         * The {@code sensitivity_enforcement} property.
         *
         * @param sensitivityEnforcement the value
         * @return this builder
         */
        public Builder sensitivityEnforcement(Boolean sensitivityEnforcement) {
            this.sensitivityEnforcement = sensitivityEnforcement;
            return this;
        }

        /**
         * The {@code table_label_matching} property.
         *
         * @param tableLabelMatching the value
         * @return this builder
         */
        public Builder tableLabelMatching(Boolean tableLabelMatching) {
            this.tableLabelMatching = tableLabelMatching;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code DataDockSecuritySettingsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockSecuritySettingsResponse build() {
            Utils.checkRequired(columnLabelMatching, "column_label_matching");
            Utils.checkRequired(contextualRestrictionsEnabled, "contextual_restrictions_enabled");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(readOnlyMode, "read_only_mode");
            Utils.checkRequired(rlsEnabledCatalogs, "rls_enabled_catalogs");
            Utils.checkRequired(rlsEnabledSchemas, "rls_enabled_schemas");
            Utils.checkRequired(rlsEnabledTables, "rls_enabled_tables");
            Utils.checkRequired(rlsLabelColumn, "rls_label_column");
            Utils.checkRequired(sensitivityEnforcement, "sensitivity_enforcement");
            Utils.checkRequired(tableLabelMatching, "table_label_matching");
            Utils.checkRequired(updatedAt, "updated_at");
            return new DataDockSecuritySettingsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockSecuritySettingsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockSecuritySettingsResponse fromJson(String json) {
        return Utils.parse(json, DataDockSecuritySettingsResponse.class);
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
