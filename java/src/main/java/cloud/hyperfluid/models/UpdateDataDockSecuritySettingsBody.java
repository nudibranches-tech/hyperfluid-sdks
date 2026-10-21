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
 * Request to update datadock security settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateDataDockSecuritySettingsBody {
    @JsonProperty("column_label_matching")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> columnLabelMatching = JsonField.missing();

    @JsonProperty("contextual_restrictions_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> contextualRestrictionsEnabled = JsonField.missing();

    @JsonProperty("data_access_baseline")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DataAccessBaseline> dataAccessBaseline = JsonField.missing();

    @JsonProperty("office_hours_override")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursOverride = JsonField.missing();

    @JsonProperty("read_only_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> readOnlyMode = JsonField.missing();

    @JsonProperty("rls_enabled_catalogs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> rlsEnabledCatalogs = JsonField.missing();

    @JsonProperty("rls_enabled_schemas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> rlsEnabledSchemas = JsonField.missing();

    @JsonProperty("rls_enabled_tables")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> rlsEnabledTables = JsonField.missing();

    @JsonProperty("rls_label_column")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rlsLabelColumn = JsonField.missing();

    @JsonProperty("sensitivity_enforcement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sensitivityEnforcement = JsonField.missing();

    @JsonProperty("table_label_matching")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> tableLabelMatching = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDataDockSecuritySettingsBody() {}

    private UpdateDataDockSecuritySettingsBody(Builder builder) {
        this.columnLabelMatching = builder.columnLabelMatching;
        this.contextualRestrictionsEnabled = builder.contextualRestrictionsEnabled;
        this.dataAccessBaseline = builder.dataAccessBaseline;
        this.officeHoursOverride = builder.officeHoursOverride;
        this.readOnlyMode = builder.readOnlyMode;
        this.rlsEnabledCatalogs = builder.rlsEnabledCatalogs.map(Utils::copyList);
        this.rlsEnabledSchemas = builder.rlsEnabledSchemas.map(Utils::copyList);
        this.rlsEnabledTables = builder.rlsEnabledTables.map(Utils::copyList);
        this.rlsLabelColumn = builder.rlsLabelColumn;
        this.sensitivityEnforcement = builder.sensitivityEnforcement;
        this.tableLabelMatching = builder.tableLabelMatching;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDataDockSecuritySettingsBody}.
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
        builder.dataAccessBaseline = dataAccessBaseline;
        builder.officeHoursOverride = officeHoursOverride;
        builder.readOnlyMode = readOnlyMode;
        builder.rlsEnabledCatalogs = rlsEnabledCatalogs.map(Utils::mutableList);
        builder.rlsEnabledSchemas = rlsEnabledSchemas.map(Utils::mutableList);
        builder.rlsEnabledTables = rlsEnabledTables.map(Utils::mutableList);
        builder.rlsLabelColumn = rlsLabelColumn;
        builder.sensitivityEnforcement = sensitivityEnforcement;
        builder.tableLabelMatching = tableLabelMatching;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code column_label_matching} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> columnLabelMatching() {
        return columnLabelMatching.asOptional();
    }

    /**
     * The {@code contextual_restrictions_enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> contextualRestrictionsEnabled() {
        return contextualRestrictionsEnabled.asOptional();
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
     * Office hours override: "inherit", "enabled", or "disabled"
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> officeHoursOverride() {
        return officeHoursOverride.asOptional();
    }

    /**
     * The {@code read_only_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> readOnlyMode() {
        return readOnlyMode.asOptional();
    }

    /**
     * The {@code rls_enabled_catalogs} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> rlsEnabledCatalogs() {
        return rlsEnabledCatalogs.asOptional();
    }

    /**
     * The {@code rls_enabled_schemas} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> rlsEnabledSchemas() {
        return rlsEnabledSchemas.asOptional();
    }

    /**
     * The {@code rls_enabled_tables} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> rlsEnabledTables() {
        return rlsEnabledTables.asOptional();
    }

    /**
     * The {@code rls_label_column} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rlsLabelColumn() {
        return rlsLabelColumn.asOptional();
    }

    /**
     * The {@code sensitivity_enforcement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sensitivityEnforcement() {
        return sensitivityEnforcement.asOptional();
    }

    /**
     * The {@code table_label_matching} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> tableLabelMatching() {
        return tableLabelMatching.asOptional();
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
        UpdateDataDockSecuritySettingsBody that = (UpdateDataDockSecuritySettingsBody) o;
        return Objects.equals(columnLabelMatching, that.columnLabelMatching)
                && Objects.equals(contextualRestrictionsEnabled, that.contextualRestrictionsEnabled)
                && Objects.equals(dataAccessBaseline, that.dataAccessBaseline)
                && Objects.equals(officeHoursOverride, that.officeHoursOverride)
                && Objects.equals(readOnlyMode, that.readOnlyMode)
                && Objects.equals(rlsEnabledCatalogs, that.rlsEnabledCatalogs)
                && Objects.equals(rlsEnabledSchemas, that.rlsEnabledSchemas)
                && Objects.equals(rlsEnabledTables, that.rlsEnabledTables)
                && Objects.equals(rlsLabelColumn, that.rlsLabelColumn)
                && Objects.equals(sensitivityEnforcement, that.sensitivityEnforcement)
                && Objects.equals(tableLabelMatching, that.tableLabelMatching)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columnLabelMatching,
                contextualRestrictionsEnabled,
                dataAccessBaseline,
                officeHoursOverride,
                readOnlyMode,
                rlsEnabledCatalogs,
                rlsEnabledSchemas,
                rlsEnabledTables,
                rlsLabelColumn,
                sensitivityEnforcement,
                tableLabelMatching,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDataDockSecuritySettingsBody{"
                + "columnLabelMatching="
                + columnLabelMatching
                + ", contextualRestrictionsEnabled="
                + contextualRestrictionsEnabled
                + ", dataAccessBaseline="
                + dataAccessBaseline
                + ", officeHoursOverride="
                + officeHoursOverride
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
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDataDockSecuritySettingsBody}. */
    public static final class Builder {
        private JsonField<Boolean> columnLabelMatching = JsonField.missing();
        private JsonField<Boolean> contextualRestrictionsEnabled = JsonField.missing();
        private JsonField<DataAccessBaseline> dataAccessBaseline = JsonField.missing();
        private JsonField<String> officeHoursOverride = JsonField.missing();
        private JsonField<Boolean> readOnlyMode = JsonField.missing();
        private JsonField<List<String>> rlsEnabledCatalogs = JsonField.missing();
        private JsonField<List<String>> rlsEnabledSchemas = JsonField.missing();
        private JsonField<List<String>> rlsEnabledTables = JsonField.missing();
        private JsonField<String> rlsLabelColumn = JsonField.missing();
        private JsonField<Boolean> sensitivityEnforcement = JsonField.missing();
        private JsonField<Boolean> tableLabelMatching = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code column_label_matching} property.
         *
         * @param columnLabelMatching the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder columnLabelMatching(Boolean columnLabelMatching) {
            this.columnLabelMatching = JsonField.ofNullable(columnLabelMatching);
            return this;
        }

        /**
         * The {@code contextual_restrictions_enabled} property.
         *
         * @param contextualRestrictionsEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contextualRestrictionsEnabled(Boolean contextualRestrictionsEnabled) {
            this.contextualRestrictionsEnabled =
                    JsonField.ofNullable(contextualRestrictionsEnabled);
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
         * Office hours override: "inherit", "enabled", or "disabled"
         *
         * @param officeHoursOverride the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursOverride(String officeHoursOverride) {
            this.officeHoursOverride = JsonField.ofNullable(officeHoursOverride);
            return this;
        }

        /**
         * The {@code read_only_mode} property.
         *
         * @param readOnlyMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readOnlyMode(Boolean readOnlyMode) {
            this.readOnlyMode = JsonField.ofNullable(readOnlyMode);
            return this;
        }

        /**
         * The {@code rls_enabled_catalogs} property.
         *
         * @param rlsEnabledCatalogs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rlsEnabledCatalogs(List<String> rlsEnabledCatalogs) {
            this.rlsEnabledCatalogs = JsonField.ofNullable(Utils.mutableList(rlsEnabledCatalogs));
            return this;
        }

        /**
         * Adds an item to {@code rls_enabled_catalogs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRlsEnabledCatalogsItem(String item) {
            List<String> items = this.rlsEnabledCatalogs.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.rlsEnabledCatalogs = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code rls_enabled_schemas} property.
         *
         * @param rlsEnabledSchemas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rlsEnabledSchemas(List<String> rlsEnabledSchemas) {
            this.rlsEnabledSchemas = JsonField.ofNullable(Utils.mutableList(rlsEnabledSchemas));
            return this;
        }

        /**
         * Adds an item to {@code rls_enabled_schemas}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRlsEnabledSchemasItem(String item) {
            List<String> items = this.rlsEnabledSchemas.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.rlsEnabledSchemas = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code rls_enabled_tables} property.
         *
         * @param rlsEnabledTables the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rlsEnabledTables(List<String> rlsEnabledTables) {
            this.rlsEnabledTables = JsonField.ofNullable(Utils.mutableList(rlsEnabledTables));
            return this;
        }

        /**
         * Adds an item to {@code rls_enabled_tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRlsEnabledTablesItem(String item) {
            List<String> items = this.rlsEnabledTables.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.rlsEnabledTables = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code rls_label_column} property.
         *
         * @param rlsLabelColumn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rlsLabelColumn(String rlsLabelColumn) {
            this.rlsLabelColumn = JsonField.ofNullable(rlsLabelColumn);
            return this;
        }

        /**
         * The {@code sensitivity_enforcement} property.
         *
         * @param sensitivityEnforcement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sensitivityEnforcement(Boolean sensitivityEnforcement) {
            this.sensitivityEnforcement = JsonField.ofNullable(sensitivityEnforcement);
            return this;
        }

        /**
         * The {@code table_label_matching} property.
         *
         * @param tableLabelMatching the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tableLabelMatching(Boolean tableLabelMatching) {
            this.tableLabelMatching = JsonField.ofNullable(tableLabelMatching);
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
         * The {@code UpdateDataDockSecuritySettingsBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDataDockSecuritySettingsBody build() {
            return new UpdateDataDockSecuritySettingsBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDataDockSecuritySettingsBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDataDockSecuritySettingsBody fromJson(String json) {
        return Utils.parse(json, UpdateDataDockSecuritySettingsBody.class);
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
