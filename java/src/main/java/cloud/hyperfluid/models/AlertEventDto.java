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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AlertEventDto {
    @JsonProperty("fired_at")
    private OffsetDateTime firedAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_notified_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastNotifiedAt = JsonField.missing();

    @JsonProperty("resolved_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> resolvedAt = JsonField.missing();

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("resource_name")
    private String resourceName;

    @JsonProperty("severity")
    private String severity;

    @JsonProperty("signal")
    private String signal;

    @JsonProperty("status")
    private String status;

    @JsonProperty("value_pct")
    private Double valuePct;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AlertEventDto() {}

    private AlertEventDto(Builder builder) {
        this.firedAt = builder.firedAt;
        this.id = builder.id;
        this.lastNotifiedAt = builder.lastNotifiedAt;
        this.resolvedAt = builder.resolvedAt;
        this.resourceId = builder.resourceId;
        this.resourceName = builder.resourceName;
        this.severity = builder.severity;
        this.signal = builder.signal;
        this.status = builder.status;
        this.valuePct = builder.valuePct;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AlertEventDto}.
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
        builder.firedAt = firedAt;
        builder.id = id;
        builder.lastNotifiedAt = lastNotifiedAt;
        builder.resolvedAt = resolvedAt;
        builder.resourceId = resourceId;
        builder.resourceName = resourceName;
        builder.severity = severity;
        builder.signal = signal;
        builder.status = status;
        builder.valuePct = valuePct;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code fired_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firedAt() {
        return Utils.required(firedAt, "fired_at");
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
     * The {@code last_notified_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastNotifiedAt() {
        return lastNotifiedAt.asOptional();
    }

    /**
     * The {@code resolved_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> resolvedAt() {
        return resolvedAt.asOptional();
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code resource_name} property.
     *
     * @return the value, never null
     */
    public String resourceName() {
        return Utils.required(resourceName, "resource_name");
    }

    /**
     * The {@code severity} property.
     *
     * @return the value, never null
     */
    public String severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The {@code signal} property.
     *
     * @return the value, never null
     */
    public String signal() {
        return Utils.required(signal, "signal");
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
     * The {@code value_pct} property.
     *
     * @return the value, never null
     */
    public Double valuePct() {
        return Utils.required(valuePct, "value_pct");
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
        AlertEventDto that = (AlertEventDto) o;
        return Objects.equals(firedAt, that.firedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(lastNotifiedAt, that.lastNotifiedAt)
                && Objects.equals(resolvedAt, that.resolvedAt)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(severity, that.severity)
                && Objects.equals(signal, that.signal)
                && Objects.equals(status, that.status)
                && Objects.equals(valuePct, that.valuePct)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                firedAt,
                id,
                lastNotifiedAt,
                resolvedAt,
                resourceId,
                resourceName,
                severity,
                signal,
                status,
                valuePct,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AlertEventDto{"
                + "firedAt="
                + firedAt
                + ", id="
                + id
                + ", lastNotifiedAt="
                + lastNotifiedAt
                + ", resolvedAt="
                + resolvedAt
                + ", resourceId="
                + resourceId
                + ", resourceName="
                + resourceName
                + ", severity="
                + severity
                + ", signal="
                + signal
                + ", status="
                + status
                + ", valuePct="
                + valuePct
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AlertEventDto}. */
    public static final class Builder {
        private OffsetDateTime firedAt;
        private UUID id;
        private JsonField<OffsetDateTime> lastNotifiedAt = JsonField.missing();
        private JsonField<OffsetDateTime> resolvedAt = JsonField.missing();
        private String resourceId;
        private String resourceName;
        private String severity;
        private String signal;
        private String status;
        private Double valuePct;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code fired_at} property.
         *
         * @param firedAt the value
         * @return this builder
         */
        public Builder firedAt(OffsetDateTime firedAt) {
            this.firedAt = firedAt;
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
         * The {@code last_notified_at} property.
         *
         * @param lastNotifiedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastNotifiedAt(OffsetDateTime lastNotifiedAt) {
            this.lastNotifiedAt = JsonField.ofNullable(lastNotifiedAt);
            return this;
        }

        /**
         * The {@code resolved_at} property.
         *
         * @param resolvedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolvedAt(OffsetDateTime resolvedAt) {
            this.resolvedAt = JsonField.ofNullable(resolvedAt);
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code resource_name} property.
         *
         * @param resourceName the value
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }

        /**
         * The {@code severity} property.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(String severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The {@code signal} property.
         *
         * @param signal the value
         * @return this builder
         */
        public Builder signal(String signal) {
            this.signal = signal;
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
         * The {@code value_pct} property.
         *
         * @param valuePct the value
         * @return this builder
         */
        public Builder valuePct(Double valuePct) {
            this.valuePct = valuePct;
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
         * The {@code AlertEventDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AlertEventDto build() {
            Utils.checkRequired(firedAt, "fired_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(resourceName, "resource_name");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(signal, "signal");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(valuePct, "value_pct");
            return new AlertEventDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AlertEventDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AlertEventDto fromJson(String json) {
        return Utils.parse(json, AlertEventDto.class);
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
