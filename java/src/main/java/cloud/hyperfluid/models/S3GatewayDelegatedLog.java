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
 * A request the S3 gateway delegated to the platform's control backend (bucket creation and
 * configuration) instead of evaluating policy and proxying it. The platform's control backend, not
 * the gateway's policy, decides it, so there is no policy input; this records what was asked and
 * what the control backend answered. <code>decision_id</code> is the gateway's request id, the
 * <code>x-s0-request-id</code> the control backend logs.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class S3GatewayDelegatedLog {
    @JsonProperty("allow")
    private Boolean allow;

    @JsonProperty("backend_id")
    private String backendId;

    @JsonProperty("backend_kind")
    private String backendKind;

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("control_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> controlError = JsonField.missing();

    @JsonProperty("control_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> controlStatus = JsonField.missing();

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("operation")
    private String operation;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    private String outcome;

    @JsonProperty("placement_wait")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> placementWait = JsonField.missing();

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("span_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> spanId = JsonField.missing();

    @JsonProperty("subject")
    private String subject;

    @JsonProperty("tenant")
    private String tenant;

    @JsonProperty("trace_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> traceId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private S3GatewayDelegatedLog() {}

    private S3GatewayDelegatedLog(Builder builder) {
        this.allow = builder.allow;
        this.backendId = builder.backendId;
        this.backendKind = builder.backendKind;
        this.bucket = builder.bucket;
        this.controlError = builder.controlError;
        this.controlStatus = builder.controlStatus;
        this.decisionId = builder.decisionId;
        this.operation = builder.operation;
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.placementWait = builder.placementWait;
        this.reason = builder.reason;
        this.spanId = builder.spanId;
        this.subject = builder.subject;
        this.tenant = builder.tenant;
        this.traceId = builder.traceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3GatewayDelegatedLog}.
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
        builder.allow = allow;
        builder.backendId = backendId;
        builder.backendKind = backendKind;
        builder.bucket = bucket;
        builder.controlError = controlError;
        builder.controlStatus = controlStatus;
        builder.decisionId = decisionId;
        builder.operation = operation;
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.placementWait = placementWait;
        builder.reason = reason;
        builder.spanId = spanId;
        builder.subject = subject;
        builder.tenant = tenant;
        builder.traceId = traceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The control backend's authorisation answer. False for <code>denied</code>, for a request it
     * never answered and for an unreadable record.
     *
     * @return the value, never null
     */
    public Boolean allow() {
        return Utils.required(allow, "allow");
    }

    /**
     * The {@code backend_id} property.
     *
     * @return the value, never null
     */
    public String backendId() {
        return Utils.required(backendId, "backend_id");
    }

    /**
     * The {@code backend_kind} property.
     *
     * @return the value, never null
     */
    public String backendKind() {
        return Utils.required(backendKind, "backend_kind");
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * The S3 error code the control backend answered, when it was an error.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> controlError() {
        return controlError.asOptional();
    }

    /**
     * The HTTP status the control backend answered; absent when it never did.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> controlStatus() {
        return controlStatus.asOptional();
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
     * The s3s operation, e.g. <code>PutBucketCors</code>.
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
     * <code>allowed</code> | <code>error</code> | <code>denied</code>, the gateway's own
     * classification of the request.
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The gateway's note on whether it waited for a new bucket to appear in its bundle
     * (CreateBucket) or to leave it (DeleteBucket), present on those two.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> placementWait() {
        return placementWait.asOptional();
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
     * The caller as the gateway authenticated it, e.g. <code>sa:alice</code>.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, never null
     */
    public String tenant() {
        return Utils.required(tenant, "tenant");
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
        S3GatewayDelegatedLog that = (S3GatewayDelegatedLog) o;
        return Objects.equals(allow, that.allow)
                && Objects.equals(backendId, that.backendId)
                && Objects.equals(backendKind, that.backendKind)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(controlError, that.controlError)
                && Objects.equals(controlStatus, that.controlStatus)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(operation, that.operation)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(placementWait, that.placementWait)
                && Objects.equals(reason, that.reason)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(subject, that.subject)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allow,
                backendId,
                backendKind,
                bucket,
                controlError,
                controlStatus,
                decisionId,
                operation,
                organizationId,
                outcome,
                placementWait,
                reason,
                spanId,
                subject,
                tenant,
                traceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3GatewayDelegatedLog{"
                + "allow="
                + allow
                + ", backendId="
                + backendId
                + ", backendKind="
                + backendKind
                + ", bucket="
                + bucket
                + ", controlError="
                + controlError
                + ", controlStatus="
                + controlStatus
                + ", decisionId="
                + decisionId
                + ", operation="
                + operation
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", placementWait="
                + placementWait
                + ", reason="
                + reason
                + ", spanId="
                + spanId
                + ", subject="
                + subject
                + ", tenant="
                + tenant
                + ", traceId="
                + traceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link S3GatewayDelegatedLog}. */
    public static final class Builder {
        private Boolean allow;
        private String backendId;
        private String backendKind;
        private String bucket;
        private JsonField<String> controlError = JsonField.missing();
        private JsonField<Integer> controlStatus = JsonField.missing();
        private String decisionId;
        private String operation;
        private UUID organizationId;
        private String outcome;
        private JsonField<String> placementWait = JsonField.missing();
        private String reason;
        private JsonField<String> spanId = JsonField.missing();
        private String subject;
        private String tenant;
        private JsonField<String> traceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The control backend's authorisation answer. False for <code>denied</code>, for a request
         * it never answered and for an unreadable record.
         *
         * @param allow the value
         * @return this builder
         */
        public Builder allow(Boolean allow) {
            this.allow = allow;
            return this;
        }

        /**
         * The {@code backend_id} property.
         *
         * @param backendId the value
         * @return this builder
         */
        public Builder backendId(String backendId) {
            this.backendId = backendId;
            return this;
        }

        /**
         * The {@code backend_kind} property.
         *
         * @param backendKind the value
         * @return this builder
         */
        public Builder backendKind(String backendKind) {
            this.backendKind = backendKind;
            return this;
        }

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * The S3 error code the control backend answered, when it was an error.
         *
         * @param controlError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder controlError(String controlError) {
            this.controlError = JsonField.ofNullable(controlError);
            return this;
        }

        /**
         * The HTTP status the control backend answered; absent when it never did.
         *
         * @param controlStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder controlStatus(Integer controlStatus) {
            this.controlStatus = JsonField.ofNullable(controlStatus);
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
         * The s3s operation, e.g. <code>PutBucketCors</code>.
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
         * <code>allowed</code> | <code>error</code> | <code>denied</code>, the gateway's own
         * classification of the request.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The gateway's note on whether it waited for a new bucket to appear in its bundle
         * (CreateBucket) or to leave it (DeleteBucket), present on those two.
         *
         * @param placementWait the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placementWait(String placementWait) {
            this.placementWait = JsonField.ofNullable(placementWait);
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
         * The caller as the gateway authenticated it, e.g. <code>sa:alice</code>.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value
         * @return this builder
         */
        public Builder tenant(String tenant) {
            this.tenant = tenant;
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
         * The {@code S3GatewayDelegatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3GatewayDelegatedLog build() {
            Utils.checkRequired(allow, "allow");
            Utils.checkRequired(backendId, "backend_id");
            Utils.checkRequired(backendKind, "backend_kind");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(tenant, "tenant");
            return new S3GatewayDelegatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3GatewayDelegatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3GatewayDelegatedLog fromJson(String json) {
        return Utils.parse(json, S3GatewayDelegatedLog.class);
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
