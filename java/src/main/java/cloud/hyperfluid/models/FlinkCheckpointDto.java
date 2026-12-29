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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkCheckpointDto {
    @JsonProperty("end_to_end_duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> endToEndDurationMs = JsonField.missing();

    @JsonProperty("external_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalPath = JsonField.missing();

    @JsonProperty("id")
    private Long id;

    @JsonProperty("is_savepoint")
    private Boolean isSavepoint;

    @JsonProperty("latest_ack_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> latestAckTime = JsonField.missing();

    @JsonProperty("state_size_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> stateSizeBytes = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("trigger_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> triggerTime = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkCheckpointDto() {}

    private FlinkCheckpointDto(Builder builder) {
        this.endToEndDurationMs = builder.endToEndDurationMs;
        this.externalPath = builder.externalPath;
        this.id = builder.id;
        this.isSavepoint = builder.isSavepoint;
        this.latestAckTime = builder.latestAckTime;
        this.stateSizeBytes = builder.stateSizeBytes;
        this.status = builder.status;
        this.triggerTime = builder.triggerTime;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkCheckpointDto}.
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
        builder.endToEndDurationMs = endToEndDurationMs;
        builder.externalPath = externalPath;
        builder.id = id;
        builder.isSavepoint = isSavepoint;
        builder.latestAckTime = latestAckTime;
        builder.stateSizeBytes = stateSizeBytes;
        builder.status = status;
        builder.triggerTime = triggerTime;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code end_to_end_duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> endToEndDurationMs() {
        return endToEndDurationMs.asOptional();
    }

    /**
     * The {@code external_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalPath() {
        return externalPath.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public Long id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code is_savepoint} property.
     *
     * @return the value, never null
     */
    public Boolean isSavepoint() {
        return Utils.required(isSavepoint, "is_savepoint");
    }

    /**
     * The {@code latest_ack_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> latestAckTime() {
        return latestAckTime.asOptional();
    }

    /**
     * The {@code state_size_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> stateSizeBytes() {
        return stateSizeBytes.asOptional();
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
     * The {@code trigger_time} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> triggerTime() {
        return triggerTime.asOptional();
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
        FlinkCheckpointDto that = (FlinkCheckpointDto) o;
        return Objects.equals(endToEndDurationMs, that.endToEndDurationMs)
                && Objects.equals(externalPath, that.externalPath)
                && Objects.equals(id, that.id)
                && Objects.equals(isSavepoint, that.isSavepoint)
                && Objects.equals(latestAckTime, that.latestAckTime)
                && Objects.equals(stateSizeBytes, that.stateSizeBytes)
                && Objects.equals(status, that.status)
                && Objects.equals(triggerTime, that.triggerTime)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                endToEndDurationMs,
                externalPath,
                id,
                isSavepoint,
                latestAckTime,
                stateSizeBytes,
                status,
                triggerTime,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkCheckpointDto{"
                + "endToEndDurationMs="
                + endToEndDurationMs
                + ", externalPath="
                + externalPath
                + ", id="
                + id
                + ", isSavepoint="
                + isSavepoint
                + ", latestAckTime="
                + latestAckTime
                + ", stateSizeBytes="
                + stateSizeBytes
                + ", status="
                + status
                + ", triggerTime="
                + triggerTime
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkCheckpointDto}. */
    public static final class Builder {
        private JsonField<Long> endToEndDurationMs = JsonField.missing();
        private JsonField<String> externalPath = JsonField.missing();
        private Long id;
        private Boolean isSavepoint;
        private JsonField<OffsetDateTime> latestAckTime = JsonField.missing();
        private JsonField<Long> stateSizeBytes = JsonField.missing();
        private String status;
        private JsonField<OffsetDateTime> triggerTime = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code end_to_end_duration_ms} property.
         *
         * @param endToEndDurationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endToEndDurationMs(Long endToEndDurationMs) {
            this.endToEndDurationMs = JsonField.ofNullable(endToEndDurationMs);
            return this;
        }

        /**
         * The {@code external_path} property.
         *
         * @param externalPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalPath(String externalPath) {
            this.externalPath = JsonField.ofNullable(externalPath);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code is_savepoint} property.
         *
         * @param isSavepoint the value
         * @return this builder
         */
        public Builder isSavepoint(Boolean isSavepoint) {
            this.isSavepoint = isSavepoint;
            return this;
        }

        /**
         * The {@code latest_ack_time} property.
         *
         * @param latestAckTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latestAckTime(OffsetDateTime latestAckTime) {
            this.latestAckTime = JsonField.ofNullable(latestAckTime);
            return this;
        }

        /**
         * The {@code state_size_bytes} property.
         *
         * @param stateSizeBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stateSizeBytes(Long stateSizeBytes) {
            this.stateSizeBytes = JsonField.ofNullable(stateSizeBytes);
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
         * The {@code trigger_time} property.
         *
         * @param triggerTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triggerTime(OffsetDateTime triggerTime) {
            this.triggerTime = JsonField.ofNullable(triggerTime);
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
         * The {@code FlinkCheckpointDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkCheckpointDto build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isSavepoint, "is_savepoint");
            Utils.checkRequired(status, "status");
            return new FlinkCheckpointDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkCheckpointDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkCheckpointDto fromJson(String json) {
        return Utils.parse(json, FlinkCheckpointDto.class);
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
