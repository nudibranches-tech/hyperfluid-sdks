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
 * Allowed reads or lists of one platform service account, one session and one operation on one
 * bucket, that the S3 gateway folded into one record (s0 ADR-011, hyperfluid ADR-0047 D6). It names
 * the volume, not the objects.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class S3GatewayAccessSummaryLog {
    @JsonProperty("access_key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> accessKeyId = JsonField.missing();

    @JsonProperty("action")
    private String action;

    @JsonProperty("backend_id")
    private String backendId;

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("first_at")
    private String firstAt;

    @JsonProperty("last_at")
    private String lastAt;

    @JsonProperty("method")
    private String method;

    @JsonProperty("object_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> objectName = JsonField.missing();

    @JsonProperty("operation")
    private String operation;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("presigned")
    private Boolean presigned;

    @JsonProperty("requests")
    private Long requests;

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

    private S3GatewayAccessSummaryLog() {}

    private S3GatewayAccessSummaryLog(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.action = builder.action;
        this.backendId = builder.backendId;
        this.bucket = builder.bucket;
        this.decisionId = builder.decisionId;
        this.firstAt = builder.firstAt;
        this.lastAt = builder.lastAt;
        this.method = builder.method;
        this.objectName = builder.objectName;
        this.operation = builder.operation;
        this.organizationId = builder.organizationId;
        this.presigned = builder.presigned;
        this.requests = builder.requests;
        this.spanId = builder.spanId;
        this.subject = builder.subject;
        this.tenant = builder.tenant;
        this.traceId = builder.traceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3GatewayAccessSummaryLog}.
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
        builder.action = action;
        builder.backendId = backendId;
        builder.bucket = bucket;
        builder.decisionId = decisionId;
        builder.firstAt = firstAt;
        builder.lastAt = lastAt;
        builder.method = method;
        builder.objectName = objectName;
        builder.operation = operation;
        builder.organizationId = organizationId;
        builder.presigned = presigned;
        builder.requests = requests;
        builder.spanId = spanId;
        builder.subject = subject;
        builder.tenant = tenant;
        builder.traceId = traceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The access-key id the requests were signed with (never the secret).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> accessKeyId() {
        return accessKeyId.asOptional();
    }

    /**
     * <code>read_objects</code> | <code>list_objects</code> | <code>read</code>.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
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
     * The {@code bucket} property.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * The first folded request's decision id.
     *
     * @return the value, never null
     */
    public String decisionId() {
        return Utils.required(decisionId, "decision_id");
    }

    /**
     * RFC 3339: the earliest and latest decision times folded in.
     *
     * @return the value, never null
     */
    public String firstAt() {
        return Utils.required(firstAt, "first_at");
    }

    /**
     * The {@code last_at} property.
     *
     * @return the value, never null
     */
    public String lastAt() {
        return Utils.required(lastAt, "last_at");
    }

    /**
     * The {@code method} property.
     *
     * @return the value, never null
     */
    public String method() {
        return Utils.required(method, "method");
    }

    /**
     * The control plane's name for the bucket, when the bundle placed it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> objectName() {
        return objectName.asOptional();
    }

    /**
     * The s3s operation, e.g. <code>GetObject</code>.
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
     * The {@code presigned} property.
     *
     * @return the value, never null
     */
    public Boolean presigned() {
        return Utils.required(presigned, "presigned");
    }

    /**
     * The {@code requests} property.
     *
     * @return the value, never null
     */
    public Long requests() {
        return Utils.required(requests, "requests");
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
     * The service account's client id.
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
        S3GatewayAccessSummaryLog that = (S3GatewayAccessSummaryLog) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(action, that.action)
                && Objects.equals(backendId, that.backendId)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(firstAt, that.firstAt)
                && Objects.equals(lastAt, that.lastAt)
                && Objects.equals(method, that.method)
                && Objects.equals(objectName, that.objectName)
                && Objects.equals(operation, that.operation)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(presigned, that.presigned)
                && Objects.equals(requests, that.requests)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(subject, that.subject)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeyId,
                action,
                backendId,
                bucket,
                decisionId,
                firstAt,
                lastAt,
                method,
                objectName,
                operation,
                organizationId,
                presigned,
                requests,
                spanId,
                subject,
                tenant,
                traceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3GatewayAccessSummaryLog{"
                + "accessKeyId="
                + accessKeyId
                + ", action="
                + action
                + ", backendId="
                + backendId
                + ", bucket="
                + bucket
                + ", decisionId="
                + decisionId
                + ", firstAt="
                + firstAt
                + ", lastAt="
                + lastAt
                + ", method="
                + method
                + ", objectName="
                + objectName
                + ", operation="
                + operation
                + ", organizationId="
                + organizationId
                + ", presigned="
                + presigned
                + ", requests="
                + requests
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

    /** Builds {@link S3GatewayAccessSummaryLog}. */
    public static final class Builder {
        private JsonField<String> accessKeyId = JsonField.missing();
        private String action;
        private String backendId;
        private String bucket;
        private String decisionId;
        private String firstAt;
        private String lastAt;
        private String method;
        private JsonField<String> objectName = JsonField.missing();
        private String operation;
        private UUID organizationId;
        private Boolean presigned;
        private Long requests;
        private JsonField<String> spanId = JsonField.missing();
        private String subject;
        private String tenant;
        private JsonField<String> traceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The access-key id the requests were signed with (never the secret).
         *
         * @param accessKeyId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = JsonField.ofNullable(accessKeyId);
            return this;
        }

        /**
         * <code>read_objects</code> | <code>list_objects</code> | <code>read</code>.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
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
         * The first folded request's decision id.
         *
         * @param decisionId the value
         * @return this builder
         */
        public Builder decisionId(String decisionId) {
            this.decisionId = decisionId;
            return this;
        }

        /**
         * RFC 3339: the earliest and latest decision times folded in.
         *
         * @param firstAt the value
         * @return this builder
         */
        public Builder firstAt(String firstAt) {
            this.firstAt = firstAt;
            return this;
        }

        /**
         * The {@code last_at} property.
         *
         * @param lastAt the value
         * @return this builder
         */
        public Builder lastAt(String lastAt) {
            this.lastAt = lastAt;
            return this;
        }

        /**
         * The {@code method} property.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(String method) {
            this.method = method;
            return this;
        }

        /**
         * The control plane's name for the bucket, when the bundle placed it.
         *
         * @param objectName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectName(String objectName) {
            this.objectName = JsonField.ofNullable(objectName);
            return this;
        }

        /**
         * The s3s operation, e.g. <code>GetObject</code>.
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
         * The {@code presigned} property.
         *
         * @param presigned the value
         * @return this builder
         */
        public Builder presigned(Boolean presigned) {
            this.presigned = presigned;
            return this;
        }

        /**
         * The {@code requests} property.
         *
         * @param requests the value
         * @return this builder
         */
        public Builder requests(Long requests) {
            this.requests = requests;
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
         * The service account's client id.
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
         * The {@code S3GatewayAccessSummaryLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3GatewayAccessSummaryLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(backendId, "backend_id");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(firstAt, "first_at");
            Utils.checkRequired(lastAt, "last_at");
            Utils.checkRequired(method, "method");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(presigned, "presigned");
            Utils.checkRequired(requests, "requests");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(tenant, "tenant");
            return new S3GatewayAccessSummaryLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3GatewayAccessSummaryLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3GatewayAccessSummaryLog fromJson(String json) {
        return Utils.parse(json, S3GatewayAccessSummaryLog.class);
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
