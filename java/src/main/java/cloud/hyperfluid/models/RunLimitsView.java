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

/**
 * The limits a working run is judged on, as they stand now (a catalog's settings, else the
 * platform's defaults).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunLimitsView {
    @JsonProperty("ceiling_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> ceilingAt = JsonField.missing();

    @JsonProperty("ceiling_minutes")
    private Integer ceilingMinutes;

    @JsonProperty("idle_minutes")
    private Integer idleMinutes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunLimitsView() {}

    private RunLimitsView(Builder builder) {
        this.ceilingAt = builder.ceilingAt;
        this.ceilingMinutes = builder.ceilingMinutes;
        this.idleMinutes = builder.idleMinutes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunLimitsView}.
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
        builder.ceilingAt = ceilingAt;
        builder.ceilingMinutes = ceilingMinutes;
        builder.idleMinutes = idleMinutes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the ceiling ends the run: its Builder stage began, plus the ceiling. Absent before the
     * assistant writes code (a workstation still starting is judged on its own start time).
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> ceilingAt() {
        return ceilingAt.asOptional();
    }

    /**
     * The run fails at this age whatever it does.
     *
     * @return the value, never null
     */
    public Integer ceilingMinutes() {
        return Utils.required(ceilingMinutes, "ceiling_minutes");
    }

    /**
     * The run fails when nothing happens in its session tree for this long.
     *
     * @return the value, never null
     */
    public Integer idleMinutes() {
        return Utils.required(idleMinutes, "idle_minutes");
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
        RunLimitsView that = (RunLimitsView) o;
        return Objects.equals(ceilingAt, that.ceilingAt)
                && Objects.equals(ceilingMinutes, that.ceilingMinutes)
                && Objects.equals(idleMinutes, that.idleMinutes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ceilingAt, ceilingMinutes, idleMinutes, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunLimitsView{"
                + "ceilingAt="
                + ceilingAt
                + ", ceilingMinutes="
                + ceilingMinutes
                + ", idleMinutes="
                + idleMinutes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunLimitsView}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> ceilingAt = JsonField.missing();
        private Integer ceilingMinutes;
        private Integer idleMinutes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the ceiling ends the run: its Builder stage began, plus the ceiling. Absent before
         * the assistant writes code (a workstation still starting is judged on its own start time).
         *
         * @param ceilingAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ceilingAt(OffsetDateTime ceilingAt) {
            this.ceilingAt = JsonField.ofNullable(ceilingAt);
            return this;
        }

        /**
         * The run fails at this age whatever it does.
         *
         * @param ceilingMinutes the value
         * @return this builder
         */
        public Builder ceilingMinutes(Integer ceilingMinutes) {
            this.ceilingMinutes = ceilingMinutes;
            return this;
        }

        /**
         * The run fails when nothing happens in its session tree for this long.
         *
         * @param idleMinutes the value
         * @return this builder
         */
        public Builder idleMinutes(Integer idleMinutes) {
            this.idleMinutes = idleMinutes;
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
         * The {@code RunLimitsView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunLimitsView build() {
            Utils.checkRequired(ceilingMinutes, "ceiling_minutes");
            Utils.checkRequired(idleMinutes, "idle_minutes");
            return new RunLimitsView(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunLimitsView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunLimitsView fromJson(String json) {
        return Utils.parse(json, RunLimitsView.class);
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
