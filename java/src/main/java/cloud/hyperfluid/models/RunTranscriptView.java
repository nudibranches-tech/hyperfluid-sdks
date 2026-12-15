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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * <code>GET …/runs/{id}/transcript</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunTranscriptView {
    @JsonProperty("bytes")
    private Integer bytes;

    @JsonProperty("complete")
    private Boolean complete;

    @JsonProperty("kept_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> keptAt = JsonField.missing();

    @JsonProperty("parts")
    private List<TranscriptPart> parts;

    @JsonProperty("run_id")
    private UUID runId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunTranscriptView() {}

    private RunTranscriptView(Builder builder) {
        this.bytes = builder.bytes;
        this.complete = builder.complete;
        this.keptAt = builder.keptAt;
        this.parts = Utils.copyList(builder.parts);
        this.runId = builder.runId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunTranscriptView}.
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
        builder.bytes = bytes;
        builder.complete = complete;
        builder.keptAt = keptAt;
        builder.parts = Utils.mutableList(parts);
        builder.runId = runId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bytes} property.
     *
     * @return the value, never null
     */
    public Integer bytes() {
        return Utils.required(bytes, "bytes");
    }

    /**
     * Kept at the run's end. A transcript kept while the run worked may lack its last minute.
     *
     * @return the value, never null
     */
    public Boolean complete() {
        return Utils.required(complete, "complete");
    }

    /**
     * When it was kept; absent while nothing was kept yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> keptAt() {
        return keptAt.asOptional();
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public List<TranscriptPart> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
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
        RunTranscriptView that = (RunTranscriptView) o;
        return Objects.equals(bytes, that.bytes)
                && Objects.equals(complete, that.complete)
                && Objects.equals(keptAt, that.keptAt)
                && Objects.equals(parts, that.parts)
                && Objects.equals(runId, that.runId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bytes, complete, keptAt, parts, runId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunTranscriptView{"
                + "bytes="
                + bytes
                + ", complete="
                + complete
                + ", keptAt="
                + keptAt
                + ", parts="
                + parts
                + ", runId="
                + runId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunTranscriptView}. */
    public static final class Builder {
        private Integer bytes;
        private Boolean complete;
        private JsonField<OffsetDateTime> keptAt = JsonField.missing();
        private List<TranscriptPart> parts;
        private UUID runId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bytes} property.
         *
         * @param bytes the value
         * @return this builder
         */
        public Builder bytes(Integer bytes) {
            this.bytes = bytes;
            return this;
        }

        /**
         * Kept at the run's end. A transcript kept while the run worked may lack its last minute.
         *
         * @param complete the value
         * @return this builder
         */
        public Builder complete(Boolean complete) {
            this.complete = complete;
            return this;
        }

        /**
         * When it was kept; absent while nothing was kept yet.
         *
         * @param keptAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keptAt(OffsetDateTime keptAt) {
            this.keptAt = JsonField.ofNullable(keptAt);
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<TranscriptPart> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(TranscriptPart item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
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
         * The {@code RunTranscriptView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunTranscriptView build() {
            Utils.checkRequired(bytes, "bytes");
            Utils.checkRequired(complete, "complete");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(runId, "run_id");
            return new RunTranscriptView(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunTranscriptView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunTranscriptView fromJson(String json) {
        return Utils.parse(json, RunTranscriptView.class);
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
