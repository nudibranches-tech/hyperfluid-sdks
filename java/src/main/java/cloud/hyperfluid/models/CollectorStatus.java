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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CollectorStatus {
    @JsonProperty("last_success_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();

    @JsonProperty("lost_events")
    private Long lostEvents;

    @JsonProperty("refused_edges")
    private Long refusedEdges;

    @JsonProperty("state")
    private CollectorState state;

    @JsonProperty("uncovered_secs")
    private Long uncoveredSecs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CollectorStatus() {}

    private CollectorStatus(Builder builder) {
        this.lastSuccessAt = builder.lastSuccessAt;
        this.lostEvents = builder.lostEvents;
        this.refusedEdges = builder.refusedEdges;
        this.state = builder.state;
        this.uncoveredSecs = builder.uncoveredSecs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CollectorStatus}.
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
        builder.lastSuccessAt = lastSuccessAt;
        builder.lostEvents = lostEvents;
        builder.refusedEdges = refusedEdges;
        builder.state = state;
        builder.uncoveredSecs = uncoveredSecs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code last_success_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSuccessAt() {
        return lastSuccessAt.asOptional();
    }

    /**
     * Events the relay reported lost in the last pass: the counts are a floor.
     *
     * @return the value, never null
     */
    public Long lostEvents() {
        return Utils.required(lostEvents, "lost_events");
    }

    /**
     * Edges the last pass could not keep because it reached its bound.
     *
     * @return the value, never null
     */
    public Long refusedEdges() {
        return Utils.required(refusedEdges, "refused_edges");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CollectorState state() {
        return Utils.required(state, "state");
    }

    /**
     * Seconds at the start of the last pass's window that a node's Hubble ring buffer had already
     * overwritten: traffic of those seconds on that node is missing. Any of these three above 0
     * means the map may be incomplete.
     *
     * @return the value, never null
     */
    public Long uncoveredSecs() {
        return Utils.required(uncoveredSecs, "uncovered_secs");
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
        CollectorStatus that = (CollectorStatus) o;
        return Objects.equals(lastSuccessAt, that.lastSuccessAt)
                && Objects.equals(lostEvents, that.lostEvents)
                && Objects.equals(refusedEdges, that.refusedEdges)
                && Objects.equals(state, that.state)
                && Objects.equals(uncoveredSecs, that.uncoveredSecs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                lastSuccessAt,
                lostEvents,
                refusedEdges,
                state,
                uncoveredSecs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CollectorStatus{"
                + "lastSuccessAt="
                + lastSuccessAt
                + ", lostEvents="
                + lostEvents
                + ", refusedEdges="
                + refusedEdges
                + ", state="
                + state
                + ", uncoveredSecs="
                + uncoveredSecs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CollectorStatus}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();
        private Long lostEvents;
        private Long refusedEdges;
        private CollectorState state;
        private Long uncoveredSecs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code last_success_at} property.
         *
         * @param lastSuccessAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessAt(OffsetDateTime lastSuccessAt) {
            this.lastSuccessAt = JsonField.ofNullable(lastSuccessAt);
            return this;
        }

        /**
         * Events the relay reported lost in the last pass: the counts are a floor.
         *
         * @param lostEvents the value
         * @return this builder
         */
        public Builder lostEvents(Long lostEvents) {
            this.lostEvents = lostEvents;
            return this;
        }

        /**
         * Edges the last pass could not keep because it reached its bound.
         *
         * @param refusedEdges the value
         * @return this builder
         */
        public Builder refusedEdges(Long refusedEdges) {
            this.refusedEdges = refusedEdges;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CollectorState state) {
            this.state = state;
            return this;
        }

        /**
         * Seconds at the start of the last pass's window that a node's Hubble ring buffer had
         * already overwritten: traffic of those seconds on that node is missing. Any of these three
         * above 0 means the map may be incomplete.
         *
         * @param uncoveredSecs the value
         * @return this builder
         */
        public Builder uncoveredSecs(Long uncoveredSecs) {
            this.uncoveredSecs = uncoveredSecs;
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
         * The {@code CollectorStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CollectorStatus build() {
            Utils.checkRequired(lostEvents, "lost_events");
            Utils.checkRequired(refusedEdges, "refused_edges");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(uncoveredSecs, "uncovered_secs");
            return new CollectorStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code CollectorStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CollectorStatus fromJson(String json) {
        return Utils.parse(json, CollectorStatus.class);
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
