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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The state of a Preview, with its origin: since when, and who stopped it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewPowerView {
    @JsonProperty("power")
    private PreviewPower power;

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("stop_cause")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StopCause> stopCause = JsonField.missing();

    @JsonProperty("stopped_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> stoppedBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewPowerView() {}

    private PreviewPowerView(Builder builder) {
        this.power = builder.power;
        this.since = builder.since;
        this.stopCause = builder.stopCause;
        this.stoppedBy = builder.stoppedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewPowerView}.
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
        builder.power = power;
        builder.since = since;
        builder.stopCause = stopCause;
        builder.stoppedBy = stoppedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code power} property.
     *
     * @return the value, never null
     */
    public PreviewPower power() {
        return Utils.required(power, "power");
    }

    /**
     * When the Preview entered this state; absent when it was not recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The {@code stop_cause} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StopCause> stopCause() {
        return stopCause.asOptional();
    }

    /**
     * The person who stopped it (<code>stop_cause: person</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> stoppedBy() {
        return stoppedBy.asOptional();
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
        PreviewPowerView that = (PreviewPowerView) o;
        return Objects.equals(power, that.power)
                && Objects.equals(since, that.since)
                && Objects.equals(stopCause, that.stopCause)
                && Objects.equals(stoppedBy, that.stoppedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(power, since, stopCause, stoppedBy, additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewPowerView{"
                + "power="
                + power
                + ", since="
                + since
                + ", stopCause="
                + stopCause
                + ", stoppedBy="
                + stoppedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewPowerView}. */
    public static final class Builder {
        private PreviewPower power;
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private JsonField<StopCause> stopCause = JsonField.missing();
        private JsonField<UUID> stoppedBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code power} property.
         *
         * @param power the value
         * @return this builder
         */
        public Builder power(PreviewPower power) {
            this.power = power;
            return this;
        }

        /**
         * When the Preview entered this state; absent when it was not recorded.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The {@code stop_cause} property.
         *
         * @param stopCause the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stopCause(StopCause stopCause) {
            this.stopCause = JsonField.ofNullable(stopCause);
            return this;
        }

        /**
         * The person who stopped it (<code>stop_cause: person</code>).
         *
         * @param stoppedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stoppedBy(UUID stoppedBy) {
            this.stoppedBy = JsonField.ofNullable(stoppedBy);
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
         * The {@code PreviewPowerView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewPowerView build() {
            Utils.checkRequired(power, "power");
            return new PreviewPowerView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewPowerView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewPowerView fromJson(String json) {
        return Utils.parse(json, PreviewPowerView.class);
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
