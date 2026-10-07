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
import java.util.UUID;

/**
 * One sweep of a catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergHealthScan {
    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completedAt = JsonField.missing();

    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("started_at")
    private OffsetDateTime startedAt;

    @JsonProperty("status")
    private String status;

    @JsonProperty("tables_failed")
    private Integer tablesFailed;

    @JsonProperty("tables_scanned")
    private Integer tablesScanned;

    @JsonProperty("tables_total")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesTotal = JsonField.missing();

    @JsonProperty("triggered_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> triggeredBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergHealthScan() {}

    private IcebergHealthScan(Builder builder) {
        this.completedAt = builder.completedAt;
        this.dataContainerId = builder.dataContainerId;
        this.error = builder.error;
        this.id = builder.id;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.tablesFailed = builder.tablesFailed;
        this.tablesScanned = builder.tablesScanned;
        this.tablesTotal = builder.tablesTotal;
        this.triggeredBy = builder.triggeredBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergHealthScan}.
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
        builder.completedAt = completedAt;
        builder.dataContainerId = dataContainerId;
        builder.error = error;
        builder.id = id;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.tablesFailed = tablesFailed;
        builder.tablesScanned = tablesScanned;
        builder.tablesTotal = tablesTotal;
        builder.triggeredBy = triggeredBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code completed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> completedAt() {
        return completedAt.asOptional();
    }

    /**
     * The {@code data_container_id} property.
     *
     * @return the value, never null
     */
    public UUID dataContainerId() {
        return Utils.required(dataContainerId, "data_container_id");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime startedAt() {
        return Utils.required(startedAt, "started_at");
    }

    /**
     * <code>running</code>, <code>Success</code>, <code>PartialFailure</code>, <code>Failed</code>
     * or <code>Aborted</code>.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code tables_failed} property.
     *
     * @return the value, never null
     */
    public Integer tablesFailed() {
        return Utils.required(tablesFailed, "tables_failed");
    }

    /**
     * The {@code tables_scanned} property.
     *
     * @return the value, never null
     */
    public Integer tablesScanned() {
        return Utils.required(tablesScanned, "tables_scanned");
    }

    /**
     * <code>None</code> until the sweep has finished listing the catalog.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesTotal() {
        return tablesTotal.asOptional();
    }

    /**
     * The {@code triggered_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> triggeredBy() {
        return triggeredBy.asOptional();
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
        IcebergHealthScan that = (IcebergHealthScan) o;
        return Objects.equals(completedAt, that.completedAt)
                && Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(error, that.error)
                && Objects.equals(id, that.id)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(tablesFailed, that.tablesFailed)
                && Objects.equals(tablesScanned, that.tablesScanned)
                && Objects.equals(tablesTotal, that.tablesTotal)
                && Objects.equals(triggeredBy, that.triggeredBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                completedAt,
                dataContainerId,
                error,
                id,
                startedAt,
                status,
                tablesFailed,
                tablesScanned,
                tablesTotal,
                triggeredBy,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergHealthScan{"
                + "completedAt="
                + completedAt
                + ", dataContainerId="
                + dataContainerId
                + ", error="
                + error
                + ", id="
                + id
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", tablesFailed="
                + tablesFailed
                + ", tablesScanned="
                + tablesScanned
                + ", tablesTotal="
                + tablesTotal
                + ", triggeredBy="
                + triggeredBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergHealthScan}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> completedAt = JsonField.missing();
        private UUID dataContainerId;
        private JsonField<String> error = JsonField.missing();
        private UUID id;
        private OffsetDateTime startedAt;
        private String status;
        private Integer tablesFailed;
        private Integer tablesScanned;
        private JsonField<Integer> tablesTotal = JsonField.missing();
        private JsonField<UUID> triggeredBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code completed_at} property.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
            return this;
        }

        /**
         * The {@code data_container_id} property.
         *
         * @param dataContainerId the value
         * @return this builder
         */
        public Builder dataContainerId(UUID dataContainerId) {
            this.dataContainerId = dataContainerId;
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * <code>running</code>, <code>Success</code>, <code>PartialFailure</code>, <code>Failed
         * </code> or <code>Aborted</code>.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code tables_failed} property.
         *
         * @param tablesFailed the value
         * @return this builder
         */
        public Builder tablesFailed(Integer tablesFailed) {
            this.tablesFailed = tablesFailed;
            return this;
        }

        /**
         * The {@code tables_scanned} property.
         *
         * @param tablesScanned the value
         * @return this builder
         */
        public Builder tablesScanned(Integer tablesScanned) {
            this.tablesScanned = tablesScanned;
            return this;
        }

        /**
         * <code>None</code> until the sweep has finished listing the catalog.
         *
         * @param tablesTotal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesTotal(Integer tablesTotal) {
            this.tablesTotal = JsonField.ofNullable(tablesTotal);
            return this;
        }

        /**
         * The {@code triggered_by} property.
         *
         * @param triggeredBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triggeredBy(UUID triggeredBy) {
            this.triggeredBy = JsonField.ofNullable(triggeredBy);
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
         * The {@code IcebergHealthScan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergHealthScan build() {
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(startedAt, "started_at");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(tablesFailed, "tables_failed");
            Utils.checkRequired(tablesScanned, "tables_scanned");
            return new IcebergHealthScan(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergHealthScan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergHealthScan fromJson(String json) {
        return Utils.parse(json, IcebergHealthScan.class);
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
