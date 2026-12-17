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
 * Audit payload for a change of a desktop's transport override (ADR-0094). Read only since
 * ADR-0097: nothing writes it any more. <code>None</code> on either side is "follow the default".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopTransportLog {
    @JsonProperty("from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> from = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesktopTransport> to = JsonField.missing();

    @JsonProperty("virtual_machine_id")
    private UUID virtualMachineId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopTransportLog() {}

    private VirtualDesktopTransportLog(Builder builder) {
        this.from = builder.from;
        this.reason = builder.reason;
        this.to = builder.to;
        this.virtualMachineId = builder.virtualMachineId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopTransportLog}.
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
        builder.from = from;
        builder.reason = reason;
        builder.to = to;
        builder.virtualMachineId = virtualMachineId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesktopTransport> from() {
        return from.asOptional();
    }

    /**
     * The reason a break-glass holder gave. Absent for the owner.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code to} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesktopTransport> to() {
        return to.asOptional();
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
        VirtualDesktopTransportLog that = (VirtualDesktopTransportLog) o;
        return Objects.equals(from, that.from)
                && Objects.equals(reason, that.reason)
                && Objects.equals(to, that.to)
                && Objects.equals(virtualMachineId, that.virtualMachineId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, reason, to, virtualMachineId, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopTransportLog{"
                + "from="
                + from
                + ", reason="
                + reason
                + ", to="
                + to
                + ", virtualMachineId="
                + virtualMachineId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopTransportLog}. */
    public static final class Builder {
        private JsonField<DesktopTransport> from = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<DesktopTransport> to = JsonField.missing();
        private UUID virtualMachineId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code from} property.
         *
         * @param from the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder from(DesktopTransport from) {
            this.from = JsonField.ofNullable(from);
            return this;
        }

        /**
         * The reason a break-glass holder gave. Absent for the owner.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder to(DesktopTransport to) {
            this.to = JsonField.ofNullable(to);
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
         * The {@code VirtualDesktopTransportLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopTransportLog build() {
            Utils.checkRequired(virtualMachineId, "virtual_machine_id");
            return new VirtualDesktopTransportLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopTransportLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopTransportLog fromJson(String json) {
        return Utils.parse(json, VirtualDesktopTransportLog.class);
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
