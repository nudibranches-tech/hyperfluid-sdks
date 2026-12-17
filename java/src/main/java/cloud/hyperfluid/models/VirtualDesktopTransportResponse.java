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
    @JsonProperty("bluewarp_ready")
    private Boolean bluewarpReady;

    @JsonProperty("effective")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> effective = JsonField.missing();

    @JsonProperty("host_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BluewarpHostState> hostState = JsonField.missing();

    @JsonProperty("not_ready_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notReadyReason = JsonField.missing();

    @JsonProperty("restart_required")
    private Boolean restartRequired;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopTransportResponse() {}

    private VirtualDesktopTransportResponse(Builder builder) {
        this.bluewarpReady = builder.bluewarpReady;
        this.effective = builder.effective;
        this.hostState = builder.hostState;
        this.notReadyReason = builder.notReadyReason;
        this.restartRequired = builder.restartRequired;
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
        builder.bluewarpReady = bluewarpReady;
        builder.effective = effective;
        builder.hostState = hostState;
        builder.notReadyReason = notReadyReason;
        builder.restartRequired = restartRequired;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The operator's <code>DesktopReady</code> is <code>True</code>: a Bluewarp session can reach
     * the desktop.
     *
     * @return the value, never null
     */
    public Boolean bluewarpReady() {
        return Utils.required(bluewarpReady, "bluewarp_ready");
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
     * The running desktop started on RDP: nothing reaches it until it is restarted, which brings it
     * up on Bluewarp with its disk.
     *
     * @return the value, never null
     */
    public Boolean restartRequired() {
        return Utils.required(restartRequired, "restart_required");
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
        return Objects.equals(bluewarpReady, that.bluewarpReady)
                && Objects.equals(effective, that.effective)
                && Objects.equals(hostState, that.hostState)
                && Objects.equals(notReadyReason, that.notReadyReason)
                && Objects.equals(restartRequired, that.restartRequired)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bluewarpReady,
                effective,
                hostState,
                notReadyReason,
                restartRequired,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopTransportResponse{"
                + "bluewarpReady="
                + bluewarpReady
                + ", effective="
                + effective
                + ", hostState="
                + hostState
                + ", notReadyReason="
                + notReadyReason
                + ", restartRequired="
                + restartRequired
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopTransportResponse}. */
    public static final class Builder {
        private Boolean bluewarpReady;
        private JsonField<DesktopTransport> effective = JsonField.missing();
        private JsonField<BluewarpHostState> hostState = JsonField.missing();
        private JsonField<String> notReadyReason = JsonField.missing();
        private Boolean restartRequired;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The operator's <code>DesktopReady</code> is <code>True</code>: a Bluewarp session can
         * reach the desktop.
         *
         * @param bluewarpReady the value
         * @return this builder
         */
        public Builder bluewarpReady(Boolean bluewarpReady) {
            this.bluewarpReady = bluewarpReady;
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
         * The running desktop started on RDP: nothing reaches it until it is restarted, which
         * brings it up on Bluewarp with its disk.
         *
         * @param restartRequired the value
         * @return this builder
         */
        public Builder restartRequired(Boolean restartRequired) {
            this.restartRequired = restartRequired;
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
            Utils.checkRequired(bluewarpReady, "bluewarp_ready");
            Utils.checkRequired(restartRequired, "restart_required");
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
