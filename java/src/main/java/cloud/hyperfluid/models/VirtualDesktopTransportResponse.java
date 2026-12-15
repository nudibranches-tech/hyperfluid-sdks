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

/**
 * The transport of a desktop.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopTransportResponse {
    @JsonProperty("bluewarp_allowed")
    private Boolean bluewarpAllowed;

    @JsonProperty("bluewarp_available")
    private Boolean bluewarpAvailable;

    @JsonProperty("bluewarp_ready")
    private Boolean bluewarpReady;

    @JsonProperty("configured")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> configured = JsonField.missing();

    @JsonProperty("default")
    private DesktopTransport default_;

    @JsonProperty("effective")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> effective = JsonField.missing();

    @JsonProperty("host_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BluewarpHostState> hostState = JsonField.missing();

    @JsonProperty("not_ready_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notReadyReason = JsonField.missing();

    @JsonProperty("pending")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> pending = JsonField.missing();

    @JsonProperty("rdp_allowed")
    private Boolean rdpAllowed;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopTransportResponse() {}

    private VirtualDesktopTransportResponse(Builder builder) {
        this.bluewarpAllowed = builder.bluewarpAllowed;
        this.bluewarpAvailable = builder.bluewarpAvailable;
        this.bluewarpReady = builder.bluewarpReady;
        this.configured = builder.configured;
        this.default_ = builder.default_;
        this.effective = builder.effective;
        this.hostState = builder.hostState;
        this.notReadyReason = builder.notReadyReason;
        this.pending = builder.pending;
        this.rdpAllowed = builder.rdpAllowed;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopTransportResponse}.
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
        builder.bluewarpAllowed = bluewarpAllowed;
        builder.bluewarpAvailable = bluewarpAvailable;
        builder.bluewarpReady = bluewarpReady;
        builder.configured = configured;
        builder.default_ = default_;
        builder.effective = effective;
        builder.hostState = hostState;
        builder.notReadyReason = notReadyReason;
        builder.pending = pending;
        builder.rdpAllowed = rdpAllowed;
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bluewarp_allowed} property.
     *
     * @return the value, never null
     */
    public Boolean bluewarpAllowed() {
        return Utils.required(bluewarpAllowed, "bluewarp_allowed");
    }

    /**
     * The install has a usable Bluewarp configuration (whatever the organization's rule says): the
     * page offers the transport setting only then (on an install without Bluewarp every desktop
     * runs RDP and the transport <code>PUT</code> answers <code>DESKTOP_BLUEWARP_UNAVAILABLE</code>
     * ).
     *
     * @return the value, never null
     */
    public Boolean bluewarpAvailable() {
        return Utils.required(bluewarpAvailable, "bluewarp_available");
    }

    /**
     * The operator's <code>BluewarpReady</code> condition is <code>True</code>.
     *
     * @return the value, never null
     */
    public Boolean bluewarpReady() {
        return Utils.required(bluewarpReady, "bluewarp_ready");
    }

    /**
     * The {@code configured} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesktopTransport> configured() {
        return configured.asOptional();
    }

    /**
     * The {@code default} property.
     *
     * @return the value, never null
     */
    public DesktopTransport default_() {
        return Utils.required(default_, "default");
    }

    /**
     * The {@code effective} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesktopTransport> effective() {
        return effective.asOptional();
    }

    /**
     * The {@code host_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BluewarpHostState> hostState() {
        return hostState.asOptional();
    }

    /**
     * Its reason while it is not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> notReadyReason() {
        return notReadyReason.asOptional();
    }

    /**
     * The {@code pending} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesktopTransport> pending() {
        return pending.asOptional();
    }

    /**
     * The {@code rdp_allowed} property.
     *
     * @return the value, never null
     */
    public Boolean rdpAllowed() {
        return Utils.required(rdpAllowed, "rdp_allowed");
    }

    /**
     * Why (<code>Override</code>, <code>Default</code>, <code>NotAllowed</code>, <code>
     * BluewarpNotConfigured</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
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
        VirtualDesktopTransportResponse that = (VirtualDesktopTransportResponse) o;
        return Objects.equals(bluewarpAllowed, that.bluewarpAllowed)
                && Objects.equals(bluewarpAvailable, that.bluewarpAvailable)
                && Objects.equals(bluewarpReady, that.bluewarpReady)
                && Objects.equals(configured, that.configured)
                && Objects.equals(default_, that.default_)
                && Objects.equals(effective, that.effective)
                && Objects.equals(hostState, that.hostState)
                && Objects.equals(notReadyReason, that.notReadyReason)
                && Objects.equals(pending, that.pending)
                && Objects.equals(rdpAllowed, that.rdpAllowed)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bluewarpAllowed,
                bluewarpAvailable,
                bluewarpReady,
                configured,
                default_,
                effective,
                hostState,
                notReadyReason,
                pending,
                rdpAllowed,
                reason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopTransportResponse{"
                + "bluewarpAllowed="
                + bluewarpAllowed
                + ", bluewarpAvailable="
                + bluewarpAvailable
                + ", bluewarpReady="
                + bluewarpReady
                + ", configured="
                + configured
                + ", default_="
                + default_
                + ", effective="
                + effective
                + ", hostState="
                + hostState
                + ", notReadyReason="
                + notReadyReason
                + ", pending="
                + pending
                + ", rdpAllowed="
                + rdpAllowed
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopTransportResponse}. */
    public static final class Builder {
        private Boolean bluewarpAllowed;
        private Boolean bluewarpAvailable;
        private Boolean bluewarpReady;
        private JsonField<DesktopTransport> configured = JsonField.missing();
        private DesktopTransport default_;
        private JsonField<DesktopTransport> effective = JsonField.missing();
        private JsonField<BluewarpHostState> hostState = JsonField.missing();
        private JsonField<String> notReadyReason = JsonField.missing();
        private JsonField<DesktopTransport> pending = JsonField.missing();
        private Boolean rdpAllowed;
        private JsonField<String> reason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bluewarp_allowed} property.
         *
         * @param bluewarpAllowed the value
         * @return this builder
         */
        public Builder bluewarpAllowed(Boolean bluewarpAllowed) {
            this.bluewarpAllowed = bluewarpAllowed;
            return this;
        }

        /**
         * The install has a usable Bluewarp configuration (whatever the organization's rule says):
         * the page offers the transport setting only then (on an install without Bluewarp every
         * desktop runs RDP and the transport <code>PUT</code> answers <code>
         * DESKTOP_BLUEWARP_UNAVAILABLE</code>).
         *
         * @param bluewarpAvailable the value
         * @return this builder
         */
        public Builder bluewarpAvailable(Boolean bluewarpAvailable) {
            this.bluewarpAvailable = bluewarpAvailable;
            return this;
        }

        /**
         * The operator's <code>BluewarpReady</code> condition is <code>True</code>.
         *
         * @param bluewarpReady the value
         * @return this builder
         */
        public Builder bluewarpReady(Boolean bluewarpReady) {
            this.bluewarpReady = bluewarpReady;
            return this;
        }

        /**
         * The {@code configured} property.
         *
         * @param configured the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder configured(DesktopTransport configured) {
            this.configured = JsonField.ofNullable(configured);
            return this;
        }

        /**
         * The {@code default} property.
         *
         * @param default_ the value
         * @return this builder
         */
        public Builder default_(DesktopTransport default_) {
            this.default_ = default_;
            return this;
        }

        /**
         * The {@code effective} property.
         *
         * @param effective the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effective(DesktopTransport effective) {
            this.effective = JsonField.ofNullable(effective);
            return this;
        }

        /**
         * The {@code host_state} property.
         *
         * @param hostState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hostState(BluewarpHostState hostState) {
            this.hostState = JsonField.ofNullable(hostState);
            return this;
        }

        /**
         * Its reason while it is not.
         *
         * @param notReadyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notReadyReason(String notReadyReason) {
            this.notReadyReason = JsonField.ofNullable(notReadyReason);
            return this;
        }

        /**
         * The {@code pending} property.
         *
         * @param pending the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pending(DesktopTransport pending) {
            this.pending = JsonField.ofNullable(pending);
            return this;
        }

        /**
         * The {@code rdp_allowed} property.
         *
         * @param rdpAllowed the value
         * @return this builder
         */
        public Builder rdpAllowed(Boolean rdpAllowed) {
            this.rdpAllowed = rdpAllowed;
            return this;
        }

        /**
         * Why (<code>Override</code>, <code>Default</code>, <code>NotAllowed</code>, <code>
         * BluewarpNotConfigured</code>).
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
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
         * The {@code VirtualDesktopTransportResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopTransportResponse build() {
            Utils.checkRequired(bluewarpAllowed, "bluewarp_allowed");
            Utils.checkRequired(bluewarpAvailable, "bluewarp_available");
            Utils.checkRequired(bluewarpReady, "bluewarp_ready");
            Utils.checkRequired(default_, "default");
            Utils.checkRequired(rdpAllowed, "rdp_allowed");
            return new VirtualDesktopTransportResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopTransportResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopTransportResponse fromJson(String json) {
        return Utils.parse(json, VirtualDesktopTransportResponse.class);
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
