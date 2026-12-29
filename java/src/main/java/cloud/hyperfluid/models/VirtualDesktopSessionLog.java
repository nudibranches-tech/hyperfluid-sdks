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
 * Audit payload for one step of a virtual desktop session. The actor is the enclosing request's
 * <code>oauth_id</code>, or the console job's identity for the steps it observes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopSessionLog {
    @JsonProperty("break_glass_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> breakGlassReason = JsonField.missing();

    @JsonProperty("channel_limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualDesktopChannelLimits> channelLimits = JsonField.missing();

    @JsonProperty("client")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> client = JsonField.missing();

    @JsonProperty("clipboard")
    private Boolean clipboard;

    @JsonProperty("duration_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationSeconds = JsonField.missing();

    @JsonProperty("end_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VirtualDesktopEndReason> endReason = JsonField.missing();

    @JsonProperty("file_transfer")
    private Boolean fileTransfer;

    @JsonProperty("grants")
    private List<String> grants;

    @JsonProperty("guest_username")
    private String guestUsername;

    @JsonProperty("host_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hostReason = JsonField.missing();

    @JsonProperty("phase")
    private VirtualDesktopSessionPhase phase;

    @JsonProperty("recording")
    private Boolean recording;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("revoke_check")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revokeCheck = JsonField.missing();

    @JsonProperty("session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> sessionId = JsonField.missing();

    @JsonProperty("transport")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> transport = JsonField.missing();

    @JsonProperty("virtual_machine_id")
    private UUID virtualMachineId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopSessionLog() {}

    private VirtualDesktopSessionLog(Builder builder) {
        this.breakGlassReason = builder.breakGlassReason;
        this.channelLimits = builder.channelLimits;
        this.client = builder.client;
        this.clipboard = builder.clipboard;
        this.durationSeconds = builder.durationSeconds;
        this.endReason = builder.endReason;
        this.fileTransfer = builder.fileTransfer;
        this.grants = Utils.copyList(builder.grants);
        this.guestUsername = builder.guestUsername;
        this.hostReason = builder.hostReason;
        this.phase = builder.phase;
        this.recording = builder.recording;
        this.resourceId = builder.resourceId;
        this.revokeCheck = builder.revokeCheck;
        this.sessionId = builder.sessionId;
        this.transport = builder.transport;
        this.virtualMachineId = builder.virtualMachineId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopSessionLog}.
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
        builder.breakGlassReason = breakGlassReason;
        builder.channelLimits = channelLimits;
        builder.client = client;
        builder.clipboard = clipboard;
        builder.durationSeconds = durationSeconds;
        builder.endReason = endReason;
        builder.fileTransfer = fileTransfer;
        builder.grants = Utils.mutableList(grants);
        builder.guestUsername = guestUsername;
        builder.hostReason = hostReason;
        builder.phase = phase;
        builder.recording = recording;
        builder.resourceId = resourceId;
        builder.revokeCheck = revokeCheck;
        builder.sessionId = sessionId;
        builder.transport = transport;
        builder.virtualMachineId = virtualMachineId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The reason the caller gave. <code>break_glass</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> breakGlassReason() {
        return breakGlassReason.asOptional();
    }

    /**
     * The {@code channel_limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VirtualDesktopChannelLimits> channelLimits() {
        return channelLimits.asOptional();
    }

    /**
     * The client kind of a Bluewarp session (<code>web</code>). Absent on RDP.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> client() {
        return client.asOptional();
    }

    /**
     * The clipboard channel was allowed for this session.
     *
     * @return the value, never null
     */
    public Boolean clipboard() {
        return Utils.required(clipboard, "clipboard");
    }

    /**
     * Seconds the session ran. <code>ended</code> only.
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
    public Optional<VirtualDesktopEndReason> endReason() {
        return endReason.asOptional();
    }

    /**
     * The file-transfer channel was allowed for this session.
     *
     * @return the value, never null
     */
    public Boolean fileTransfer() {
        return Utils.required(fileTransfer, "file_transfer");
    }

    /**
     * The session's grants: <code>view</code>, <code>control</code> and the channel grants (<code>
     * clipboard_to_host</code>, <code>file_from_host</code>, <code>audio_out</code>, <code>
     * drive_to_host</code>…). Absent on older entries and on RDP.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> grants() {
        return Optional.ofNullable(grants);
    }

    /**
     * The guest account the session logs in as.
     *
     * @return the value, never null
     */
    public String guestUsername() {
        return Utils.required(guestUsername, "guest_username");
    }

    /**
     * The host's own end reason, from its events (<code>client_closed</code>, <code>lease_expired
     * </code>, <code>hard_end</code>, <code>terminated</code>, <code>taken_over</code>, <code>
     * host_shutdown</code>). Bluewarp <code>ended</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hostReason() {
        return hostReason.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public VirtualDesktopSessionPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The session is recorded. Always <code>false</code> in v1: no recorder exists.
     *
     * @return the value, never null
     */
    public Boolean recording() {
        return Utils.required(recording, "recording");
    }

    /**
     * <code>&lt;harbor slug&gt;/&lt;virtual machine id&gt;</code>, the VM's HRN path, named <code>
     * resource_id</code> so the audit-log API's existing <code>
     * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The refusal code that revoked the session (a mint refusal code, or <code>DESTINATION_MISMATCH
     * </code>, <code>UNTRACKED</code>, <code>OWNER_NOT_MEMBER</code>, <code>GATEWAY_UNAVAILABLE
     * </code>, <code>TRANSPORT_FORBIDDEN</code>, <code>IDENTITY_MISMATCH</code>). <code>ended
     * </code> with <code>revoked</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revokeCheck() {
        return revokeCheck.asOptional();
    }

    /**
     * The session id (the token's <code>jti</code>). Absent for <code>break_glass</code>, which is
     * not a desktop session.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> sessionId() {
        return sessionId.asOptional();
    }

    /**
     * The {@code transport} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesktopTransport> transport() {
        return transport.asOptional();
    }

    /**
     * The {@code virtual_machine_id} property.
     *
     * @return the value, never null
     */
    public UUID virtualMachineId() {
        return Utils.required(virtualMachineId, "virtual_machine_id");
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
        VirtualDesktopSessionLog that = (VirtualDesktopSessionLog) o;
        return Objects.equals(breakGlassReason, that.breakGlassReason)
                && Objects.equals(channelLimits, that.channelLimits)
                && Objects.equals(client, that.client)
                && Objects.equals(clipboard, that.clipboard)
                && Objects.equals(durationSeconds, that.durationSeconds)
                && Objects.equals(endReason, that.endReason)
                && Objects.equals(fileTransfer, that.fileTransfer)
                && Objects.equals(grants, that.grants)
                && Objects.equals(guestUsername, that.guestUsername)
                && Objects.equals(hostReason, that.hostReason)
                && Objects.equals(phase, that.phase)
                && Objects.equals(recording, that.recording)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(revokeCheck, that.revokeCheck)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(transport, that.transport)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                breakGlassReason,
                channelLimits,
                client,
                clipboard,
                durationSeconds,
                endReason,
                fileTransfer,
                grants,
                guestUsername,
                hostReason,
                phase,
                recording,
                resourceId,
                revokeCheck,
                sessionId,
                transport,
                virtualMachineId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopSessionLog{"
                + "breakGlassReason="
                + breakGlassReason
                + ", channelLimits="
                + channelLimits
                + ", client="
                + client
                + ", clipboard="
                + clipboard
                + ", durationSeconds="
                + durationSeconds
                + ", endReason="
                + endReason
                + ", fileTransfer="
                + fileTransfer
                + ", grants="
                + grants
                + ", guestUsername="
                + guestUsername
                + ", hostReason="
                + hostReason
                + ", phase="
                + phase
                + ", recording="
                + recording
                + ", resourceId="
                + resourceId
                + ", revokeCheck="
                + revokeCheck
                + ", sessionId="
                + sessionId
                + ", transport="
                + transport
                + ", virtualMachineId="
                + virtualMachineId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopSessionLog}. */
    public static final class Builder {
        private JsonField<String> breakGlassReason = JsonField.missing();
        private JsonField<VirtualDesktopChannelLimits> channelLimits = JsonField.missing();
        private JsonField<String> client = JsonField.missing();
        private Boolean clipboard;
        private JsonField<Long> durationSeconds = JsonField.missing();
        private JsonField<VirtualDesktopEndReason> endReason = JsonField.missing();
        private Boolean fileTransfer;
        private List<String> grants;
        private String guestUsername;
        private JsonField<String> hostReason = JsonField.missing();
        private VirtualDesktopSessionPhase phase;
        private Boolean recording;
        private String resourceId;
        private JsonField<String> revokeCheck = JsonField.missing();
        private JsonField<UUID> sessionId = JsonField.missing();
        private JsonField<DesktopTransport> transport = JsonField.missing();
        private UUID virtualMachineId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The reason the caller gave. <code>break_glass</code> only.
         *
         * @param breakGlassReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder breakGlassReason(String breakGlassReason) {
            this.breakGlassReason = JsonField.ofNullable(breakGlassReason);
            return this;
        }

        /**
         * The {@code channel_limits} property.
         *
         * @param channelLimits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder channelLimits(VirtualDesktopChannelLimits channelLimits) {
            this.channelLimits = JsonField.ofNullable(channelLimits);
            return this;
        }

        /**
         * The client kind of a Bluewarp session (<code>web</code>). Absent on RDP.
         *
         * @param client the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder client(String client) {
            this.client = JsonField.ofNullable(client);
            return this;
        }

        /**
         * The clipboard channel was allowed for this session.
         *
         * @param clipboard the value
         * @return this builder
         */
        public Builder clipboard(Boolean clipboard) {
            this.clipboard = clipboard;
            return this;
        }

        /**
         * Seconds the session ran. <code>ended</code> only.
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
        public Builder endReason(VirtualDesktopEndReason endReason) {
            this.endReason = JsonField.ofNullable(endReason);
            return this;
        }

        /**
         * The file-transfer channel was allowed for this session.
         *
         * @param fileTransfer the value
         * @return this builder
         */
        public Builder fileTransfer(Boolean fileTransfer) {
            this.fileTransfer = fileTransfer;
            return this;
        }

        /**
         * The session's grants: <code>view</code>, <code>control</code> and the channel grants (
         * <code>clipboard_to_host</code>, <code>file_from_host</code>, <code>audio_out</code>,
         * <code>drive_to_host</code>…). Absent on older entries and on RDP.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<String> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(String item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * The guest account the session logs in as.
         *
         * @param guestUsername the value
         * @return this builder
         */
        public Builder guestUsername(String guestUsername) {
            this.guestUsername = guestUsername;
            return this;
        }

        /**
         * The host's own end reason, from its events (<code>client_closed</code>, <code>
         * lease_expired</code>, <code>hard_end</code>, <code>terminated</code>, <code>taken_over
         * </code>, <code>host_shutdown</code>). Bluewarp <code>ended</code> only.
         *
         * @param hostReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hostReason(String hostReason) {
            this.hostReason = JsonField.ofNullable(hostReason);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(VirtualDesktopSessionPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The session is recorded. Always <code>false</code> in v1: no recorder exists.
         *
         * @param recording the value
         * @return this builder
         */
        public Builder recording(Boolean recording) {
            this.recording = recording;
            return this;
        }

        /**
         * <code>&lt;harbor slug&gt;/&lt;virtual machine id&gt;</code>, the VM's HRN path, named
         * <code>resource_id</code> so the audit-log API's existing <code>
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
         * The refusal code that revoked the session (a mint refusal code, or <code>
         * DESTINATION_MISMATCH</code>, <code>UNTRACKED</code>, <code>OWNER_NOT_MEMBER</code>,
         * <code>GATEWAY_UNAVAILABLE</code>, <code>TRANSPORT_FORBIDDEN</code>, <code>
         * IDENTITY_MISMATCH</code>). <code>ended</code> with <code>revoked</code> only.
         *
         * @param revokeCheck the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revokeCheck(String revokeCheck) {
            this.revokeCheck = JsonField.ofNullable(revokeCheck);
            return this;
        }

        /**
         * The session id (the token's <code>jti</code>). Absent for <code>break_glass</code>, which
         * is not a desktop session.
         *
         * @param sessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = JsonField.ofNullable(sessionId);
            return this;
        }

        /**
         * The {@code transport} property.
         *
         * @param transport the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder transport(DesktopTransport transport) {
            this.transport = JsonField.ofNullable(transport);
            return this;
        }

        /**
         * The {@code virtual_machine_id} property.
         *
         * @param virtualMachineId the value
         * @return this builder
         */
        public Builder virtualMachineId(UUID virtualMachineId) {
            this.virtualMachineId = virtualMachineId;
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
         * The {@code VirtualDesktopSessionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopSessionLog build() {
            Utils.checkRequired(clipboard, "clipboard");
            Utils.checkRequired(fileTransfer, "file_transfer");
            Utils.checkRequired(guestUsername, "guest_username");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(recording, "recording");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(virtualMachineId, "virtual_machine_id");
            return new VirtualDesktopSessionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopSessionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopSessionLog fromJson(String json) {
        return Utils.parse(json, VirtualDesktopSessionLog.class);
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
