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

/**
 * The traffic of one edge over a window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EdgeTrafficResponse {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("drop_reasons")
    private List<DropReasonCount> dropReasons;

    @JsonProperty("drop_reasons_available")
    private Boolean dropReasonsAvailable;

    @JsonProperty("dropped_per_sec")
    private List<TrafficPoint> droppedPerSec;

    @JsonProperty("dropped_total")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> droppedTotal = JsonField.missing();

    @JsonProperty("forwarded_per_sec")
    private List<TrafficPoint> forwardedPerSec;

    @JsonProperty("forwarded_total")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> forwardedTotal = JsonField.missing();

    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("matched")
    private Boolean matched;

    @JsonProperty("scope")
    private TrafficScope scope;

    @JsonProperty("step_secs")
    private Long stepSecs;

    @JsonProperty("to")
    private OffsetDateTime to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EdgeTrafficResponse() {}

    private EdgeTrafficResponse(Builder builder) {
        this.available = builder.available;
        this.dropReasons = Utils.copyList(builder.dropReasons);
        this.dropReasonsAvailable = builder.dropReasonsAvailable;
        this.droppedPerSec = Utils.copyList(builder.droppedPerSec);
        this.droppedTotal = builder.droppedTotal;
        this.forwardedPerSec = Utils.copyList(builder.forwardedPerSec);
        this.forwardedTotal = builder.forwardedTotal;
        this.from = builder.from;
        this.matched = builder.matched;
        this.scope = builder.scope;
        this.stepSecs = builder.stepSecs;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EdgeTrafficResponse}.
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
        builder.available = available;
        builder.dropReasons = Utils.mutableList(dropReasons);
        builder.dropReasonsAvailable = dropReasonsAvailable;
        builder.droppedPerSec = Utils.mutableList(droppedPerSec);
        builder.droppedTotal = droppedTotal;
        builder.forwardedPerSec = Utils.mutableList(forwardedPerSec);
        builder.forwardedTotal = forwardedTotal;
        builder.from = from;
        builder.matched = matched;
        builder.scope = scope;
        builder.stepSecs = stepSecs;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>false</code> when the metrics store could not answer in time: nothing is known, which
     * is not the same as no traffic.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The {@code drop_reasons} property.
     *
     * @return the value, never null
     */
    public List<DropReasonCount> dropReasons() {
        return Utils.required(dropReasons, "drop_reasons");
    }

    /**
     * Whether the store says why flows were dropped (it does for a pair, not for the flows to the
     * world).
     *
     * @return the value, never null
     */
    public Boolean dropReasonsAvailable() {
        return Utils.required(dropReasonsAvailable, "drop_reasons_available");
    }

    /**
     * The {@code dropped_per_sec} property.
     *
     * @return the value, never null
     */
    public List<TrafficPoint> droppedPerSec() {
        return Utils.required(droppedPerSec, "dropped_per_sec");
    }

    /**
     * The {@code dropped_total} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> droppedTotal() {
        return droppedTotal.asOptional();
    }

    /**
     * Forwarded flows a second, each point a rate over <code>max(step, 120 s)</code>.
     *
     * @return the value, never null
     */
    public List<TrafficPoint> forwardedPerSec() {
        return Utils.required(forwardedPerSec, "forwarded_per_sec");
    }

    /**
     * Forwarded flows over the whole window.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> forwardedTotal() {
        return forwardedTotal.asOptional();
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime from() {
        return Utils.required(from, "from");
    }

    /**
     * At least one series matched the selectors. <code>false</code> with <code>available</code>:
     * the workload mapping missed, or nothing flowed.
     *
     * @return the value, never null
     */
    public Boolean matched() {
        return Utils.required(matched, "matched");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public TrafficScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The {@code step_secs} property.
     *
     * @return the value, never null
     */
    public Long stepSecs() {
        return Utils.required(stepSecs, "step_secs");
    }

    /**
     * The {@code to} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime to() {
        return Utils.required(to, "to");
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
        EdgeTrafficResponse that = (EdgeTrafficResponse) o;
        return Objects.equals(available, that.available)
                && Objects.equals(dropReasons, that.dropReasons)
                && Objects.equals(dropReasonsAvailable, that.dropReasonsAvailable)
                && Objects.equals(droppedPerSec, that.droppedPerSec)
                && Objects.equals(droppedTotal, that.droppedTotal)
                && Objects.equals(forwardedPerSec, that.forwardedPerSec)
                && Objects.equals(forwardedTotal, that.forwardedTotal)
                && Objects.equals(from, that.from)
                && Objects.equals(matched, that.matched)
                && Objects.equals(scope, that.scope)
                && Objects.equals(stepSecs, that.stepSecs)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                dropReasons,
                dropReasonsAvailable,
                droppedPerSec,
                droppedTotal,
                forwardedPerSec,
                forwardedTotal,
                from,
                matched,
                scope,
                stepSecs,
                to,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EdgeTrafficResponse{"
                + "available="
                + available
                + ", dropReasons="
                + dropReasons
                + ", dropReasonsAvailable="
                + dropReasonsAvailable
                + ", droppedPerSec="
                + droppedPerSec
                + ", droppedTotal="
                + droppedTotal
                + ", forwardedPerSec="
                + forwardedPerSec
                + ", forwardedTotal="
                + forwardedTotal
                + ", from="
                + from
                + ", matched="
                + matched
                + ", scope="
                + scope
                + ", stepSecs="
                + stepSecs
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EdgeTrafficResponse}. */
    public static final class Builder {
        private Boolean available;
        private List<DropReasonCount> dropReasons;
        private Boolean dropReasonsAvailable;
        private List<TrafficPoint> droppedPerSec;
        private JsonField<Long> droppedTotal = JsonField.missing();
        private List<TrafficPoint> forwardedPerSec;
        private JsonField<Long> forwardedTotal = JsonField.missing();
        private OffsetDateTime from;
        private Boolean matched;
        private TrafficScope scope;
        private Long stepSecs;
        private OffsetDateTime to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>false</code> when the metrics store could not answer in time: nothing is known,
         * which is not the same as no traffic.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The {@code drop_reasons} property.
         *
         * @param dropReasons the value
         * @return this builder
         */
        public Builder dropReasons(List<DropReasonCount> dropReasons) {
            this.dropReasons = Utils.mutableList(dropReasons);
            return this;
        }

        /**
         * Adds an item to {@code drop_reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDropReasonsItem(DropReasonCount item) {
            if (this.dropReasons == null) {
                this.dropReasons = new ArrayList<>();
            }
            this.dropReasons.add(item);
            return this;
        }

        /**
         * Whether the store says why flows were dropped (it does for a pair, not for the flows to
         * the world).
         *
         * @param dropReasonsAvailable the value
         * @return this builder
         */
        public Builder dropReasonsAvailable(Boolean dropReasonsAvailable) {
            this.dropReasonsAvailable = dropReasonsAvailable;
            return this;
        }

        /**
         * The {@code dropped_per_sec} property.
         *
         * @param droppedPerSec the value
         * @return this builder
         */
        public Builder droppedPerSec(List<TrafficPoint> droppedPerSec) {
            this.droppedPerSec = Utils.mutableList(droppedPerSec);
            return this;
        }

        /**
         * Adds an item to {@code dropped_per_sec}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDroppedPerSecItem(TrafficPoint item) {
            if (this.droppedPerSec == null) {
                this.droppedPerSec = new ArrayList<>();
            }
            this.droppedPerSec.add(item);
            return this;
        }

        /**
         * The {@code dropped_total} property.
         *
         * @param droppedTotal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder droppedTotal(Long droppedTotal) {
            this.droppedTotal = JsonField.ofNullable(droppedTotal);
            return this;
        }

        /**
         * Forwarded flows a second, each point a rate over <code>max(step, 120 s)</code>.
         *
         * @param forwardedPerSec the value
         * @return this builder
         */
        public Builder forwardedPerSec(List<TrafficPoint> forwardedPerSec) {
            this.forwardedPerSec = Utils.mutableList(forwardedPerSec);
            return this;
        }

        /**
         * Adds an item to {@code forwarded_per_sec}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addForwardedPerSecItem(TrafficPoint item) {
            if (this.forwardedPerSec == null) {
                this.forwardedPerSec = new ArrayList<>();
            }
            this.forwardedPerSec.add(item);
            return this;
        }

        /**
         * Forwarded flows over the whole window.
         *
         * @param forwardedTotal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder forwardedTotal(Long forwardedTotal) {
            this.forwardedTotal = JsonField.ofNullable(forwardedTotal);
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * At least one series matched the selectors. <code>false</code> with <code>available</code>
         * : the workload mapping missed, or nothing flowed.
         *
         * @param matched the value
         * @return this builder
         */
        public Builder matched(Boolean matched) {
            this.matched = matched;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(TrafficScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code step_secs} property.
         *
         * @param stepSecs the value
         * @return this builder
         */
        public Builder stepSecs(Long stepSecs) {
            this.stepSecs = stepSecs;
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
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
         * The {@code EdgeTrafficResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EdgeTrafficResponse build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(dropReasons, "drop_reasons");
            Utils.checkRequired(dropReasonsAvailable, "drop_reasons_available");
            Utils.checkRequired(droppedPerSec, "dropped_per_sec");
            Utils.checkRequired(forwardedPerSec, "forwarded_per_sec");
            Utils.checkRequired(from, "from");
            Utils.checkRequired(matched, "matched");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(stepSecs, "step_secs");
            Utils.checkRequired(to, "to");
            return new EdgeTrafficResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EdgeTrafficResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EdgeTrafficResponse fromJson(String json) {
        return Utils.parse(json, EdgeTrafficResponse.class);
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
