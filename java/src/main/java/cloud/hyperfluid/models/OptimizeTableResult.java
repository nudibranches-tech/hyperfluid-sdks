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
 * What one table looked like before and after its operations ran.
 *
 * <p>Trino's <code>ALTER TABLE … EXECUTE optimize</code> reports nothing about what it did, so
 * these are measured by the runner from the table's own <code>$files</code> and <code>$snapshots
 * </code> metadata tables on either side of the operations. <code>None</code> means the measurement
 * itself failed — never zero, which would read as "nothing to reclaim".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OptimizeTableResult {
    @JsonProperty("bytes_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesAfter = JsonField.missing();

    @JsonProperty("bytes_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesBefore = JsonField.missing();

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("files_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> filesAfter = JsonField.missing();

    @JsonProperty("files_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> filesBefore = JsonField.missing();

    @JsonProperty("layout")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> layout = JsonField.missing();

    @JsonProperty("operations")
    private List<OptimizeOperationResult> operations;

    @JsonProperty("skip_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> skipReason = JsonField.missing();

    @JsonProperty("snapshot_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> snapshotId = JsonField.missing();

    @JsonProperty("snapshots_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> snapshotsAfter = JsonField.missing();

    @JsonProperty("snapshots_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> snapshotsBefore = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("table")
    private String table;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OptimizeTableResult() {}

    private OptimizeTableResult(Builder builder) {
        this.bytesAfter = builder.bytesAfter;
        this.bytesBefore = builder.bytesBefore;
        this.durationMs = builder.durationMs;
        this.filesAfter = builder.filesAfter;
        this.filesBefore = builder.filesBefore;
        this.layout = builder.layout.map(Utils::copyMap);
        this.operations = Utils.copyList(builder.operations);
        this.skipReason = builder.skipReason;
        this.snapshotId = builder.snapshotId;
        this.snapshotsAfter = builder.snapshotsAfter;
        this.snapshotsBefore = builder.snapshotsBefore;
        this.status = builder.status;
        this.table = builder.table;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OptimizeTableResult}.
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
        builder.bytesAfter = bytesAfter;
        builder.bytesBefore = bytesBefore;
        builder.durationMs = durationMs;
        builder.filesAfter = filesAfter;
        builder.filesBefore = filesBefore;
        builder.layout = layout.map(Utils::mutableMap);
        builder.operations = Utils.mutableList(operations);
        builder.skipReason = skipReason;
        builder.snapshotId = snapshotId;
        builder.snapshotsAfter = snapshotsAfter;
        builder.snapshotsBefore = snapshotsBefore;
        builder.status = status;
        builder.table = table;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bytes_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesAfter() {
        return bytesAfter.asOptional();
    }

    /**
     * The {@code bytes_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesBefore() {
        return bytesBefore.asOptional();
    }

    /**
     * The {@code duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * The {@code files_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> filesAfter() {
        return filesAfter.asOptional();
    }

    /**
     * The {@code files_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> filesBefore() {
        return filesBefore.asOptional();
    }

    /**
     * The table's full physical layout as the run LEFT it, which is what the health store is graded
     * on. Absent for a skipped table (nothing was measured) and for a report from a runner that
     * predates the field, so an older image degrades to "health is not refreshed by runs" rather
     * than to a wall of blank measurements.
     *
     * <p>Opaque in the OpenAPI on purpose: it is transport from the runner into the health store,
     * and nothing in the console reads it off a run. The typed shape the UI does read is <code>
     * IcebergTableHealth</code>, from the health routes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> layout() {
        return layout.asOptional();
    }

    /**
     * The {@code operations} property.
     *
     * @return the value, never null
     */
    public List<OptimizeOperationResult> operations() {
        return Utils.required(operations, "operations");
    }

    /**
     * Why the table was skipped (unchanged since last run, out of time budget, excluded by
     * pattern).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> skipReason() {
        return skipReason.asOptional();
    }

    /**
     * Snapshot id current at the end of the table's run — the value the next run compares against
     * when <code>skip_unchanged</code> is on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> snapshotId() {
        return snapshotId.asOptional();
    }

    /**
     * The {@code snapshots_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> snapshotsAfter() {
        return snapshotsAfter.asOptional();
    }

    /**
     * The {@code snapshots_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> snapshotsBefore() {
        return snapshotsBefore.asOptional();
    }

    /**
     * <code>pending</code> (in scope, not started), <code>running</code> (in flight), <code>ok
     * </code>, <code>failed</code> or <code>skipped</code>.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code table} property.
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
        OptimizeTableResult that = (OptimizeTableResult) o;
        return Objects.equals(bytesAfter, that.bytesAfter)
                && Objects.equals(bytesBefore, that.bytesBefore)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(filesAfter, that.filesAfter)
                && Objects.equals(filesBefore, that.filesBefore)
                && Objects.equals(layout, that.layout)
                && Objects.equals(operations, that.operations)
                && Objects.equals(skipReason, that.skipReason)
                && Objects.equals(snapshotId, that.snapshotId)
                && Objects.equals(snapshotsAfter, that.snapshotsAfter)
                && Objects.equals(snapshotsBefore, that.snapshotsBefore)
                && Objects.equals(status, that.status)
                && Objects.equals(table, that.table)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bytesAfter,
                bytesBefore,
                durationMs,
                filesAfter,
                filesBefore,
                layout,
                operations,
                skipReason,
                snapshotId,
                snapshotsAfter,
                snapshotsBefore,
                status,
                table,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OptimizeTableResult{"
                + "bytesAfter="
                + bytesAfter
                + ", bytesBefore="
                + bytesBefore
                + ", durationMs="
                + durationMs
                + ", filesAfter="
                + filesAfter
                + ", filesBefore="
                + filesBefore
                + ", layout="
                + layout
                + ", operations="
                + operations
                + ", skipReason="
                + skipReason
                + ", snapshotId="
                + snapshotId
                + ", snapshotsAfter="
                + snapshotsAfter
                + ", snapshotsBefore="
                + snapshotsBefore
                + ", status="
                + status
                + ", table="
                + table
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OptimizeTableResult}. */
    public static final class Builder {
        private JsonField<Long> bytesAfter = JsonField.missing();
        private JsonField<Long> bytesBefore = JsonField.missing();
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<Long> filesAfter = JsonField.missing();
        private JsonField<Long> filesBefore = JsonField.missing();
        private JsonField<Map<String, Object>> layout = JsonField.missing();
        private List<OptimizeOperationResult> operations;
        private JsonField<String> skipReason = JsonField.missing();
        private JsonField<String> snapshotId = JsonField.missing();
        private JsonField<Long> snapshotsAfter = JsonField.missing();
        private JsonField<Long> snapshotsBefore = JsonField.missing();
        private String status;
        private String table;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bytes_after} property.
         *
         * @param bytesAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesAfter(Long bytesAfter) {
            this.bytesAfter = JsonField.ofNullable(bytesAfter);
            return this;
        }

        /**
         * The {@code bytes_before} property.
         *
         * @param bytesBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesBefore(Long bytesBefore) {
            this.bytesBefore = JsonField.ofNullable(bytesBefore);
            return this;
        }

        /**
         * The {@code duration_ms} property.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * The {@code files_after} property.
         *
         * @param filesAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filesAfter(Long filesAfter) {
            this.filesAfter = JsonField.ofNullable(filesAfter);
            return this;
        }

        /**
         * The {@code files_before} property.
         *
         * @param filesBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filesBefore(Long filesBefore) {
            this.filesBefore = JsonField.ofNullable(filesBefore);
            return this;
        }

        /**
         * The table's full physical layout as the run LEFT it, which is what the health store is
         * graded on. Absent for a skipped table (nothing was measured) and for a report from a
         * runner that predates the field, so an older image degrades to "health is not refreshed by
         * runs" rather than to a wall of blank measurements.
         *
         * <p>Opaque in the OpenAPI on purpose: it is transport from the runner into the health
         * store, and nothing in the console reads it off a run. The typed shape the UI does read is
         * <code>IcebergTableHealth</code>, from the health routes.
         *
         * @param layout the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder layout(Map<String, Object> layout) {
            this.layout = JsonField.ofNullable(Utils.mutableMap(layout));
            return this;
        }

        /**
         * Puts an entry in {@code layout}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putLayoutItem(String key, Object item) {
            Map<String, Object> items = this.layout.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.layout = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code operations} property.
         *
         * @param operations the value
         * @return this builder
         */
        public Builder operations(List<OptimizeOperationResult> operations) {
            this.operations = Utils.mutableList(operations);
            return this;
        }

        /**
         * Adds an item to {@code operations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOperationsItem(OptimizeOperationResult item) {
            if (this.operations == null) {
                this.operations = new ArrayList<>();
            }
            this.operations.add(item);
            return this;
        }

        /**
         * Why the table was skipped (unchanged since last run, out of time budget, excluded by
         * pattern).
         *
         * @param skipReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder skipReason(String skipReason) {
            this.skipReason = JsonField.ofNullable(skipReason);
            return this;
        }

        /**
         * Snapshot id current at the end of the table's run — the value the next run compares
         * against when <code>skip_unchanged</code> is on.
         *
         * @param snapshotId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = JsonField.ofNullable(snapshotId);
            return this;
        }

        /**
         * The {@code snapshots_after} property.
         *
         * @param snapshotsAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder snapshotsAfter(Long snapshotsAfter) {
            this.snapshotsAfter = JsonField.ofNullable(snapshotsAfter);
            return this;
        }

        /**
         * The {@code snapshots_before} property.
         *
         * @param snapshotsBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder snapshotsBefore(Long snapshotsBefore) {
            this.snapshotsBefore = JsonField.ofNullable(snapshotsBefore);
            return this;
        }

        /**
         * <code>pending</code> (in scope, not started), <code>running</code> (in flight), <code>ok
         * </code>, <code>failed</code> or <code>skipped</code>.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code table} property.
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
         * The {@code OptimizeTableResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OptimizeTableResult build() {
            Utils.checkRequired(operations, "operations");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(table, "table");
            return new OptimizeTableResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code OptimizeTableResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OptimizeTableResult fromJson(String json) {
        return Utils.parse(json, OptimizeTableResult.class);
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
