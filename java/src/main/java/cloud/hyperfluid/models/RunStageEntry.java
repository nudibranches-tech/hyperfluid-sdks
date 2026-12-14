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
 * One change of a run's status or stage, at its time. A run's stage lasts until the next entry (or
 * until the run ended); an entry with no stage is a wait (<code>queued</code>) or the end (<code>
 * succeeded</code>, <code>failed</code>…).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunStageEntry {
    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("stage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunStage> stage = JsonField.missing();

    @JsonProperty("status")
    private YggRunStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunStageEntry() {}

    private RunStageEntry(Builder builder) {
        this.at = builder.at;
        this.stage = builder.stage;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunStageEntry}.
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
        builder.at = at;
        builder.stage = stage;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code stage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunStage> stage() {
        return stage.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public YggRunStatus status() {
        return Utils.required(status, "status");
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
        RunStageEntry that = (RunStageEntry) o;
        return Objects.equals(at, that.at)
                && Objects.equals(stage, that.stage)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, stage, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunStageEntry{"
                + "at="
                + at
                + ", stage="
                + stage
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunStageEntry}. */
    public static final class Builder {
        private OffsetDateTime at;
        private JsonField<RunStage> stage = JsonField.missing();
        private YggRunStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code stage} property.
         *
         * @param stage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stage(RunStage stage) {
            this.stage = JsonField.ofNullable(stage);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(YggRunStatus status) {
            this.status = status;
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
         * The {@code RunStageEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunStageEntry build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(status, "status");
            return new RunStageEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunStageEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunStageEntry fromJson(String json) {
        return Utils.parse(json, RunStageEntry.class);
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
