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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The catalog at a glance.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergHealthSummary {
    @JsonProperty("delete_files_total")
    private Long deleteFilesTotal;

    @JsonProperty("last_scan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<IcebergHealthScan> lastScan = JsonField.missing();

    @JsonProperty("newest_measured_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> newestMeasuredAt = JsonField.missing();

    @JsonProperty("oldest_measured_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> oldestMeasuredAt = JsonField.missing();

    @JsonProperty("reclaimable_files")
    private Long reclaimableFiles;

    @JsonProperty("small_files_total")
    private Long smallFilesTotal;

    @JsonProperty("tables_critical")
    private Long tablesCritical;

    @JsonProperty("tables_healthy")
    private Long tablesHealthy;

    @JsonProperty("tables_measured")
    private Long tablesMeasured;

    @JsonProperty("tables_needing_attention_out_of_scope")
    private Long tablesNeedingAttentionOutOfScope;

    @JsonProperty("tables_unknown")
    private Long tablesUnknown;

    @JsonProperty("tables_warning")
    private Long tablesWarning;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergHealthSummary() {}

    private IcebergHealthSummary(Builder builder) {
        this.deleteFilesTotal = builder.deleteFilesTotal;
        this.lastScan = builder.lastScan;
        this.newestMeasuredAt = builder.newestMeasuredAt;
        this.oldestMeasuredAt = builder.oldestMeasuredAt;
        this.reclaimableFiles = builder.reclaimableFiles;
        this.smallFilesTotal = builder.smallFilesTotal;
        this.tablesCritical = builder.tablesCritical;
        this.tablesHealthy = builder.tablesHealthy;
        this.tablesMeasured = builder.tablesMeasured;
        this.tablesNeedingAttentionOutOfScope = builder.tablesNeedingAttentionOutOfScope;
        this.tablesUnknown = builder.tablesUnknown;
        this.tablesWarning = builder.tablesWarning;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergHealthSummary}.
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
        builder.deleteFilesTotal = deleteFilesTotal;
        builder.lastScan = lastScan;
        builder.newestMeasuredAt = newestMeasuredAt;
        builder.oldestMeasuredAt = oldestMeasuredAt;
        builder.reclaimableFiles = reclaimableFiles;
        builder.smallFilesTotal = smallFilesTotal;
        builder.tablesCritical = tablesCritical;
        builder.tablesHealthy = tablesHealthy;
        builder.tablesMeasured = tablesMeasured;
        builder.tablesNeedingAttentionOutOfScope = tablesNeedingAttentionOutOfScope;
        builder.tablesUnknown = tablesUnknown;
        builder.tablesWarning = tablesWarning;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code delete_files_total} property.
     *
     * @return the value, never null
     */
    public Long deleteFilesTotal() {
        return Utils.required(deleteFilesTotal, "delete_files_total");
    }

    /**
     * The {@code last_scan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<IcebergHealthScan> lastScan() {
        return lastScan.asOptional();
    }

    /**
     * The {@code newest_measured_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> newestMeasuredAt() {
        return newestMeasuredAt.asOptional();
    }

    /**
     * Oldest measurement in the set: how far behind the whole picture is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> oldestMeasuredAt() {
        return oldestMeasuredAt.asOptional();
    }

    /**
     * Data files compaction could plausibly remove, summed over tables that need it.
     *
     * @return the value, never null
     */
    public Long reclaimableFiles() {
        return Utils.required(reclaimableFiles, "reclaimable_files");
    }

    /**
     * Small data files across the catalog — the raw size of the compaction backlog.
     *
     * @return the value, never null
     */
    public Long smallFilesTotal() {
        return Utils.required(smallFilesTotal, "small_files_total");
    }

    /**
     * The {@code tables_critical} property.
     *
     * @return the value, never null
     */
    public Long tablesCritical() {
        return Utils.required(tablesCritical, "tables_critical");
    }

    /**
     * The {@code tables_healthy} property.
     *
     * @return the value, never null
     */
    public Long tablesHealthy() {
        return Utils.required(tablesHealthy, "tables_healthy");
    }

    /**
     * The {@code tables_measured} property.
     *
     * @return the value, never null
     */
    public Long tablesMeasured() {
        return Utils.required(tablesMeasured, "tables_measured");
    }

    /**
     * Tables that need attention and that the maintenance schedule does not cover — work the
     * nightly run will never do, however green it looks.
     *
     * @return the value, never null
     */
    public Long tablesNeedingAttentionOutOfScope() {
        return Utils.required(
                tablesNeedingAttentionOutOfScope, "tables_needing_attention_out_of_scope");
    }

    /**
     * The {@code tables_unknown} property.
     *
     * @return the value, never null
     */
    public Long tablesUnknown() {
        return Utils.required(tablesUnknown, "tables_unknown");
    }

    /**
     * The {@code tables_warning} property.
     *
     * @return the value, never null
     */
    public Long tablesWarning() {
        return Utils.required(tablesWarning, "tables_warning");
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
        IcebergHealthSummary that = (IcebergHealthSummary) o;
        return Objects.equals(deleteFilesTotal, that.deleteFilesTotal)
                && Objects.equals(lastScan, that.lastScan)
                && Objects.equals(newestMeasuredAt, that.newestMeasuredAt)
                && Objects.equals(oldestMeasuredAt, that.oldestMeasuredAt)
                && Objects.equals(reclaimableFiles, that.reclaimableFiles)
                && Objects.equals(smallFilesTotal, that.smallFilesTotal)
                && Objects.equals(tablesCritical, that.tablesCritical)
                && Objects.equals(tablesHealthy, that.tablesHealthy)
                && Objects.equals(tablesMeasured, that.tablesMeasured)
                && Objects.equals(
                        tablesNeedingAttentionOutOfScope, that.tablesNeedingAttentionOutOfScope)
                && Objects.equals(tablesUnknown, that.tablesUnknown)
                && Objects.equals(tablesWarning, that.tablesWarning)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                deleteFilesTotal,
                lastScan,
                newestMeasuredAt,
                oldestMeasuredAt,
                reclaimableFiles,
                smallFilesTotal,
                tablesCritical,
                tablesHealthy,
                tablesMeasured,
                tablesNeedingAttentionOutOfScope,
                tablesUnknown,
                tablesWarning,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergHealthSummary{"
                + "deleteFilesTotal="
                + deleteFilesTotal
                + ", lastScan="
                + lastScan
                + ", newestMeasuredAt="
                + newestMeasuredAt
                + ", oldestMeasuredAt="
                + oldestMeasuredAt
                + ", reclaimableFiles="
                + reclaimableFiles
                + ", smallFilesTotal="
                + smallFilesTotal
                + ", tablesCritical="
                + tablesCritical
                + ", tablesHealthy="
                + tablesHealthy
                + ", tablesMeasured="
                + tablesMeasured
                + ", tablesNeedingAttentionOutOfScope="
                + tablesNeedingAttentionOutOfScope
                + ", tablesUnknown="
                + tablesUnknown
                + ", tablesWarning="
                + tablesWarning
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergHealthSummary}. */
    public static final class Builder {
        private Long deleteFilesTotal;
        private JsonField<IcebergHealthScan> lastScan = JsonField.missing();
        private JsonField<OffsetDateTime> newestMeasuredAt = JsonField.missing();
        private JsonField<OffsetDateTime> oldestMeasuredAt = JsonField.missing();
        private Long reclaimableFiles;
        private Long smallFilesTotal;
        private Long tablesCritical;
        private Long tablesHealthy;
        private Long tablesMeasured;
        private Long tablesNeedingAttentionOutOfScope;
        private Long tablesUnknown;
        private Long tablesWarning;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code delete_files_total} property.
         *
         * @param deleteFilesTotal the value
         * @return this builder
         */
        public Builder deleteFilesTotal(Long deleteFilesTotal) {
            this.deleteFilesTotal = deleteFilesTotal;
            return this;
        }

        /**
         * The {@code last_scan} property.
         *
         * @param lastScan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastScan(IcebergHealthScan lastScan) {
            this.lastScan = JsonField.ofNullable(lastScan);
            return this;
        }

        /**
         * The {@code newest_measured_at} property.
         *
         * @param newestMeasuredAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder newestMeasuredAt(OffsetDateTime newestMeasuredAt) {
            this.newestMeasuredAt = JsonField.ofNullable(newestMeasuredAt);
            return this;
        }

        /**
         * Oldest measurement in the set: how far behind the whole picture is.
         *
         * @param oldestMeasuredAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder oldestMeasuredAt(OffsetDateTime oldestMeasuredAt) {
            this.oldestMeasuredAt = JsonField.ofNullable(oldestMeasuredAt);
            return this;
        }

        /**
         * Data files compaction could plausibly remove, summed over tables that need it.
         *
         * @param reclaimableFiles the value
         * @return this builder
         */
        public Builder reclaimableFiles(Long reclaimableFiles) {
            this.reclaimableFiles = reclaimableFiles;
            return this;
        }

        /**
         * Small data files across the catalog — the raw size of the compaction backlog.
         *
         * @param smallFilesTotal the value
         * @return this builder
         */
        public Builder smallFilesTotal(Long smallFilesTotal) {
            this.smallFilesTotal = smallFilesTotal;
            return this;
        }

        /**
         * The {@code tables_critical} property.
         *
         * @param tablesCritical the value
         * @return this builder
         */
        public Builder tablesCritical(Long tablesCritical) {
            this.tablesCritical = tablesCritical;
            return this;
        }

        /**
         * The {@code tables_healthy} property.
         *
         * @param tablesHealthy the value
         * @return this builder
         */
        public Builder tablesHealthy(Long tablesHealthy) {
            this.tablesHealthy = tablesHealthy;
            return this;
        }

        /**
         * The {@code tables_measured} property.
         *
         * @param tablesMeasured the value
         * @return this builder
         */
        public Builder tablesMeasured(Long tablesMeasured) {
            this.tablesMeasured = tablesMeasured;
            return this;
        }

        /**
         * Tables that need attention and that the maintenance schedule does not cover — work the
         * nightly run will never do, however green it looks.
         *
         * @param tablesNeedingAttentionOutOfScope the value
         * @return this builder
         */
        public Builder tablesNeedingAttentionOutOfScope(Long tablesNeedingAttentionOutOfScope) {
            this.tablesNeedingAttentionOutOfScope = tablesNeedingAttentionOutOfScope;
            return this;
        }

        /**
         * The {@code tables_unknown} property.
         *
         * @param tablesUnknown the value
         * @return this builder
         */
        public Builder tablesUnknown(Long tablesUnknown) {
            this.tablesUnknown = tablesUnknown;
            return this;
        }

        /**
         * The {@code tables_warning} property.
         *
         * @param tablesWarning the value
         * @return this builder
         */
        public Builder tablesWarning(Long tablesWarning) {
            this.tablesWarning = tablesWarning;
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
         * The {@code IcebergHealthSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergHealthSummary build() {
            Utils.checkRequired(deleteFilesTotal, "delete_files_total");
            Utils.checkRequired(reclaimableFiles, "reclaimable_files");
            Utils.checkRequired(smallFilesTotal, "small_files_total");
            Utils.checkRequired(tablesCritical, "tables_critical");
            Utils.checkRequired(tablesHealthy, "tables_healthy");
            Utils.checkRequired(tablesMeasured, "tables_measured");
            Utils.checkRequired(
                    tablesNeedingAttentionOutOfScope, "tables_needing_attention_out_of_scope");
            Utils.checkRequired(tablesUnknown, "tables_unknown");
            Utils.checkRequired(tablesWarning, "tables_warning");
            return new IcebergHealthSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergHealthSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergHealthSummary fromJson(String json) {
        return Utils.parse(json, IcebergHealthSummary.class);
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
