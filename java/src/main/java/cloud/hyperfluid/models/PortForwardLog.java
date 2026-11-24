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
 * Audit payload for one row of a port-forward session (ADR-0062). The actor is the enclosing
 * request's <code>oauth_id</code> (the caller's Keycloak subject).
 *
 * <p>The bytes relayed are never captured, only counted. <code>invocation_id</code> and <code>
 * user_agent</code> come from the client and are untrusted: grouping and display only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PortForwardLog {
    @JsonProperty("bytes_from_guest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesFromGuest = JsonField.missing();

    @JsonProperty("bytes_to_guest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesToGuest = JsonField.missing();

    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("container_port")
    private Integer containerPort;

    @JsonProperty("duration_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationSeconds = JsonField.missing();

    @JsonProperty("end_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PortForwardEndReason> endReason = JsonField.missing();

    @JsonProperty("harbor_slug")
    private String harborSlug;

    @JsonProperty("invocation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> invocationId = JsonField.missing();

    @JsonProperty("phase")
    private PortForwardPhase phase;

    @JsonProperty("port_name")
    private String portName;

    @JsonProperty("principal_kind")
    private PortForwardPrincipalKind principalKind;

    @JsonProperty("relay_boot_id")
    private UUID relayBootId;

    @JsonProperty("relay_replica")
    private String relayReplica;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("session_id")
    private UUID sessionId;

    @JsonProperty("target_id")
    private UUID targetId;

    @JsonProperty("target_kind")
    private String targetKind;

    @JsonProperty("token_refreshes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tokenRefreshes = JsonField.missing();

    @JsonProperty("user_agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userAgent = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PortForwardLog() {}

    private PortForwardLog(Builder builder) {
        this.bytesFromGuest = builder.bytesFromGuest;
        this.bytesToGuest = builder.bytesToGuest;
        this.clientId = builder.clientId;
        this.containerPort = builder.containerPort;
        this.durationSeconds = builder.durationSeconds;
        this.endReason = builder.endReason;
        this.harborSlug = builder.harborSlug;
        this.invocationId = builder.invocationId;
        this.phase = builder.phase;
        this.portName = builder.portName;
        this.principalKind = builder.principalKind;
        this.relayBootId = builder.relayBootId;
        this.relayReplica = builder.relayReplica;
        this.resourceId = builder.resourceId;
        this.serviceAccountId = builder.serviceAccountId;
        this.sessionId = builder.sessionId;
        this.targetId = builder.targetId;
        this.targetKind = builder.targetKind;
        this.tokenRefreshes = builder.tokenRefreshes;
        this.userAgent = builder.userAgent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PortForwardLog}.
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
        builder.bytesFromGuest = bytesFromGuest;
        builder.bytesToGuest = bytesToGuest;
        builder.clientId = clientId;
        builder.containerPort = containerPort;
        builder.durationSeconds = durationSeconds;
        builder.endReason = endReason;
        builder.harborSlug = harborSlug;
        builder.invocationId = invocationId;
        builder.phase = phase;
        builder.portName = portName;
        builder.principalKind = principalKind;
        builder.relayBootId = relayBootId;
        builder.relayReplica = relayReplica;
        builder.resourceId = resourceId;
        builder.serviceAccountId = serviceAccountId;
        builder.sessionId = sessionId;
        builder.targetId = targetId;
        builder.targetKind = targetKind;
        builder.tokenRefreshes = tokenRefreshes;
        builder.userAgent = userAgent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bytes_from_guest} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesFromGuest() {
        return bytesFromGuest.asOptional();
    }

    /**
     * The {@code bytes_to_guest} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesToGuest() {
        return bytesToGuest.asOptional();
    }

    /**
     * The service account's Keycloak client id, for a service account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * The {@code container_port} property.
     *
     * @return the value, never null
     */
    public Integer containerPort() {
        return Utils.required(containerPort, "container_port");
    }

    /**
     * <code>active</code> (so far) and <code>closed</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationSeconds() {
        return durationSeconds.asOptional();
    }

    /**
     * The {@code end_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PortForwardEndReason> endReason() {
        return endReason.asOptional();
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, never null
     */
    public String harborSlug() {
        return Utils.required(harborSlug, "harbor_slug");
    }

    /**
     * The <code>hfctl</code> invocation that opened the session (client header).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> invocationId() {
        return invocationId.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public PortForwardPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code port_name} property.
     *
     * @return the value, never null
     */
    public String portName() {
        return Utils.required(portName, "port_name");
    }

    /**
     * The {@code principal_kind} property.
     *
     * @return the value, never null
     */
    public PortForwardPrincipalKind principalKind() {
        return Utils.required(principalKind, "principal_kind");
    }

    /**
     * One id per relay process.
     *
     * @return the value, never null
     */
    public UUID relayBootId() {
        return Utils.required(relayBootId, "relay_boot_id");
    }

    /**
     * The relay pod's name.
     *
     * @return the value, never null
     */
    public String relayReplica() {
        return Utils.required(relayReplica, "relay_replica");
    }

    /**
     * <code>&lt;harbor_slug&gt;/&lt;target_id&gt;</code>, the target's HRN path, named <code>
     * resource_id</code> so the audit-log API's existing <code>
     * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The service account's console id, for a service account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * The server-side session id (UUID v7).
     *
     * @return the value, never null
     */
    public UUID sessionId() {
        return Utils.required(sessionId, "session_id");
    }

    /**
     * The {@code target_id} property.
     *
     * @return the value, never null
     */
    public UUID targetId() {
        return Utils.required(targetId, "target_id");
    }

    /**
     * <code>virtual_machine</code> in tranche T1.
     *
     * @return the value, never null
     */
    public String targetKind() {
        return Utils.required(targetKind, "target_kind");
    }

    /**
     * The {@code token_refreshes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tokenRefreshes() {
        return tokenRefreshes.asOptional();
    }

    /**
     * <code>opened</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userAgent() {
        return userAgent.asOptional();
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
        PortForwardLog that = (PortForwardLog) o;
        return Objects.equals(bytesFromGuest, that.bytesFromGuest)
                && Objects.equals(bytesToGuest, that.bytesToGuest)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(containerPort, that.containerPort)
                && Objects.equals(durationSeconds, that.durationSeconds)
                && Objects.equals(endReason, that.endReason)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(invocationId, that.invocationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(portName, that.portName)
                && Objects.equals(principalKind, that.principalKind)
                && Objects.equals(relayBootId, that.relayBootId)
                && Objects.equals(relayReplica, that.relayReplica)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(targetId, that.targetId)
                && Objects.equals(targetKind, that.targetKind)
                && Objects.equals(tokenRefreshes, that.tokenRefreshes)
                && Objects.equals(userAgent, that.userAgent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bytesFromGuest,
                bytesToGuest,
                clientId,
                containerPort,
                durationSeconds,
                endReason,
                harborSlug,
                invocationId,
                phase,
                portName,
                principalKind,
                relayBootId,
                relayReplica,
                resourceId,
                serviceAccountId,
                sessionId,
                targetId,
                targetKind,
                tokenRefreshes,
                userAgent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PortForwardLog{"
                + "bytesFromGuest="
                + bytesFromGuest
                + ", bytesToGuest="
                + bytesToGuest
                + ", clientId="
                + clientId
                + ", containerPort="
                + containerPort
                + ", durationSeconds="
                + durationSeconds
                + ", endReason="
                + endReason
                + ", harborSlug="
                + harborSlug
                + ", invocationId="
                + invocationId
                + ", phase="
                + phase
                + ", portName="
                + portName
                + ", principalKind="
                + principalKind
                + ", relayBootId="
                + relayBootId
                + ", relayReplica="
                + relayReplica
                + ", resourceId="
                + resourceId
                + ", serviceAccountId="
                + serviceAccountId
                + ", sessionId="
                + sessionId
                + ", targetId="
                + targetId
                + ", targetKind="
                + targetKind
                + ", tokenRefreshes="
                + tokenRefreshes
                + ", userAgent="
                + userAgent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PortForwardLog}. */
    public static final class Builder {
        private JsonField<Long> bytesFromGuest = JsonField.missing();
        private JsonField<Long> bytesToGuest = JsonField.missing();
        private JsonField<String> clientId = JsonField.missing();
        private Integer containerPort;
        private JsonField<Long> durationSeconds = JsonField.missing();
        private JsonField<PortForwardEndReason> endReason = JsonField.missing();
        private String harborSlug;
        private JsonField<String> invocationId = JsonField.missing();
        private PortForwardPhase phase;
        private String portName;
        private PortForwardPrincipalKind principalKind;
        private UUID relayBootId;
        private String relayReplica;
        private String resourceId;
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private UUID sessionId;
        private UUID targetId;
        private String targetKind;
        private JsonField<Integer> tokenRefreshes = JsonField.missing();
        private JsonField<String> userAgent = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bytes_from_guest} property.
         *
         * @param bytesFromGuest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesFromGuest(Long bytesFromGuest) {
            this.bytesFromGuest = JsonField.ofNullable(bytesFromGuest);
            return this;
        }

        /**
         * The {@code bytes_to_guest} property.
         *
         * @param bytesToGuest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesToGuest(Long bytesToGuest) {
            this.bytesToGuest = JsonField.ofNullable(bytesToGuest);
            return this;
        }

        /**
         * The service account's Keycloak client id, for a service account.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * The {@code container_port} property.
         *
         * @param containerPort the value
         * @return this builder
         */
        public Builder containerPort(Integer containerPort) {
            this.containerPort = containerPort;
            return this;
        }

        /**
         * <code>active</code> (so far) and <code>closed</code>.
         *
         * @param durationSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationSeconds(Long durationSeconds) {
            this.durationSeconds = JsonField.ofNullable(durationSeconds);
            return this;
        }

        /**
         * The {@code end_reason} property.
         *
         * @param endReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endReason(PortForwardEndReason endReason) {
            this.endReason = JsonField.ofNullable(endReason);
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = harborSlug;
            return this;
        }

        /**
         * The <code>hfctl</code> invocation that opened the session (client header).
         *
         * @param invocationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder invocationId(String invocationId) {
            this.invocationId = JsonField.ofNullable(invocationId);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(PortForwardPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code port_name} property.
         *
         * @param portName the value
         * @return this builder
         */
        public Builder portName(String portName) {
            this.portName = portName;
            return this;
        }

        /**
         * The {@code principal_kind} property.
         *
         * @param principalKind the value
         * @return this builder
         */
        public Builder principalKind(PortForwardPrincipalKind principalKind) {
            this.principalKind = principalKind;
            return this;
        }

        /**
         * One id per relay process.
         *
         * @param relayBootId the value
         * @return this builder
         */
        public Builder relayBootId(UUID relayBootId) {
            this.relayBootId = relayBootId;
            return this;
        }

        /**
         * The relay pod's name.
         *
         * @param relayReplica the value
         * @return this builder
         */
        public Builder relayReplica(String relayReplica) {
            this.relayReplica = relayReplica;
            return this;
        }

        /**
         * <code>&lt;harbor_slug&gt;/&lt;target_id&gt;</code>, the target's HRN path, named <code>
         * resource_id</code> so the audit-log API's existing <code>
         * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The service account's console id, for a service account.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * The server-side session id (UUID v7).
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * The {@code target_id} property.
         *
         * @param targetId the value
         * @return this builder
         */
        public Builder targetId(UUID targetId) {
            this.targetId = targetId;
            return this;
        }

        /**
         * <code>virtual_machine</code> in tranche T1.
         *
         * @param targetKind the value
         * @return this builder
         */
        public Builder targetKind(String targetKind) {
            this.targetKind = targetKind;
            return this;
        }

        /**
         * The {@code token_refreshes} property.
         *
         * @param tokenRefreshes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenRefreshes(Integer tokenRefreshes) {
            this.tokenRefreshes = JsonField.ofNullable(tokenRefreshes);
            return this;
        }

        /**
         * <code>opened</code> only.
         *
         * @param userAgent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userAgent(String userAgent) {
            this.userAgent = JsonField.ofNullable(userAgent);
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
         * The {@code PortForwardLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PortForwardLog build() {
            Utils.checkRequired(containerPort, "container_port");
            Utils.checkRequired(harborSlug, "harbor_slug");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(portName, "port_name");
            Utils.checkRequired(principalKind, "principal_kind");
            Utils.checkRequired(relayBootId, "relay_boot_id");
            Utils.checkRequired(relayReplica, "relay_replica");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(targetId, "target_id");
            Utils.checkRequired(targetKind, "target_kind");
            return new PortForwardLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code PortForwardLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PortForwardLog fromJson(String json) {
        return Utils.parse(json, PortForwardLog.class);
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
