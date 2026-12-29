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
 * The desktop block of a virtual machine response.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineDesktopResponse {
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

    @JsonProperty("not_ready_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notReadyReason = JsonField.missing();

    @JsonProperty("owner_is_member")
    private Boolean ownerIsMember;

    @JsonProperty("owner_user_id")
    private UUID ownerUserId;

    @JsonProperty("ready")
    private Boolean ready;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineDesktopResponse() {}

    private VirtualMachineDesktopResponse(Builder builder) {
        this.clipboard = builder.clipboard;
        this.clipboardOptedOut = builder.clipboardOptedOut;
        this.fileTransfer = builder.fileTransfer;
        this.fileTransferOptedOut = builder.fileTransferOptedOut;
        this.guestUsername = builder.guestUsername;
        this.notReadyReason = builder.notReadyReason;
        this.ownerIsMember = builder.ownerIsMember;
        this.ownerUserId = builder.ownerUserId;
        this.ready = builder.ready;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineDesktopResponse}.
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
        builder.notReadyReason = notReadyReason;
        builder.ownerIsMember = ownerIsMember;
        builder.ownerUserId = ownerUserId;
        builder.ready = ready;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The desktop was created asking for the clipboard. It does not say what a session gets: the
     * organization's channel rule decides, and <code>clipboard_opted_out</code> turns it off on
     * this desktop.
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
     * organization allows. <code>false</code>: the desktop follows its organization's channel rule.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> fileTransferOptedOut() {
        return Optional.ofNullable(fileTransferOptedOut);
    }

    /**
     * The guest account the owner logs into.
     *
     * @return the value, never null
     */
    public String guestUsername() {
        return Utils.required(guestUsername, "guest_username");
    }

    /**
     * That condition's reason while it is not <code>True</code>; absent when ready or when the
     * platform has not reported the condition yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> notReadyReason() {
        return notReadyReason.asOptional();
    }

    /**
     * Whether the owner is still a member of the organization. A desktop whose owner left is
     * stopped and its password rotated; nobody inherits it.
     *
     * @return the value, never null
     */
    public Boolean ownerIsMember() {
        return Utils.required(ownerIsMember, "owner_is_member");
    }

    /**
     * The owner's OIDC <code>sub</code>: the only identity a session can be opened for.
     *
     * @return the value, never null
     */
    public UUID ownerUserId() {
        return Utils.required(ownerUserId, "owner_user_id");
    }

    /**
     * Whether a session can be opened: the readiness condition of the transport the desktop runs on
     * is <code>True</code> (<code>BluewarpReady</code> on a desktop whose effective transport is
     * Bluewarp, <code>DesktopReady</code> otherwise).
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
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
        VirtualMachineDesktopResponse that = (VirtualMachineDesktopResponse) o;
        return Objects.equals(clipboard, that.clipboard)
                && Objects.equals(clipboardOptedOut, that.clipboardOptedOut)
                && Objects.equals(fileTransfer, that.fileTransfer)
                && Objects.equals(fileTransferOptedOut, that.fileTransferOptedOut)
                && Objects.equals(guestUsername, that.guestUsername)
                && Objects.equals(notReadyReason, that.notReadyReason)
                && Objects.equals(ownerIsMember, that.ownerIsMember)
                && Objects.equals(ownerUserId, that.ownerUserId)
                && Objects.equals(ready, that.ready)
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
                notReadyReason,
                ownerIsMember,
                ownerUserId,
                ready,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineDesktopResponse{"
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
                + ", notReadyReason="
                + notReadyReason
                + ", ownerIsMember="
                + ownerIsMember
                + ", ownerUserId="
                + ownerUserId
                + ", ready="
                + ready
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineDesktopResponse}. */
    public static final class Builder {
        private Boolean clipboard;
        private Boolean clipboardOptedOut;
        private Boolean fileTransfer;
        private Boolean fileTransferOptedOut;
        private String guestUsername;
        private JsonField<String> notReadyReason = JsonField.missing();
        private Boolean ownerIsMember;
        private UUID ownerUserId;
        private Boolean ready;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The desktop was created asking for the clipboard. It does not say what a session gets:
         * the organization's channel rule decides, and <code>clipboard_opted_out</code> turns it
         * off on this desktop.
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
         * organization allows. <code>false</code>: the desktop follows its organization's channel
         * rule.
         *
         * @param fileTransferOptedOut the value
         * @return this builder
         */
        public Builder fileTransferOptedOut(Boolean fileTransferOptedOut) {
            this.fileTransferOptedOut = fileTransferOptedOut;
            return this;
        }

        /**
         * The guest account the owner logs into.
         *
         * @param guestUsername the value
         * @return this builder
         */
        public Builder guestUsername(String guestUsername) {
            this.guestUsername = guestUsername;
            return this;
        }

        /**
         * That condition's reason while it is not <code>True</code>; absent when ready or when the
         * platform has not reported the condition yet.
         *
         * @param notReadyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notReadyReason(String notReadyReason) {
            this.notReadyReason = JsonField.ofNullable(notReadyReason);
            return this;
        }

        /**
         * Whether the owner is still a member of the organization. A desktop whose owner left is
         * stopped and its password rotated; nobody inherits it.
         *
         * @param ownerIsMember the value
         * @return this builder
         */
        public Builder ownerIsMember(Boolean ownerIsMember) {
            this.ownerIsMember = ownerIsMember;
            return this;
        }

        /**
         * The owner's OIDC <code>sub</code>: the only identity a session can be opened for.
         *
         * @param ownerUserId the value
         * @return this builder
         */
        public Builder ownerUserId(UUID ownerUserId) {
            this.ownerUserId = ownerUserId;
            return this;
        }

        /**
         * Whether a session can be opened: the readiness condition of the transport the desktop
         * runs on is <code>True</code> (<code>BluewarpReady</code> on a desktop whose effective
         * transport is Bluewarp, <code>DesktopReady</code> otherwise).
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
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
         * The {@code VirtualMachineDesktopResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineDesktopResponse build() {
            Utils.checkRequired(clipboard, "clipboard");
            Utils.checkRequired(fileTransfer, "file_transfer");
            Utils.checkRequired(guestUsername, "guest_username");
            Utils.checkRequired(ownerIsMember, "owner_is_member");
            Utils.checkRequired(ownerUserId, "owner_user_id");
            Utils.checkRequired(ready, "ready");
            return new VirtualMachineDesktopResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineDesktopResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineDesktopResponse fromJson(String json) {
        return Utils.parse(json, VirtualMachineDesktopResponse.class);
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
