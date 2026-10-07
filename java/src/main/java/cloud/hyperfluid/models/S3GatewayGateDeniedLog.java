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

/**
 * A request the S3 gateway refused at its pre-policy gate. There is no principal to attribute it to
 * (an unsigned request, a forged or expired credential); the org is the gateway's own, stamped by
 * the operator, so the event reads as "an access attempt against this org's gateway".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class S3GatewayGateDeniedLog {
    @JsonProperty("access_key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> accessKeyId = JsonField.missing();

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("operation")
    private String operation;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("span_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> spanId = JsonField.missing();

    @JsonProperty("stage")
    private String stage;

    @JsonProperty("suppressed_since_last")
    private Long suppressedSinceLast;

    @JsonProperty("tenant")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tenant = JsonField.missing();

    @JsonProperty("trace_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> traceId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private S3GatewayGateDeniedLog() {}

    private S3GatewayGateDeniedLog(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.decisionId = builder.decisionId;
        this.operation = builder.operation;
        this.organizationId = builder.organizationId;
        this.reason = builder.reason;
        this.spanId = builder.spanId;
        this.stage = builder.stage;
        this.suppressedSinceLast = builder.suppressedSinceLast;
        this.tenant = builder.tenant;
        this.traceId = builder.traceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3GatewayGateDeniedLog}.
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
        builder.accessKeyId = accessKeyId;
        builder.decisionId = decisionId;
        builder.operation = operation;
        builder.organizationId = organizationId;
        builder.reason = reason;
        builder.spanId = spanId;
        builder.stage = stage;
        builder.suppressedSinceLast = suppressedSinceLast;
        builder.tenant = tenant;
        builder.traceId = traceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The access-key id presented, when one was (never the secret).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> accessKeyId() {
        return accessKeyId.asOptional();
    }

    /**
     * The {@code decision_id} property.
     *
     * @return the value, never null
     */
    public String decisionId() {
        return Utils.required(decisionId, "decision_id");
    }

    /**
     * The s3s operation the request resolved to, e.g. <code>ListObjectsV2</code>.
     *
     * @return the value, never null
     */
    public String operation() {
        return Utils.required(operation, "operation");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code span_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> spanId() {
        return spanId.asOptional();
    }

    /**
     * <code>anonymous</code> | <code>operation_not_enforced</code> | <code>identity_rejected</code>
     * | <code>tenant_not_routable</code>.
     *
     * @return the value, never null
     */
    public String stage() {
        return Utils.required(stage, "stage");
    }

    /**
     * Gate denials the gateway rate-limited away since the last one it recorded; non-zero means the
     * stream is sampled.
     *
     * @return the value, never null
     */
    public Long suppressedSinceLast() {
        return Utils.required(suppressedSinceLast, "suppressed_since_last");
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tenant() {
        return tenant.asOptional();
    }

    /**
     * The {@code trace_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> traceId() {
        return traceId.asOptional();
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
        S3GatewayGateDeniedLog that = (S3GatewayGateDeniedLog) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(operation, that.operation)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(stage, that.stage)
                && Objects.equals(suppressedSinceLast, that.suppressedSinceLast)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeyId,
                decisionId,
                operation,
                organizationId,
                reason,
                spanId,
                stage,
                suppressedSinceLast,
                tenant,
                traceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3GatewayGateDeniedLog{"
                + "accessKeyId="
                + accessKeyId
                + ", decisionId="
                + decisionId
                + ", operation="
                + operation
                + ", organizationId="
                + organizationId
                + ", reason="
                + reason
                + ", spanId="
                + spanId
                + ", stage="
                + stage
                + ", suppressedSinceLast="
                + suppressedSinceLast
                + ", tenant="
                + tenant
                + ", traceId="
                + traceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link S3GatewayGateDeniedLog}. */
    public static final class Builder {
        private JsonField<String> accessKeyId = JsonField.missing();
        private String decisionId;
        private String operation;
        private UUID organizationId;
        private String reason;
        private JsonField<String> spanId = JsonField.missing();
        private String stage;
        private Long suppressedSinceLast;
        private JsonField<String> tenant = JsonField.missing();
        private JsonField<String> traceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The access-key id presented, when one was (never the secret).
         *
         * @param accessKeyId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = JsonField.ofNullable(accessKeyId);
            return this;
        }

        /**
         * The {@code decision_id} property.
         *
         * @param decisionId the value
         * @return this builder
         */
        public Builder decisionId(String decisionId) {
            this.decisionId = decisionId;
            return this;
        }

        /**
         * The s3s operation the request resolved to, e.g. <code>ListObjectsV2</code>.
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = operation;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code span_id} property.
         *
         * @param spanId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spanId(String spanId) {
            this.spanId = JsonField.ofNullable(spanId);
            return this;
        }

        /**
         * <code>anonymous</code> | <code>operation_not_enforced</code> | <code>identity_rejected
         * </code> | <code>tenant_not_routable</code>.
         *
         * @param stage the value
         * @return this builder
         */
        public Builder stage(String stage) {
            this.stage = stage;
            return this;
        }

        /**
         * Gate denials the gateway rate-limited away since the last one it recorded; non-zero means
         * the stream is sampled.
         *
         * @param suppressedSinceLast the value
         * @return this builder
         */
        public Builder suppressedSinceLast(Long suppressedSinceLast) {
            this.suppressedSinceLast = suppressedSinceLast;
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tenant(String tenant) {
            this.tenant = JsonField.ofNullable(tenant);
            return this;
        }

        /**
         * The {@code trace_id} property.
         *
         * @param traceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder traceId(String traceId) {
            this.traceId = JsonField.ofNullable(traceId);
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
         * The {@code S3GatewayGateDeniedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3GatewayGateDeniedLog build() {
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(stage, "stage");
            Utils.checkRequired(suppressedSinceLast, "suppressed_since_last");
            return new S3GatewayGateDeniedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3GatewayGateDeniedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3GatewayGateDeniedLog fromJson(String json) {
        return Utils.parse(json, S3GatewayGateDeniedLog.class);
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
