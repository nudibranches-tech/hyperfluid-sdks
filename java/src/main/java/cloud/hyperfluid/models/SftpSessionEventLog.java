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
 * A connection-level event of the SFTP front: a login, a failed login, a ban, a pre-auth refusal or
 * a disconnect (s0 ADR-014 D13, <code>path = sftp/session</code>). <code>organization_id</code> is
 * the organization whose **endpoint** received the connection, read from the gateway-set label,
 * never from <code>login</code> or <code>tenant</code> (both are client claims on a failed login).
 * <code>suppressed_since_last</code> is a count of budgeted events s0 did not record: it is stored
 * as is, never multiplied into events.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SftpSessionEventLog {
    @JsonProperty("allow")
    private Boolean allow;

    @JsonProperty("auth_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> authMethod = JsonField.missing();

    @JsonProperty("bytes_in")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesIn = JsonField.missing();

    @JsonProperty("bytes_out")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesOut = JsonField.missing();

    @JsonProperty("cert_key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> certKeyId = JsonField.missing();

    @JsonProperty("client_ip")
    private String clientIp;

    @JsonProperty("client_ip_untrusted")
    private Boolean clientIpUntrusted;

    @JsonProperty("credential_mismatch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> credentialMismatch = JsonField.missing();

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("duration_secs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationSecs = JsonField.missing();

    @JsonProperty("event")
    private SftpSessionEventKind event;

    @JsonProperty("key_fingerprint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> keyFingerprint = JsonField.missing();

    @JsonProperty("key_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> keyType = JsonField.missing();

    @JsonProperty("login")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> login = JsonField.missing();

    @JsonProperty("operations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> operations = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("span_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> spanId = JsonField.missing();

    @JsonProperty("suppressed_since_last")
    private Long suppressedSinceLast;

    @JsonProperty("tenant")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tenant = JsonField.missing();

    @JsonProperty("trace_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> traceId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SftpSessionEventLog() {}

    private SftpSessionEventLog(Builder builder) {
        this.allow = builder.allow;
        this.authMethod = builder.authMethod;
        this.bytesIn = builder.bytesIn;
        this.bytesOut = builder.bytesOut;
        this.certKeyId = builder.certKeyId;
        this.clientIp = builder.clientIp;
        this.clientIpUntrusted = builder.clientIpUntrusted;
        this.credentialMismatch = builder.credentialMismatch;
        this.decisionId = builder.decisionId;
        this.durationSecs = builder.durationSecs;
        this.event = builder.event;
        this.keyFingerprint = builder.keyFingerprint;
        this.keyType = builder.keyType;
        this.login = builder.login;
        this.operations = builder.operations;
        this.organizationId = builder.organizationId;
        this.reason = builder.reason;
        this.sessionId = builder.sessionId;
        this.spanId = builder.spanId;
        this.suppressedSinceLast = builder.suppressedSinceLast;
        this.tenant = builder.tenant;
        this.traceId = builder.traceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SftpSessionEventLog}.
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
        builder.authMethod = authMethod;
        builder.bytesIn = bytesIn;
        builder.bytesOut = bytesOut;
        builder.certKeyId = certKeyId;
        builder.clientIp = clientIp;
        builder.clientIpUntrusted = clientIpUntrusted;
        builder.credentialMismatch = credentialMismatch;
        builder.decisionId = decisionId;
        builder.durationSecs = durationSecs;
        builder.event = event;
        builder.keyFingerprint = keyFingerprint;
        builder.keyType = keyType;
        builder.login = login;
        builder.operations = operations;
        builder.organizationId = organizationId;
        builder.reason = reason;
        builder.sessionId = sessionId;
        builder.spanId = spanId;
        builder.suppressedSinceLast = suppressedSinceLast;
        builder.tenant = tenant;
        builder.traceId = traceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allow} property.
     *
     * @return the value, never null
     */
    public Boolean allow() {
        return Utils.required(allow, "allow");
    }

    /**
     * <code>publickey</code> | <code>openssh-cert</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> authMethod() {
        return authMethod.asOptional();
    }

    /**
     * The {@code bytes_in} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesIn() {
        return bytesIn.asOptional();
    }

    /**
     * The {@code bytes_out} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesOut() {
        return bytesOut.asOptional();
    }

    /**
     * The {@code cert_key_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> certKeyId() {
        return certKeyId.asOptional();
    }

    /**
     * The {@code client_ip} property.
     *
     * @return the value, never null
     */
    public String clientIp() {
        return Utils.required(clientIp, "client_ip");
    }

    /**
     * <code>true</code> when the gateway cannot see the partner's address (it is the node's or a
     * load balancer's): do not read <code>client_ip</code> as the partner's.
     *
     * @return the value, never null
     */
    public Boolean clientIpUntrusted() {
        return Utils.required(clientIpUntrusted, "client_ip_untrusted");
    }

    /**
     * <code>auth_failed</code> only: the credential did not match (counts toward a ban).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> credentialMismatch() {
        return credentialMismatch.asOptional();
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
     * <code>disconnected</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationSecs() {
        return durationSecs.asOptional();
    }

    /**
     * The {@code event} property.
     *
     * @return the value, never null
     */
    public SftpSessionEventKind event() {
        return Utils.required(event, "event");
    }

    /**
     * The {@code key_fingerprint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> keyFingerprint() {
        return keyFingerprint.asOptional();
    }

    /**
     * The {@code key_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> keyType() {
        return keyType.asOptional();
    }

    /**
     * The login the client claimed; unverified unless the event is <code>auth_succeeded</code> or
     * <code>disconnected</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> login() {
        return login.asOptional();
    }

    /**
     * The {@code operations} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> operations() {
        return operations.asOptional();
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
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public String sessionId() {
        return Utils.required(sessionId, "session_id");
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
     * Budgeted events the gateway did not record since the last one it did; non-zero means the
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
        SftpSessionEventLog that = (SftpSessionEventLog) o;
        return Objects.equals(allow, that.allow)
                && Objects.equals(authMethod, that.authMethod)
                && Objects.equals(bytesIn, that.bytesIn)
                && Objects.equals(bytesOut, that.bytesOut)
                && Objects.equals(certKeyId, that.certKeyId)
                && Objects.equals(clientIp, that.clientIp)
                && Objects.equals(clientIpUntrusted, that.clientIpUntrusted)
                && Objects.equals(credentialMismatch, that.credentialMismatch)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(durationSecs, that.durationSecs)
                && Objects.equals(event, that.event)
                && Objects.equals(keyFingerprint, that.keyFingerprint)
                && Objects.equals(keyType, that.keyType)
                && Objects.equals(login, that.login)
                && Objects.equals(operations, that.operations)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(suppressedSinceLast, that.suppressedSinceLast)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allow,
                authMethod,
                bytesIn,
                bytesOut,
                certKeyId,
                clientIp,
                clientIpUntrusted,
                credentialMismatch,
                decisionId,
                durationSecs,
                event,
                keyFingerprint,
                keyType,
                login,
                operations,
                organizationId,
                reason,
                sessionId,
                spanId,
                suppressedSinceLast,
                tenant,
                traceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SftpSessionEventLog{"
                + "allow="
                + allow
                + ", authMethod="
                + authMethod
                + ", bytesIn="
                + bytesIn
                + ", bytesOut="
                + bytesOut
                + ", certKeyId="
                + certKeyId
                + ", clientIp="
                + clientIp
                + ", clientIpUntrusted="
                + clientIpUntrusted
                + ", credentialMismatch="
                + credentialMismatch
                + ", decisionId="
                + decisionId
                + ", durationSecs="
                + durationSecs
                + ", event="
                + event
                + ", keyFingerprint="
                + keyFingerprint
                + ", keyType="
                + keyType
                + ", login="
                + login
                + ", operations="
                + operations
                + ", organizationId="
                + organizationId
                + ", reason="
                + reason
                + ", sessionId="
                + sessionId
                + ", spanId="
                + spanId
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

    /** Builds {@link SftpSessionEventLog}. */
    public static final class Builder {
        private Boolean allow;
        private JsonField<String> authMethod = JsonField.missing();
        private JsonField<Long> bytesIn = JsonField.missing();
        private JsonField<Long> bytesOut = JsonField.missing();
        private JsonField<String> certKeyId = JsonField.missing();
        private String clientIp;
        private Boolean clientIpUntrusted;
        private JsonField<Boolean> credentialMismatch = JsonField.missing();
        private String decisionId;
        private JsonField<Long> durationSecs = JsonField.missing();
        private SftpSessionEventKind event;
        private JsonField<String> keyFingerprint = JsonField.missing();
        private JsonField<String> keyType = JsonField.missing();
        private JsonField<String> login = JsonField.missing();
        private JsonField<Long> operations = JsonField.missing();
        private UUID organizationId;
        private String reason;
        private String sessionId;
        private JsonField<String> spanId = JsonField.missing();
        private Long suppressedSinceLast;
        private JsonField<String> tenant = JsonField.missing();
        private JsonField<String> traceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allow} property.
         *
         * @param allow the value
         * @return this builder
         */
        public Builder allow(Boolean allow) {
            this.allow = allow;
            return this;
        }

        /**
         * <code>publickey</code> | <code>openssh-cert</code>.
         *
         * @param authMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder authMethod(String authMethod) {
            this.authMethod = JsonField.ofNullable(authMethod);
            return this;
        }

        /**
         * The {@code bytes_in} property.
         *
         * @param bytesIn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesIn(Long bytesIn) {
            this.bytesIn = JsonField.ofNullable(bytesIn);
            return this;
        }

        /**
         * The {@code bytes_out} property.
         *
         * @param bytesOut the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesOut(Long bytesOut) {
            this.bytesOut = JsonField.ofNullable(bytesOut);
            return this;
        }

        /**
         * The {@code cert_key_id} property.
         *
         * @param certKeyId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder certKeyId(String certKeyId) {
            this.certKeyId = JsonField.ofNullable(certKeyId);
            return this;
        }

        /**
         * The {@code client_ip} property.
         *
         * @param clientIp the value
         * @return this builder
         */
        public Builder clientIp(String clientIp) {
            this.clientIp = clientIp;
            return this;
        }

        /**
         * <code>true</code> when the gateway cannot see the partner's address (it is the node's or
         * a load balancer's): do not read <code>client_ip</code> as the partner's.
         *
         * @param clientIpUntrusted the value
         * @return this builder
         */
        public Builder clientIpUntrusted(Boolean clientIpUntrusted) {
            this.clientIpUntrusted = clientIpUntrusted;
            return this;
        }

        /**
         * <code>auth_failed</code> only: the credential did not match (counts toward a ban).
         *
         * @param credentialMismatch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credentialMismatch(Boolean credentialMismatch) {
            this.credentialMismatch = JsonField.ofNullable(credentialMismatch);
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
         * <code>disconnected</code> only.
         *
         * @param durationSecs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationSecs(Long durationSecs) {
            this.durationSecs = JsonField.ofNullable(durationSecs);
            return this;
        }

        /**
         * The {@code event} property.
         *
         * @param event the value
         * @return this builder
         */
        public Builder event(SftpSessionEventKind event) {
            this.event = event;
            return this;
        }

        /**
         * The {@code key_fingerprint} property.
         *
         * @param keyFingerprint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keyFingerprint(String keyFingerprint) {
            this.keyFingerprint = JsonField.ofNullable(keyFingerprint);
            return this;
        }

        /**
         * The {@code key_type} property.
         *
         * @param keyType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keyType(String keyType) {
            this.keyType = JsonField.ofNullable(keyType);
            return this;
        }

        /**
         * The login the client claimed; unverified unless the event is <code>auth_succeeded</code>
         * or <code>disconnected</code>.
         *
         * @param login the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder login(String login) {
            this.login = JsonField.ofNullable(login);
            return this;
        }

        /**
         * The {@code operations} property.
         *
         * @param operations the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder operations(Long operations) {
            this.operations = JsonField.ofNullable(operations);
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
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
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
         * Budgeted events the gateway did not record since the last one it did; non-zero means the
         * stream is sampled.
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
         * The {@code SftpSessionEventLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SftpSessionEventLog build() {
            Utils.checkRequired(allow, "allow");
            Utils.checkRequired(clientIp, "client_ip");
            Utils.checkRequired(clientIpUntrusted, "client_ip_untrusted");
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(event, "event");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(suppressedSinceLast, "suppressed_since_last");
            return new SftpSessionEventLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code SftpSessionEventLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SftpSessionEventLog fromJson(String json) {
        return Utils.parse(json, SftpSessionEventLog.class);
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
