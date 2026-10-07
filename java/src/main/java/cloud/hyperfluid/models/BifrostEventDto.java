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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BifrostEventDto {
    @JsonProperty("bytes_scanned")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesScanned = JsonField.missing();

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDockId = JsonField.missing();

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("error_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorType = JsonField.missing();

    @JsonProperty("principal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalId = JsonField.missing();

    @JsonProperty("principal_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalName = JsonField.missing();

    @JsonProperty("principal_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalType = JsonField.missing();

    @JsonProperty("protocol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> protocol = JsonField.missing();

    @JsonProperty("query_fingerprint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryFingerprint = JsonField.missing();

    @JsonProperty("query_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryId = JsonField.missing();

    @JsonProperty("rows_returned")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> rowsReturned = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> status = JsonField.missing();

    @JsonProperty("table")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> table = JsonField.missing();

    @JsonProperty("ts")
    private String ts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostEventDto() {}

    private BifrostEventDto(Builder builder) {
        this.bytesScanned = builder.bytesScanned;
        this.dataDockId = builder.dataDockId;
        this.durationMs = builder.durationMs;
        this.errorType = builder.errorType;
        this.principalId = builder.principalId;
        this.principalName = builder.principalName;
        this.principalType = builder.principalType;
        this.protocol = builder.protocol;
        this.queryFingerprint = builder.queryFingerprint;
        this.queryId = builder.queryId;
        this.rowsReturned = builder.rowsReturned;
        this.status = builder.status;
        this.table = builder.table;
        this.ts = builder.ts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostEventDto}.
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
        builder.bytesScanned = bytesScanned;
        builder.dataDockId = dataDockId;
        builder.durationMs = durationMs;
        builder.errorType = errorType;
        builder.principalId = principalId;
        builder.principalName = principalName;
        builder.principalType = principalType;
        builder.protocol = protocol;
        builder.queryFingerprint = queryFingerprint;
        builder.queryId = queryId;
        builder.rowsReturned = rowsReturned;
        builder.status = status;
        builder.table = table;
        builder.ts = ts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bytes_scanned} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesScanned() {
        return bytesScanned.asOptional();
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> dataDockId() {
        return dataDockId.asOptional();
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
     * The {@code error_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorType() {
        return errorType.asOptional();
    }

    /**
     * The {@code principal_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalId() {
        return principalId.asOptional();
    }

    /**
     * The {@code principal_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalName() {
        return principalName.asOptional();
    }

    /**
     * The {@code principal_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalType() {
        return principalType.asOptional();
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> protocol() {
        return protocol.asOptional();
    }

    /**
     * The {@code query_fingerprint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryFingerprint() {
        return queryFingerprint.asOptional();
    }

    /**
     * The {@code query_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryId() {
        return queryId.asOptional();
    }

    /**
     * The {@code rows_returned} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> rowsReturned() {
        return rowsReturned.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> status() {
        return status.asOptional();
    }

    /**
     * The {@code table} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> table() {
        return table.asOptional();
    }

    /**
     * RFC3339 timestamp.
     *
     * @return the value, never null
     */
    public String ts() {
        return Utils.required(ts, "ts");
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
        BifrostEventDto that = (BifrostEventDto) o;
        return Objects.equals(bytesScanned, that.bytesScanned)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(errorType, that.errorType)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalName, that.principalName)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(queryFingerprint, that.queryFingerprint)
                && Objects.equals(queryId, that.queryId)
                && Objects.equals(rowsReturned, that.rowsReturned)
                && Objects.equals(status, that.status)
                && Objects.equals(table, that.table)
                && Objects.equals(ts, that.ts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bytesScanned,
                dataDockId,
                durationMs,
                errorType,
                principalId,
                principalName,
                principalType,
                protocol,
                queryFingerprint,
                queryId,
                rowsReturned,
                status,
                table,
                ts,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostEventDto{"
                + "bytesScanned="
                + bytesScanned
                + ", dataDockId="
                + dataDockId
                + ", durationMs="
                + durationMs
                + ", errorType="
                + errorType
                + ", principalId="
                + principalId
                + ", principalName="
                + principalName
                + ", principalType="
                + principalType
                + ", protocol="
                + protocol
                + ", queryFingerprint="
                + queryFingerprint
                + ", queryId="
                + queryId
                + ", rowsReturned="
                + rowsReturned
                + ", status="
                + status
                + ", table="
                + table
                + ", ts="
                + ts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostEventDto}. */
    public static final class Builder {
        private JsonField<Long> bytesScanned = JsonField.missing();
        private JsonField<UUID> dataDockId = JsonField.missing();
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<String> errorType = JsonField.missing();
        private JsonField<String> principalId = JsonField.missing();
        private JsonField<String> principalName = JsonField.missing();
        private JsonField<String> principalType = JsonField.missing();
        private JsonField<String> protocol = JsonField.missing();
        private JsonField<String> queryFingerprint = JsonField.missing();
        private JsonField<String> queryId = JsonField.missing();
        private JsonField<Long> rowsReturned = JsonField.missing();
        private JsonField<String> status = JsonField.missing();
        private JsonField<String> table = JsonField.missing();
        private String ts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bytes_scanned} property.
         *
         * @param bytesScanned the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesScanned(Long bytesScanned) {
            this.bytesScanned = JsonField.ofNullable(bytesScanned);
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = JsonField.ofNullable(dataDockId);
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
         * The {@code error_type} property.
         *
         * @param errorType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorType(String errorType) {
            this.errorType = JsonField.ofNullable(errorType);
            return this;
        }

        /**
         * The {@code principal_id} property.
         *
         * @param principalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalId(String principalId) {
            this.principalId = JsonField.ofNullable(principalId);
            return this;
        }

        /**
         * The {@code principal_name} property.
         *
         * @param principalName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalName(String principalName) {
            this.principalName = JsonField.ofNullable(principalName);
            return this;
        }

        /**
         * The {@code principal_type} property.
         *
         * @param principalType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = JsonField.ofNullable(principalType);
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder protocol(String protocol) {
            this.protocol = JsonField.ofNullable(protocol);
            return this;
        }

        /**
         * The {@code query_fingerprint} property.
         *
         * @param queryFingerprint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryFingerprint(String queryFingerprint) {
            this.queryFingerprint = JsonField.ofNullable(queryFingerprint);
            return this;
        }

        /**
         * The {@code query_id} property.
         *
         * @param queryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryId(String queryId) {
            this.queryId = JsonField.ofNullable(queryId);
            return this;
        }

        /**
         * The {@code rows_returned} property.
         *
         * @param rowsReturned the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rowsReturned(Long rowsReturned) {
            this.rowsReturned = JsonField.ofNullable(rowsReturned);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(String status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * The {@code table} property.
         *
         * @param table the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder table(String table) {
            this.table = JsonField.ofNullable(table);
            return this;
        }

        /**
         * RFC3339 timestamp.
         *
         * @param ts the value
         * @return this builder
         */
        public Builder ts(String ts) {
            this.ts = ts;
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
         * The {@code BifrostEventDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostEventDto build() {
            Utils.checkRequired(ts, "ts");
            return new BifrostEventDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostEventDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostEventDto fromJson(String json) {
        return Utils.parse(json, BifrostEventDto.class);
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
