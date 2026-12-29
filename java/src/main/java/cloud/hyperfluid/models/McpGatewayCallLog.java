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

/**
 * One record of an MCP gateway call.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpGatewayCallLog {
    @JsonProperty("acts_for_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> actsForUserId = JsonField.missing();

    @JsonProperty("body_hmac")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bodyHmac = JsonField.missing();

    @JsonProperty("bytes_in")
    private Long bytesIn;

    @JsonProperty("bytes_out")
    private Long bytesOut;

    @JsonProperty("call_id")
    private UUID callId;

    @JsonProperty("credential")
    private AuditCredential credential;

    @JsonProperty("data_tags")
    private List<String> dataTags;

    @JsonProperty("definition_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> definitionHash = JsonField.missing();

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("entry")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entry = JsonField.missing();

    @JsonProperty("operation")
    private McpOperation operation;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CallOutcome> outcome = JsonField.missing();

    @JsonProperty("phase")
    private AuditPhase phase;

    @JsonProperty("protocol_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> protocolVersion = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("record_id")
    private UUID recordId;

    @JsonProperty("repeated")
    private Integer repeated;

    @JsonProperty("required_certifications")
    private List<String> requiredCertifications;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("server")
    private String server;

    @JsonProperty("tool")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tool = JsonField.missing();

    @JsonProperty("upstream_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> upstreamHost = JsonField.missing();

    @JsonProperty("upstream_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> upstreamStatus = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpGatewayCallLog() {}

    private McpGatewayCallLog(Builder builder) {
        this.actsForUserId = builder.actsForUserId;
        this.bodyHmac = builder.bodyHmac;
        this.bytesIn = builder.bytesIn;
        this.bytesOut = builder.bytesOut;
        this.callId = builder.callId;
        this.credential = builder.credential;
        this.dataTags = Utils.copyList(builder.dataTags);
        this.definitionHash = builder.definitionHash;
        this.durationMs = builder.durationMs;
        this.entry = builder.entry;
        this.operation = builder.operation;
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.phase = builder.phase;
        this.protocolVersion = builder.protocolVersion;
        this.reason = builder.reason;
        this.recordId = builder.recordId;
        this.repeated = builder.repeated;
        this.requiredCertifications = Utils.copyList(builder.requiredCertifications);
        this.resourceId = builder.resourceId;
        this.server = builder.server;
        this.tool = builder.tool;
        this.upstreamHost = builder.upstreamHost;
        this.upstreamStatus = builder.upstreamStatus;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpGatewayCallLog}.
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
        builder.actsForUserId = actsForUserId;
        builder.bodyHmac = bodyHmac;
        builder.bytesIn = bytesIn;
        builder.bytesOut = bytesOut;
        builder.callId = callId;
        builder.credential = credential;
        builder.dataTags = Utils.mutableList(dataTags);
        builder.definitionHash = definitionHash;
        builder.durationMs = durationMs;
        builder.entry = entry;
        builder.operation = operation;
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.phase = phase;
        builder.protocolVersion = protocolVersion;
        builder.reason = reason;
        builder.recordId = recordId;
        builder.repeated = repeated;
        builder.requiredCertifications = Utils.mutableList(requiredCertifications);
        builder.resourceId = resourceId;
        builder.server = server;
        builder.tool = tool;
        builder.upstreamHost = upstreamHost;
        builder.upstreamStatus = upstreamStatus;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The user a personal key acts for (<code>users.id</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> actsForUserId() {
        return actsForUserId.asOptional();
    }

    /**
     * HMAC-SHA256 of the forwarded bytes' SHA-256, under the organization's key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bodyHmac() {
        return bodyHmac.asOptional();
    }

    /**
     * The {@code bytes_in} property.
     *
     * @return the value, never null
     */
    public Long bytesIn() {
        return Utils.required(bytesIn, "bytes_in");
    }

    /**
     * The {@code bytes_out} property.
     *
     * @return the value, never null
     */
    public Long bytesOut() {
        return Utils.required(bytesOut, "bytes_out");
    }

    /**
     * The {@code call_id} property.
     *
     * @return the value, never null
     */
    public UUID callId() {
        return Utils.required(callId, "call_id");
    }

    /**
     * The {@code credential} property.
     *
     * @return the value, never null
     */
    public AuditCredential credential() {
        return Utils.required(credential, "credential");
    }

    /**
     * The {@code data_tags} property.
     *
     * @return the value, never null
     */
    public List<String> dataTags() {
        return Utils.required(dataTags, "data_tags");
    }

    /**
     * SHA-256 of the approved tool definition.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> definitionHash() {
        return definitionHash.asOptional();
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
     * The catalog entry the server comes from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entry() {
        return entry.asOptional();
    }

    /**
     * The {@code operation} property.
     *
     * @return the value, never null
     */
    public McpOperation operation() {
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
     * The {@code outcome} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CallOutcome> outcome() {
        return outcome.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public AuditPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code protocol_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> protocolVersion() {
        return protocolVersion.asOptional();
    }

    /**
     * A short machine-readable reason when the call did not succeed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Derived from the organization, the call and the phase: writing the same moment of the same
     * call twice leaves one record.
     *
     * @return the value, never null
     */
    public UUID recordId() {
        return Utils.required(recordId, "record_id");
    }

    /**
     * How many identical refusals the record stands for; 1 otherwise.
     *
     * @return the value, never null
     */
    public Integer repeated() {
        return Utils.required(repeated, "repeated");
    }

    /**
     * The {@code required_certifications} property.
     *
     * @return the value, never null
     */
    public List<String> requiredCertifications() {
        return Utils.required(requiredCertifications, "required_certifications");
    }

    /**
     * <code>&lt;server&gt;</code>, or <code>&lt;server&gt;/&lt;tool&gt;</code>.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code server} property.
     *
     * @return the value, never null
     */
    public String server() {
        return Utils.required(server, "server");
    }

    /**
     * The {@code tool} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tool() {
        return tool.asOptional();
    }

    /**
     * The {@code upstream_host} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> upstreamHost() {
        return upstreamHost.asOptional();
    }

    /**
     * The {@code upstream_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> upstreamStatus() {
        return upstreamStatus.asOptional();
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
        McpGatewayCallLog that = (McpGatewayCallLog) o;
        return Objects.equals(actsForUserId, that.actsForUserId)
                && Objects.equals(bodyHmac, that.bodyHmac)
                && Objects.equals(bytesIn, that.bytesIn)
                && Objects.equals(bytesOut, that.bytesOut)
                && Objects.equals(callId, that.callId)
                && Objects.equals(credential, that.credential)
                && Objects.equals(dataTags, that.dataTags)
                && Objects.equals(definitionHash, that.definitionHash)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(entry, that.entry)
                && Objects.equals(operation, that.operation)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(phase, that.phase)
                && Objects.equals(protocolVersion, that.protocolVersion)
                && Objects.equals(reason, that.reason)
                && Objects.equals(recordId, that.recordId)
                && Objects.equals(repeated, that.repeated)
                && Objects.equals(requiredCertifications, that.requiredCertifications)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(server, that.server)
                && Objects.equals(tool, that.tool)
                && Objects.equals(upstreamHost, that.upstreamHost)
                && Objects.equals(upstreamStatus, that.upstreamStatus)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actsForUserId,
                bodyHmac,
                bytesIn,
                bytesOut,
                callId,
                credential,
                dataTags,
                definitionHash,
                durationMs,
                entry,
                operation,
                organizationId,
                outcome,
                phase,
                protocolVersion,
                reason,
                recordId,
                repeated,
                requiredCertifications,
                resourceId,
                server,
                tool,
                upstreamHost,
                upstreamStatus,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpGatewayCallLog{"
                + "actsForUserId="
                + actsForUserId
                + ", bodyHmac="
                + bodyHmac
                + ", bytesIn="
                + bytesIn
                + ", bytesOut="
                + bytesOut
                + ", callId="
                + callId
                + ", credential="
                + credential
                + ", dataTags="
                + dataTags
                + ", definitionHash="
                + definitionHash
                + ", durationMs="
                + durationMs
                + ", entry="
                + entry
                + ", operation="
                + operation
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", phase="
                + phase
                + ", protocolVersion="
                + protocolVersion
                + ", reason="
                + reason
                + ", recordId="
                + recordId
                + ", repeated="
                + repeated
                + ", requiredCertifications="
                + requiredCertifications
                + ", resourceId="
                + resourceId
                + ", server="
                + server
                + ", tool="
                + tool
                + ", upstreamHost="
                + upstreamHost
                + ", upstreamStatus="
                + upstreamStatus
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpGatewayCallLog}. */
    public static final class Builder {
        private JsonField<UUID> actsForUserId = JsonField.missing();
        private JsonField<String> bodyHmac = JsonField.missing();
        private Long bytesIn;
        private Long bytesOut;
        private UUID callId;
        private AuditCredential credential;
        private List<String> dataTags;
        private JsonField<String> definitionHash = JsonField.missing();
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<String> entry = JsonField.missing();
        private McpOperation operation;
        private UUID organizationId;
        private JsonField<CallOutcome> outcome = JsonField.missing();
        private AuditPhase phase;
        private JsonField<String> protocolVersion = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private UUID recordId;
        private Integer repeated;
        private List<String> requiredCertifications;
        private String resourceId;
        private String server;
        private JsonField<String> tool = JsonField.missing();
        private JsonField<String> upstreamHost = JsonField.missing();
        private JsonField<Integer> upstreamStatus = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The user a personal key acts for (<code>users.id</code>).
         *
         * @param actsForUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actsForUserId(UUID actsForUserId) {
            this.actsForUserId = JsonField.ofNullable(actsForUserId);
            return this;
        }

        /**
         * HMAC-SHA256 of the forwarded bytes' SHA-256, under the organization's key.
         *
         * @param bodyHmac the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bodyHmac(String bodyHmac) {
            this.bodyHmac = JsonField.ofNullable(bodyHmac);
            return this;
        }

        /**
         * The {@code bytes_in} property.
         *
         * @param bytesIn the value
         * @return this builder
         */
        public Builder bytesIn(Long bytesIn) {
            this.bytesIn = bytesIn;
            return this;
        }

        /**
         * The {@code bytes_out} property.
         *
         * @param bytesOut the value
         * @return this builder
         */
        public Builder bytesOut(Long bytesOut) {
            this.bytesOut = bytesOut;
            return this;
        }

        /**
         * The {@code call_id} property.
         *
         * @param callId the value
         * @return this builder
         */
        public Builder callId(UUID callId) {
            this.callId = callId;
            return this;
        }

        /**
         * The {@code credential} property.
         *
         * @param credential the value
         * @return this builder
         */
        public Builder credential(AuditCredential credential) {
            this.credential = credential;
            return this;
        }

        /**
         * The {@code data_tags} property.
         *
         * @param dataTags the value
         * @return this builder
         */
        public Builder dataTags(List<String> dataTags) {
            this.dataTags = Utils.mutableList(dataTags);
            return this;
        }

        /**
         * Adds an item to {@code data_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataTagsItem(String item) {
            if (this.dataTags == null) {
                this.dataTags = new ArrayList<>();
            }
            this.dataTags.add(item);
            return this;
        }

        /**
         * SHA-256 of the approved tool definition.
         *
         * @param definitionHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder definitionHash(String definitionHash) {
            this.definitionHash = JsonField.ofNullable(definitionHash);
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
         * The catalog entry the server comes from.
         *
         * @param entry the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entry(String entry) {
            this.entry = JsonField.ofNullable(entry);
            return this;
        }

        /**
         * The {@code operation} property.
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(McpOperation operation) {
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
         * The {@code outcome} property.
         *
         * @param outcome the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outcome(CallOutcome outcome) {
            this.outcome = JsonField.ofNullable(outcome);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(AuditPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code protocol_version} property.
         *
         * @param protocolVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder protocolVersion(String protocolVersion) {
            this.protocolVersion = JsonField.ofNullable(protocolVersion);
            return this;
        }

        /**
         * A short machine-readable reason when the call did not succeed.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Derived from the organization, the call and the phase: writing the same moment of the
         * same call twice leaves one record.
         *
         * @param recordId the value
         * @return this builder
         */
        public Builder recordId(UUID recordId) {
            this.recordId = recordId;
            return this;
        }

        /**
         * How many identical refusals the record stands for; 1 otherwise.
         *
         * @param repeated the value
         * @return this builder
         */
        public Builder repeated(Integer repeated) {
            this.repeated = repeated;
            return this;
        }

        /**
         * The {@code required_certifications} property.
         *
         * @param requiredCertifications the value
         * @return this builder
         */
        public Builder requiredCertifications(List<String> requiredCertifications) {
            this.requiredCertifications = Utils.mutableList(requiredCertifications);
            return this;
        }

        /**
         * Adds an item to {@code required_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequiredCertificationsItem(String item) {
            if (this.requiredCertifications == null) {
                this.requiredCertifications = new ArrayList<>();
            }
            this.requiredCertifications.add(item);
            return this;
        }

        /**
         * <code>&lt;server&gt;</code>, or <code>&lt;server&gt;/&lt;tool&gt;</code>.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code server} property.
         *
         * @param server the value
         * @return this builder
         */
        public Builder server(String server) {
            this.server = server;
            return this;
        }

        /**
         * The {@code tool} property.
         *
         * @param tool the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = JsonField.ofNullable(tool);
            return this;
        }

        /**
         * The {@code upstream_host} property.
         *
         * @param upstreamHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upstreamHost(String upstreamHost) {
            this.upstreamHost = JsonField.ofNullable(upstreamHost);
            return this;
        }

        /**
         * The {@code upstream_status} property.
         *
         * @param upstreamStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder upstreamStatus(Integer upstreamStatus) {
            this.upstreamStatus = JsonField.ofNullable(upstreamStatus);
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
         * The {@code McpGatewayCallLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpGatewayCallLog build() {
            Utils.checkRequired(bytesIn, "bytes_in");
            Utils.checkRequired(bytesOut, "bytes_out");
            Utils.checkRequired(callId, "call_id");
            Utils.checkRequired(credential, "credential");
            Utils.checkRequired(dataTags, "data_tags");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(recordId, "record_id");
            Utils.checkRequired(repeated, "repeated");
            Utils.checkRequired(requiredCertifications, "required_certifications");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(server, "server");
            return new McpGatewayCallLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpGatewayCallLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpGatewayCallLog fromJson(String json) {
        return Utils.parse(json, McpGatewayCallLog.class);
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
