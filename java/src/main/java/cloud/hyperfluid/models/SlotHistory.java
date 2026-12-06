// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * <code>GET .../sapience/budgets/slots</code> answer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SlotHistory {
    @JsonProperty("from")
    private OffsetDateTime from;

    @JsonProperty("slots")
    private List<SlotUsage> slots;

    @JsonProperty("to")
    private OffsetDateTime to;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SlotHistory() {}

    private SlotHistory(Builder builder) {
        this.from = builder.from;
        this.slots = Utils.copyList(builder.slots);
        this.to = builder.to;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SlotHistory}.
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
        builder.slots = Utils.mutableList(slots);
        builder.to = to;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * Oldest first. Cut at 20 000 rows: <code>truncated</code> says so.
     *
     * @return the value, never null
     */
    public List<SlotUsage> slots() {
        return Utils.required(slots, "slots");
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
     * The {@code truncated} property.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        SlotHistory that = (SlotHistory) o;
        return Objects.equals(from, that.from)
                && Objects.equals(slots, that.slots)
                && Objects.equals(to, that.to)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, slots, to, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "SlotHistory{"
                + "from="
                + from
                + ", slots="
                + slots
                + ", to="
                + to
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SlotHistory}. */
    public static final class Builder {
        private OffsetDateTime from;
        private List<SlotUsage> slots;
        private OffsetDateTime to;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Oldest first. Cut at 20 000 rows: <code>truncated</code> says so.
         *
         * @param slots the value
         * @return this builder
         */
        public Builder slots(List<SlotUsage> slots) {
            this.slots = Utils.mutableList(slots);
            return this;
        }

        /**
         * Adds an item to {@code slots}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSlotsItem(SlotUsage item) {
            if (this.slots == null) {
                this.slots = new ArrayList<>();
            }
            this.slots.add(item);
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
         * The {@code truncated} property.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code SlotHistory}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SlotHistory build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(slots, "slots");
            Utils.checkRequired(to, "to");
            Utils.checkRequired(truncated, "truncated");
            return new SlotHistory(this);
        }
    }

    /**
     * Parse {@code json} as {@code SlotHistory}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SlotHistory fromJson(String json) {
        return Utils.parse(json, SlotHistory.class);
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
