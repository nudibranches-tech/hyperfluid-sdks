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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class S3GatewayDecisionLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("allow")
    private Boolean allow;

    @JsonProperty("backend_id")
    private String backendId;

    @JsonProperty("backend_kind")
    private String backendKind;

    @JsonProperty("backend_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> backendStatus = JsonField.missing();

    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("copy_source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> copySource = JsonField.missing();

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("delete_keys")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> deleteKeys = JsonField.missing();

    @JsonProperty("denied_keys")
    private List<String> deniedKeys;

    @JsonProperty("denied_versions")
    private List<S3VersionedKey> deniedVersions;

    @JsonProperty("login")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> login = JsonField.missing();

    @JsonProperty("object")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> object = JsonField.missing();

    @JsonProperty("obligations")
    private Map<String, Object> obligations;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    private String outcome;

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("protocol")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> protocol = JsonField.missing();

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("requested_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> requestedRetention = JsonField.missing();

    @JsonProperty("session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sessionId = JsonField.missing();

    @JsonProperty("sftp_op")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sftpOp = JsonField.missing();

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

    @JsonProperty("versions")
    private List<S3VersionedKey> versions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private S3GatewayDecisionLog() {}

    private S3GatewayDecisionLog(Builder builder) {
        this.action = builder.action;
        this.allow = builder.allow;
        this.backendId = builder.backendId;
        this.backendKind = builder.backendKind;
        this.backendStatus = builder.backendStatus;
        this.bucket = builder.bucket;
        this.copySource = builder.copySource.map(Utils::copyMap);
        this.decisionId = builder.decisionId;
        this.deleteKeys = builder.deleteKeys.map(Utils::copyList);
        this.deniedKeys = Utils.copyList(builder.deniedKeys);
        this.deniedVersions = Utils.copyList(builder.deniedVersions);
        this.login = builder.login;
        this.object = builder.object;
        this.obligations = Utils.copyMap(builder.obligations);
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.prefix = builder.prefix;
        this.protocol = builder.protocol;
        this.reason = builder.reason;
        this.requestedRetention = builder.requestedRetention.map(Utils::copyMap);
        this.sessionId = builder.sessionId;
        this.sftpOp = builder.sftpOp;
        this.spanId = builder.spanId;
        this.subject = builder.subject;
        this.tenant = builder.tenant;
        this.traceId = builder.traceId;
        this.versions = Utils.copyList(builder.versions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3GatewayDecisionLog}.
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
        builder.action = action;
        builder.allow = allow;
        builder.backendId = backendId;
        builder.backendKind = backendKind;
        builder.backendStatus = backendStatus;
        builder.bucket = bucket;
        builder.copySource = copySource.map(Utils::mutableMap);
        builder.decisionId = decisionId;
        builder.deleteKeys = deleteKeys.map(Utils::mutableList);
        builder.deniedKeys = Utils.mutableList(deniedKeys);
        builder.deniedVersions = Utils.mutableList(deniedVersions);
        builder.login = login;
        builder.object = object;
        builder.obligations = Utils.mutableMap(obligations);
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.prefix = prefix;
        builder.protocol = protocol;
        builder.reason = reason;
        builder.requestedRetention = requestedRetention.map(Utils::mutableMap);
        builder.sessionId = sessionId;
        builder.sftpOp = sftpOp;
        builder.spanId = spanId;
        builder.subject = subject;
        builder.tenant = tenant;
        builder.traceId = traceId;
        builder.versions = Utils.mutableList(versions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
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
     * The {@code backend_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> backendStatus() {
        return backendStatus.asOptional();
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
     * The {@code copy_source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> copySource() {
        return copySource.asOptional();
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
     * The {@code delete_keys} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> deleteKeys() {
        return deleteKeys.asOptional();
    }

    /**
     * The {@code denied_keys} property.
     *
     * @return the value, never null
     */
    public List<String> deniedKeys() {
        return Utils.required(deniedKeys, "denied_keys");
    }

    /**
     * The subset of <code>versions</code> a multi-delete's policy refused.
     *
     * @return the value, empty when unset
     */
    public Optional<List<S3VersionedKey>> deniedVersions() {
        return Optional.ofNullable(deniedVersions);
    }

    /**
     * <code>gateway.session.login</code>: the login of the SFTP session the decision belongs to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> login() {
        return login.asOptional();
    }

    /**
     * The {@code object} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> object() {
        return object.asOptional();
    }

    /**
     * The {@code obligations} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> obligations() {
        return Utils.required(obligations, "obligations");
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
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code prefix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * <code>input.request.protocol</code>: <code>sftp</code> for a decision of the SFTP front; on
     * an S3 record <code>s3</code>, or absent from a gateway that predates the SFTP front.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> protocol() {
        return protocol.asOptional();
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
     * The Object Lock state the request asked for (<code>mode</code>, <code>retain_until</code>,
     * <code>retain_days</code>, <code>legal_hold</code>), as s0 put it in the input: present on a
     * retention or legal-hold request and on a write carrying the inline lock headers, so the
     * record names the hold or the period.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> requestedRetention() {
        return requestedRetention.asOptional();
    }

    /**
     * <code>gateway.session.session_id</code>: joins the decision to its [<code>SftpSessionEventLog
     * </code>] rows.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sessionId() {
        return sessionId.asOptional();
    }

    /**
     * <code>gateway.session.sftp_op</code>: the SFTP request (<code>OPEN</code>, <code>RENAME
     * </code>…).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sftpOp() {
        return sftpOp.asOptional();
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
     * The {@code subject} property.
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
     * The (key, version) pairs a versioned delete named.
     *
     * @return the value, empty when unset
     */
    public Optional<List<S3VersionedKey>> versions() {
        return Optional.ofNullable(versions);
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
        S3GatewayDecisionLog that = (S3GatewayDecisionLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(allow, that.allow)
                && Objects.equals(backendId, that.backendId)
                && Objects.equals(backendKind, that.backendKind)
                && Objects.equals(backendStatus, that.backendStatus)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(copySource, that.copySource)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(deleteKeys, that.deleteKeys)
                && Objects.equals(deniedKeys, that.deniedKeys)
                && Objects.equals(deniedVersions, that.deniedVersions)
                && Objects.equals(login, that.login)
                && Objects.equals(object, that.object)
                && Objects.equals(obligations, that.obligations)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(reason, that.reason)
                && Objects.equals(requestedRetention, that.requestedRetention)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(sftpOp, that.sftpOp)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(subject, that.subject)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(versions, that.versions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                allow,
                backendId,
                backendKind,
                backendStatus,
                bucket,
                copySource,
                decisionId,
                deleteKeys,
                deniedKeys,
                deniedVersions,
                login,
                object,
                obligations,
                organizationId,
                outcome,
                prefix,
                protocol,
                reason,
                requestedRetention,
                sessionId,
                sftpOp,
                spanId,
                subject,
                tenant,
                traceId,
                versions,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3GatewayDecisionLog{"
                + "action="
                + action
                + ", allow="
                + allow
                + ", backendId="
                + backendId
                + ", backendKind="
                + backendKind
                + ", backendStatus="
                + backendStatus
                + ", bucket="
                + bucket
                + ", copySource="
                + copySource
                + ", decisionId="
                + decisionId
                + ", deleteKeys="
                + deleteKeys
                + ", deniedKeys="
                + deniedKeys
                + ", deniedVersions="
                + deniedVersions
                + ", login="
                + login
                + ", object="
                + object
                + ", obligations="
                + obligations
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", prefix="
                + prefix
                + ", protocol="
                + protocol
                + ", reason="
                + reason
                + ", requestedRetention="
                + requestedRetention
                + ", sessionId="
                + sessionId
                + ", sftpOp="
                + sftpOp
                + ", spanId="
                + spanId
                + ", subject="
                + subject
                + ", tenant="
                + tenant
                + ", traceId="
                + traceId
                + ", versions="
                + versions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link S3GatewayDecisionLog}. */
    public static final class Builder {
        private String action;
        private Boolean allow;
        private String backendId;
        private String backendKind;
        private JsonField<Long> backendStatus = JsonField.missing();
        private String bucket;
        private JsonField<Map<String, Object>> copySource = JsonField.missing();
        private String decisionId;
        private JsonField<List<String>> deleteKeys = JsonField.missing();
        private List<String> deniedKeys;
        private List<S3VersionedKey> deniedVersions;
        private JsonField<String> login = JsonField.missing();
        private JsonField<String> object = JsonField.missing();
        private Map<String, Object> obligations;
        private UUID organizationId;
        private String outcome;
        private JsonField<String> prefix = JsonField.missing();
        private JsonField<String> protocol = JsonField.missing();
        private String reason;
        private JsonField<Map<String, Object>> requestedRetention = JsonField.missing();
        private JsonField<String> sessionId = JsonField.missing();
        private JsonField<String> sftpOp = JsonField.missing();
        private JsonField<String> spanId = JsonField.missing();
        private String subject;
        private String tenant;
        private JsonField<String> traceId = JsonField.missing();
        private List<S3VersionedKey> versions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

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
         * The {@code backend_status} property.
         *
         * @param backendStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backendStatus(Long backendStatus) {
            this.backendStatus = JsonField.ofNullable(backendStatus);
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
         * The {@code copy_source} property.
         *
         * @param copySource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder copySource(Map<String, Object> copySource) {
            this.copySource = JsonField.ofNullable(Utils.mutableMap(copySource));
            return this;
        }

        /**
         * Puts an entry in {@code copy_source}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCopySourceItem(String key, Object item) {
            Map<String, Object> items = this.copySource.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.copySource = JsonField.ofNullable(items);
            }
            items.put(key, item);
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
         * The {@code delete_keys} property.
         *
         * @param deleteKeys the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deleteKeys(List<String> deleteKeys) {
            this.deleteKeys = JsonField.ofNullable(Utils.mutableList(deleteKeys));
            return this;
        }

        /**
         * Adds an item to {@code delete_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDeleteKeysItem(String item) {
            List<String> items = this.deleteKeys.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.deleteKeys = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code denied_keys} property.
         *
         * @param deniedKeys the value
         * @return this builder
         */
        public Builder deniedKeys(List<String> deniedKeys) {
            this.deniedKeys = Utils.mutableList(deniedKeys);
            return this;
        }

        /**
         * Adds an item to {@code denied_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDeniedKeysItem(String item) {
            if (this.deniedKeys == null) {
                this.deniedKeys = new ArrayList<>();
            }
            this.deniedKeys.add(item);
            return this;
        }

        /**
         * The subset of <code>versions</code> a multi-delete's policy refused.
         *
         * @param deniedVersions the value
         * @return this builder
         */
        public Builder deniedVersions(List<S3VersionedKey> deniedVersions) {
            this.deniedVersions = Utils.mutableList(deniedVersions);
            return this;
        }

        /**
         * Adds an item to {@code denied_versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDeniedVersionsItem(S3VersionedKey item) {
            if (this.deniedVersions == null) {
                this.deniedVersions = new ArrayList<>();
            }
            this.deniedVersions.add(item);
            return this;
        }

        /**
         * <code>gateway.session.login</code>: the login of the SFTP session the decision belongs
         * to.
         *
         * @param login the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder login(String login) {
            this.login = JsonField.ofNullable(login);
            return this;
        }

        /**
         * The {@code object} property.
         *
         * @param object the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder object(String object) {
            this.object = JsonField.ofNullable(object);
            return this;
        }

        /**
         * The {@code obligations} property.
         *
         * @param obligations the value
         * @return this builder
         */
        public Builder obligations(Map<String, Object> obligations) {
            this.obligations = Utils.mutableMap(obligations);
            return this;
        }

        /**
         * Puts an entry in {@code obligations}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putObligationsItem(String key, Object item) {
            if (this.obligations == null) {
                this.obligations = new LinkedHashMap<>();
            }
            this.obligations.put(key, item);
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
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code prefix} property.
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * <code>input.request.protocol</code>: <code>sftp</code> for a decision of the SFTP front;
         * on an S3 record <code>s3</code>, or absent from a gateway that predates the SFTP front.
         *
         * @param protocol the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder protocol(String protocol) {
            this.protocol = JsonField.ofNullable(protocol);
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
         * The Object Lock state the request asked for (<code>mode</code>, <code>retain_until</code>
         * , <code>retain_days</code>, <code>legal_hold</code>), as s0 put it in the input: present
         * on a retention or legal-hold request and on a write carrying the inline lock headers, so
         * the record names the hold or the period.
         *
         * @param requestedRetention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestedRetention(Map<String, Object> requestedRetention) {
            this.requestedRetention = JsonField.ofNullable(Utils.mutableMap(requestedRetention));
            return this;
        }

        /**
         * Puts an entry in {@code requested_retention}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putRequestedRetentionItem(String key, Object item) {
            Map<String, Object> items = this.requestedRetention.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.requestedRetention = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * <code>gateway.session.session_id</code>: joins the decision to its [<code>
         * SftpSessionEventLog</code>] rows.
         *
         * @param sessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = JsonField.ofNullable(sessionId);
            return this;
        }

        /**
         * <code>gateway.session.sftp_op</code>: the SFTP request (<code>OPEN</code>, <code>RENAME
         * </code>…).
         *
         * @param sftpOp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sftpOp(String sftpOp) {
            this.sftpOp = JsonField.ofNullable(sftpOp);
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
         * The {@code subject} property.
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
         * The (key, version) pairs a versioned delete named.
         *
         * @param versions the value
         * @return this builder
         */
        public Builder versions(List<S3VersionedKey> versions) {
            this.versions = Utils.mutableList(versions);
            return this;
        }

        /**
         * Adds an item to {@code versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVersionsItem(S3VersionedKey item) {
            if (this.versions == null) {
                this.versions = new ArrayList<>();
            }
            this.versions.add(item);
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
         * The {@code S3GatewayDecisionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3GatewayDecisionLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(allow, "allow");
            Utils.checkRequired(backendId, "backend_id");
            Utils.checkRequired(backendKind, "backend_kind");
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(deniedKeys, "denied_keys");
            Utils.checkRequired(obligations, "obligations");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(tenant, "tenant");
            return new S3GatewayDecisionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3GatewayDecisionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3GatewayDecisionLog fromJson(String json) {
        return Utils.parse(json, S3GatewayDecisionLog.class);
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
