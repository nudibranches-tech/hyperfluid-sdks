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
 * One of the caller's desktops.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopResponse {
    @JsonProperty("clipboard")
    private Boolean clipboard;

    @JsonProperty("clipboard_opted_out")
    private Boolean clipboardOptedOut;

    @JsonProperty("file_transfer")
    private Boolean fileTransfer;

    @JsonProperty("file_transfer_opted_out")
    private Boolean fileTransferOptedOut;

    @JsonProperty("guest_username")
    private String guestUsername;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("not_ready_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notReadyReason = JsonField.missing();

    @JsonProperty("open_sessions")
    private Integer openSessions;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("transport")
    private VirtualDesktopTransportResponse transport;

    @JsonProperty("virtual_machine_id")
    private UUID virtualMachineId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopResponse() {}

    private VirtualDesktopResponse(Builder builder) {
        this.clipboard = builder.clipboard;
        this.clipboardOptedOut = builder.clipboardOptedOut;
        this.fileTransfer = builder.fileTransfer;
        this.fileTransferOptedOut = builder.fileTransferOptedOut;
        this.guestUsername = builder.guestUsername;
        this.harborId = builder.harborId;
        this.name = builder.name;
        this.notReadyReason = builder.notReadyReason;
        this.openSessions = builder.openSessions;
        this.phase = builder.phase;
        this.ready = builder.ready;
        this.transport = builder.transport;
        this.virtualMachineId = builder.virtualMachineId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopResponse}.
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
        builder.clipboard = clipboard;
        builder.clipboardOptedOut = clipboardOptedOut;
        builder.fileTransfer = fileTransfer;
        builder.fileTransferOptedOut = fileTransferOptedOut;
        builder.guestUsername = guestUsername;
        builder.harborId = harborId;
        builder.name = name;
        builder.notReadyReason = notReadyReason;
        builder.openSessions = openSessions;
        builder.phase = phase;
        builder.ready = ready;
        builder.transport = transport;
        builder.virtualMachineId = virtualMachineId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The desktop was created asking for the clipboard. It does not say what a session gets: see
     * <code>clipboard_opted_out</code>.
     *
     * @return the value, never null
     */
    public Boolean clipboard() {
        return Utils.required(clipboard, "clipboard");
    }

    /**
     * The clipboard is off on this desktop for good, whatever its organization allows. <code>false
     * </code>: the desktop follows its organization's channel rule.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> clipboardOptedOut() {
        return Optional.ofNullable(clipboardOptedOut);
    }

    /**
     * The same for file transfer; see <code>file_transfer_opted_out</code>.
     *
     * @return the value, never null
     */
    public Boolean fileTransfer() {
        return Utils.required(fileTransfer, "file_transfer");
    }

    /**
     * File transfer and the shared folder are off on this desktop for good, whatever its
     * organization allows.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> fileTransferOptedOut() {
        return Optional.ofNullable(fileTransferOptedOut);
    }

    /**
     * The {@code guest_username} property.
     *
     * @return the value, never null
     */
    public String guestUsername() {
        return Utils.required(guestUsername, "guest_username");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Why not: the reason of that condition, or on Bluewarp <code>HostStarting</code>, <code>
     * CodecLoading</code>, <code>CodecUnavailable</code>, <code>SessionStarting</code>, <code>
     * SessionFailed</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> notReadyReason() {
        return notReadyReason.asOptional();
    }

    /**
     * Sessions open now.
     *
     * @return the value, never null
     */
    public Integer openSessions() {
        return Utils.required(openSessions, "open_sessions");
    }

    /**
     * The VM's phase, as the platform last reported it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * Whether a Bluewarp session can be opened now: the platform's readiness verdict, and a host
     * that answers with its encoder and the owner's session running.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code transport} property.
     *
     * @return the value, never null
     */
    public VirtualDesktopTransportResponse transport() {
        return Utils.required(transport, "transport");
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
        VirtualDesktopResponse that = (VirtualDesktopResponse) o;
        return Objects.equals(clipboard, that.clipboard)
                && Objects.equals(clipboardOptedOut, that.clipboardOptedOut)
                && Objects.equals(fileTransfer, that.fileTransfer)
                && Objects.equals(fileTransferOptedOut, that.fileTransferOptedOut)
                && Objects.equals(guestUsername, that.guestUsername)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(name, that.name)
                && Objects.equals(notReadyReason, that.notReadyReason)
                && Objects.equals(openSessions, that.openSessions)
                && Objects.equals(phase, that.phase)
                && Objects.equals(ready, that.ready)
                && Objects.equals(transport, that.transport)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clipboard,
                clipboardOptedOut,
                fileTransfer,
                fileTransferOptedOut,
                guestUsername,
                harborId,
                name,
                notReadyReason,
                openSessions,
                phase,
                ready,
                transport,
                virtualMachineId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopResponse{"
                + "clipboard="
                + clipboard
                + ", clipboardOptedOut="
                + clipboardOptedOut
                + ", fileTransfer="
                + fileTransfer
                + ", fileTransferOptedOut="
                + fileTransferOptedOut
                + ", guestUsername="
                + guestUsername
                + ", harborId="
                + harborId
                + ", name="
                + name
                + ", notReadyReason="
                + notReadyReason
                + ", openSessions="
                + openSessions
                + ", phase="
                + phase
                + ", ready="
                + ready
                + ", transport="
                + transport
                + ", virtualMachineId="
                + virtualMachineId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopResponse}. */
    public static final class Builder {
        private Boolean clipboard;
        private Boolean clipboardOptedOut;
        private Boolean fileTransfer;
        private Boolean fileTransferOptedOut;
        private String guestUsername;
        private UUID harborId;
        private String name;
        private JsonField<String> notReadyReason = JsonField.missing();
        private Integer openSessions;
        private JsonField<String> phase = JsonField.missing();
        private Boolean ready;
        private VirtualDesktopTransportResponse transport;
        private UUID virtualMachineId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The desktop was created asking for the clipboard. It does not say what a session gets:
         * see <code>clipboard_opted_out</code>.
         *
         * @param clipboard the value
         * @return this builder
         */
        public Builder clipboard(Boolean clipboard) {
            this.clipboard = clipboard;
            return this;
        }

        /**
         * The clipboard is off on this desktop for good, whatever its organization allows. <code>
         * false</code>: the desktop follows its organization's channel rule.
         *
         * @param clipboardOptedOut the value
         * @return this builder
         */
        public Builder clipboardOptedOut(Boolean clipboardOptedOut) {
            this.clipboardOptedOut = clipboardOptedOut;
            return this;
        }

        /**
         * The same for file transfer; see <code>file_transfer_opted_out</code>.
         *
         * @param fileTransfer the value
         * @return this builder
         */
        public Builder fileTransfer(Boolean fileTransfer) {
            this.fileTransfer = fileTransfer;
            return this;
        }

        /**
         * File transfer and the shared folder are off on this desktop for good, whatever its
         * organization allows.
         *
         * @param fileTransferOptedOut the value
         * @return this builder
         */
        public Builder fileTransferOptedOut(Boolean fileTransferOptedOut) {
            this.fileTransferOptedOut = fileTransferOptedOut;
            return this;
        }

        /**
         * The {@code guest_username} property.
         *
         * @param guestUsername the value
         * @return this builder
         */
        public Builder guestUsername(String guestUsername) {
            this.guestUsername = guestUsername;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Why not: the reason of that condition, or on Bluewarp <code>HostStarting</code>, <code>
         * CodecLoading</code>, <code>CodecUnavailable</code>, <code>SessionStarting</code>, <code>
         * SessionFailed</code>.
         *
         * @param notReadyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notReadyReason(String notReadyReason) {
            this.notReadyReason = JsonField.ofNullable(notReadyReason);
            return this;
        }

        /**
         * Sessions open now.
         *
         * @param openSessions the value
         * @return this builder
         */
        public Builder openSessions(Integer openSessions) {
            this.openSessions = openSessions;
            return this;
        }

        /**
         * The VM's phase, as the platform last reported it.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * Whether a Bluewarp session can be opened now: the platform's readiness verdict, and a
         * host that answers with its encoder and the owner's session running.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code transport} property.
         *
         * @param transport the value
         * @return this builder
         */
        public Builder transport(VirtualDesktopTransportResponse transport) {
            this.transport = transport;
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
         * The {@code VirtualDesktopResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopResponse build() {
            Utils.checkRequired(clipboard, "clipboard");
            Utils.checkRequired(fileTransfer, "file_transfer");
            Utils.checkRequired(guestUsername, "guest_username");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(openSessions, "open_sessions");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(transport, "transport");
            Utils.checkRequired(virtualMachineId, "virtual_machine_id");
            return new VirtualDesktopResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopResponse fromJson(String json) {
        return Utils.parse(json, VirtualDesktopResponse.class);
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
