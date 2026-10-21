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
 * Response for effective security settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EffectiveSecuritySettingsResponse {
    @JsonProperty("column_label_matching")
    private Boolean columnLabelMatching;

    @JsonProperty("contextual_restrictions_enabled")
    private Boolean contextualRestrictionsEnabled;

    @JsonProperty("data_access_baseline")
    private DataAccessBaseline dataAccessBaseline;

    @JsonProperty("office_hours_enabled")
    private Boolean officeHoursEnabled;

    @JsonProperty("office_hours_end_utc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursEndUtc = JsonField.missing();

    @JsonProperty("office_hours_start_utc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> officeHoursStartUtc = JsonField.missing();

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

    @JsonProperty("zero_trust_mode")
    private Boolean zeroTrustMode;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EffectiveSecuritySettingsResponse() {}

    private EffectiveSecuritySettingsResponse(Builder builder) {
        this.columnLabelMatching = builder.columnLabelMatching;
        this.contextualRestrictionsEnabled = builder.contextualRestrictionsEnabled;
        this.dataAccessBaseline = builder.dataAccessBaseline;
        this.officeHoursEnabled = builder.officeHoursEnabled;
        this.officeHoursEndUtc = builder.officeHoursEndUtc;
        this.officeHoursStartUtc = builder.officeHoursStartUtc;
        this.readOnlyMode = builder.readOnlyMode;
        this.rlsEnabledCatalogs = Utils.copyList(builder.rlsEnabledCatalogs);
        this.rlsEnabledSchemas = Utils.copyList(builder.rlsEnabledSchemas);
        this.rlsEnabledTables = Utils.copyList(builder.rlsEnabledTables);
        this.rlsLabelColumn = builder.rlsLabelColumn;
        this.sensitivityEnforcement = builder.sensitivityEnforcement;
        this.tableLabelMatching = builder.tableLabelMatching;
        this.zeroTrustMode = builder.zeroTrustMode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EffectiveSecuritySettingsResponse}.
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
        builder.officeHoursEnabled = officeHoursEnabled;
        builder.officeHoursEndUtc = officeHoursEndUtc;
        builder.officeHoursStartUtc = officeHoursStartUtc;
        builder.readOnlyMode = readOnlyMode;
        builder.rlsEnabledCatalogs = Utils.mutableList(rlsEnabledCatalogs);
        builder.rlsEnabledSchemas = Utils.mutableList(rlsEnabledSchemas);
        builder.rlsEnabledTables = Utils.mutableList(rlsEnabledTables);
        builder.rlsLabelColumn = rlsLabelColumn;
        builder.sensitivityEnforcement = sensitivityEnforcement;
        builder.tableLabelMatching = tableLabelMatching;
        builder.zeroTrustMode = zeroTrustMode;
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
     * The {@code data_access_baseline} property.
     *
     * @return the value, never null
     */
    public DataAccessBaseline dataAccessBaseline() {
        return Utils.required(dataAccessBaseline, "data_access_baseline");
    }

    /**
     * The {@code office_hours_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean officeHoursEnabled() {
        return Utils.required(officeHoursEnabled, "office_hours_enabled");
    }

    /**
     * The {@code office_hours_end_utc} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> officeHoursEndUtc() {
        return officeHoursEndUtc.asOptional();
    }

    /**
     * The {@code office_hours_start_utc} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> officeHoursStartUtc() {
        return officeHoursStartUtc.asOptional();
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
     * The {@code zero_trust_mode} property.
     *
     * @return the value, never null
     */
    public Boolean zeroTrustMode() {
        return Utils.required(zeroTrustMode, "zero_trust_mode");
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
        EffectiveSecuritySettingsResponse that = (EffectiveSecuritySettingsResponse) o;
        return Objects.equals(columnLabelMatching, that.columnLabelMatching)
                && Objects.equals(contextualRestrictionsEnabled, that.contextualRestrictionsEnabled)
                && Objects.equals(dataAccessBaseline, that.dataAccessBaseline)
                && Objects.equals(officeHoursEnabled, that.officeHoursEnabled)
                && Objects.equals(officeHoursEndUtc, that.officeHoursEndUtc)
                && Objects.equals(officeHoursStartUtc, that.officeHoursStartUtc)
                && Objects.equals(readOnlyMode, that.readOnlyMode)
                && Objects.equals(rlsEnabledCatalogs, that.rlsEnabledCatalogs)
                && Objects.equals(rlsEnabledSchemas, that.rlsEnabledSchemas)
                && Objects.equals(rlsEnabledTables, that.rlsEnabledTables)
                && Objects.equals(rlsLabelColumn, that.rlsLabelColumn)
                && Objects.equals(sensitivityEnforcement, that.sensitivityEnforcement)
                && Objects.equals(tableLabelMatching, that.tableLabelMatching)
                && Objects.equals(zeroTrustMode, that.zeroTrustMode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                columnLabelMatching,
                contextualRestrictionsEnabled,
                dataAccessBaseline,
                officeHoursEnabled,
                officeHoursEndUtc,
                officeHoursStartUtc,
                readOnlyMode,
                rlsEnabledCatalogs,
                rlsEnabledSchemas,
                rlsEnabledTables,
                rlsLabelColumn,
                sensitivityEnforcement,
                tableLabelMatching,
                zeroTrustMode,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EffectiveSecuritySettingsResponse{"
                + "columnLabelMatching="
                + columnLabelMatching
                + ", contextualRestrictionsEnabled="
                + contextualRestrictionsEnabled
                + ", dataAccessBaseline="
                + dataAccessBaseline
                + ", officeHoursEnabled="
                + officeHoursEnabled
                + ", officeHoursEndUtc="
                + officeHoursEndUtc
                + ", officeHoursStartUtc="
                + officeHoursStartUtc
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
                + ", zeroTrustMode="
                + zeroTrustMode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EffectiveSecuritySettingsResponse}. */
    public static final class Builder {
        private Boolean columnLabelMatching;
        private Boolean contextualRestrictionsEnabled;
        private DataAccessBaseline dataAccessBaseline;
        private Boolean officeHoursEnabled;
        private JsonField<String> officeHoursEndUtc = JsonField.missing();
        private JsonField<String> officeHoursStartUtc = JsonField.missing();
        private Boolean readOnlyMode;
        private List<String> rlsEnabledCatalogs;
        private List<String> rlsEnabledSchemas;
        private List<String> rlsEnabledTables;
        private String rlsLabelColumn;
        private Boolean sensitivityEnforcement;
        private Boolean tableLabelMatching;
        private Boolean zeroTrustMode;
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
         * The {@code data_access_baseline} property.
         *
         * @param dataAccessBaseline the value
         * @return this builder
         */
        public Builder dataAccessBaseline(DataAccessBaseline dataAccessBaseline) {
            this.dataAccessBaseline = dataAccessBaseline;
            return this;
        }

        /**
         * The {@code office_hours_enabled} property.
         *
         * @param officeHoursEnabled the value
         * @return this builder
         */
        public Builder officeHoursEnabled(Boolean officeHoursEnabled) {
            this.officeHoursEnabled = officeHoursEnabled;
            return this;
        }

        /**
         * The {@code office_hours_end_utc} property.
         *
         * @param officeHoursEndUtc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursEndUtc(String officeHoursEndUtc) {
            this.officeHoursEndUtc = JsonField.ofNullable(officeHoursEndUtc);
            return this;
        }

        /**
         * The {@code office_hours_start_utc} property.
         *
         * @param officeHoursStartUtc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder officeHoursStartUtc(String officeHoursStartUtc) {
            this.officeHoursStartUtc = JsonField.ofNullable(officeHoursStartUtc);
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
         * The {@code zero_trust_mode} property.
         *
         * @param zeroTrustMode the value
         * @return this builder
         */
        public Builder zeroTrustMode(Boolean zeroTrustMode) {
            this.zeroTrustMode = zeroTrustMode;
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
         * The {@code EffectiveSecuritySettingsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EffectiveSecuritySettingsResponse build() {
            Utils.checkRequired(columnLabelMatching, "column_label_matching");
            Utils.checkRequired(contextualRestrictionsEnabled, "contextual_restrictions_enabled");
            Utils.checkRequired(dataAccessBaseline, "data_access_baseline");
            Utils.checkRequired(officeHoursEnabled, "office_hours_enabled");
            Utils.checkRequired(readOnlyMode, "read_only_mode");
            Utils.checkRequired(rlsEnabledCatalogs, "rls_enabled_catalogs");
            Utils.checkRequired(rlsEnabledSchemas, "rls_enabled_schemas");
            Utils.checkRequired(rlsEnabledTables, "rls_enabled_tables");
            Utils.checkRequired(rlsLabelColumn, "rls_label_column");
            Utils.checkRequired(sensitivityEnforcement, "sensitivity_enforcement");
            Utils.checkRequired(tableLabelMatching, "table_label_matching");
            Utils.checkRequired(zeroTrustMode, "zero_trust_mode");
            return new EffectiveSecuritySettingsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EffectiveSecuritySettingsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EffectiveSecuritySettingsResponse fromJson(String json) {
        return Utils.parse(json, EffectiveSecuritySettingsResponse.class);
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
