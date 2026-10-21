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
 * Audit payload for a browser console session on a virtual machine. The actor is the enclosing
 * request's <code>oauth_id</code>.
 *
 * <p>The console carries keyboard-and-screen control of the guest, so the ledger records who
 * attached to which VM and for how long; the bytes relayed are never captured.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineConsoleSessionLog {
    @JsonProperty("console_kind")
    private String consoleKind;

    @JsonProperty("duration_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationSeconds = JsonField.missing();

    @JsonProperty("end_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endReason = JsonField.missing();

    @JsonProperty("phase")
    private ConsoleSessionPhase phase;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("virtual_machine_id")
    private UUID virtualMachineId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineConsoleSessionLog() {}

    private VirtualMachineConsoleSessionLog(Builder builder) {
        this.consoleKind = builder.consoleKind;
        this.durationSeconds = builder.durationSeconds;
        this.endReason = builder.endReason;
        this.phase = builder.phase;
        this.resourceId = builder.resourceId;
        this.virtualMachineId = builder.virtualMachineId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineConsoleSessionLog}.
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
        builder.consoleKind = consoleKind;
        builder.durationSeconds = durationSeconds;
        builder.endReason = endReason;
        builder.phase = phase;
        builder.resourceId = resourceId;
        builder.virtualMachineId = virtualMachineId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>graphical</code> or <code>serial</code>.
     *
     * @return the value, never null
     */
    public String consoleKind() {
        return Utils.required(consoleKind, "console_kind");
    }

    /**
     * Seconds the session stayed open. Absent on <code>opened</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationSeconds() {
        return durationSeconds.asOptional();
    }

    /**
     * Why a <code>closed</code> session ended: <code>browser</code>, <code>guest</code>, <code>
     * token_expired</code>, <code>access_revoked</code> or <code>error</code>. Absent on <code>
     * opened</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endReason() {
        return endReason.asOptional();
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public ConsoleSessionPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * <code>&lt;harbor_slug&gt;/&lt;virtual_machine_id&gt;</code>, the VM's HRN path, named <code>
     * resource_id</code> so the audit-log API's existing <code>
     * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        VirtualMachineConsoleSessionLog that = (VirtualMachineConsoleSessionLog) o;
        return Objects.equals(consoleKind, that.consoleKind)
                && Objects.equals(durationSeconds, that.durationSeconds)
                && Objects.equals(endReason, that.endReason)
                && Objects.equals(phase, that.phase)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                consoleKind,
                durationSeconds,
                endReason,
                phase,
                resourceId,
                virtualMachineId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineConsoleSessionLog{"
                + "consoleKind="
                + consoleKind
                + ", durationSeconds="
                + durationSeconds
                + ", endReason="
                + endReason
                + ", phase="
                + phase
                + ", resourceId="
                + resourceId
                + ", virtualMachineId="
                + virtualMachineId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineConsoleSessionLog}. */
    public static final class Builder {
        private String consoleKind;
        private JsonField<Long> durationSeconds = JsonField.missing();
        private JsonField<String> endReason = JsonField.missing();
        private ConsoleSessionPhase phase;
        private String resourceId;
        private UUID virtualMachineId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>graphical</code> or <code>serial</code>.
         *
         * @param consoleKind the value
         * @return this builder
         */
        public Builder consoleKind(String consoleKind) {
            this.consoleKind = consoleKind;
            return this;
        }

        /**
         * Seconds the session stayed open. Absent on <code>opened</code>.
         *
         * @param durationSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationSeconds(Long durationSeconds) {
            this.durationSeconds = JsonField.ofNullable(durationSeconds);
            return this;
        }

        /**
         * Why a <code>closed</code> session ended: <code>browser</code>, <code>guest</code>, <code>
         * token_expired</code>, <code>access_revoked</code> or <code>error</code>. Absent on <code>
         * opened</code>.
         *
         * @param endReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endReason(String endReason) {
            this.endReason = JsonField.ofNullable(endReason);
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(ConsoleSessionPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * <code>&lt;harbor_slug&gt;/&lt;virtual_machine_id&gt;</code>, the VM's HRN path, named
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
         * The {@code VirtualMachineConsoleSessionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineConsoleSessionLog build() {
            Utils.checkRequired(consoleKind, "console_kind");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(virtualMachineId, "virtual_machine_id");
            return new VirtualMachineConsoleSessionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineConsoleSessionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineConsoleSessionLog fromJson(String json) {
        return Utils.parse(json, VirtualMachineConsoleSessionLog.class);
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
