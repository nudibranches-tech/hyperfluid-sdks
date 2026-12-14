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
 * How long a Builder run may go on, in minutes. A field left absent takes its default when the run
 * is judged, never at save: what the platform owns must be able to change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunLimits {
    @JsonProperty("ceiling_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> ceilingMinutes = JsonField.missing();

    @JsonProperty("idle_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> idleMinutes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunLimits() {}

    private RunLimits(Builder builder) {
        this.ceilingMinutes = builder.ceilingMinutes;
        this.idleMinutes = builder.idleMinutes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunLimits}.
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
        builder.ceilingMinutes = ceilingMinutes;
        builder.idleMinutes = idleMinutes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A run fails after this long whatever it does: the hard stop of a run that never ends.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> ceilingMinutes() {
        return ceilingMinutes.asOptional();
    }

    /**
     * A run that did nothing for this long fails: no message, tool call or token in its session or
     * in any subagent session it started.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> idleMinutes() {
        return idleMinutes.asOptional();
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
        RunLimits that = (RunLimits) o;
        return Objects.equals(ceilingMinutes, that.ceilingMinutes)
                && Objects.equals(idleMinutes, that.idleMinutes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ceilingMinutes, idleMinutes, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunLimits{"
                + "ceilingMinutes="
                + ceilingMinutes
                + ", idleMinutes="
                + idleMinutes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunLimits}. */
    public static final class Builder {
        private JsonField<Integer> ceilingMinutes = JsonField.missing();
        private JsonField<Integer> idleMinutes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A run fails after this long whatever it does: the hard stop of a run that never ends.
         *
         * @param ceilingMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ceilingMinutes(Integer ceilingMinutes) {
            this.ceilingMinutes = JsonField.ofNullable(ceilingMinutes);
            return this;
        }

        /**
         * A run that did nothing for this long fails: no message, tool call or token in its session
         * or in any subagent session it started.
         *
         * @param idleMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder idleMinutes(Integer idleMinutes) {
            this.idleMinutes = JsonField.ofNullable(idleMinutes);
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
         * The {@code RunLimits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunLimits build() {
            return new RunLimits(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunLimits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunLimits fromJson(String json) {
        return Utils.parse(json, RunLimits.class);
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
