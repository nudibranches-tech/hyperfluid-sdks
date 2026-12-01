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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class BifrostEventsResponse {
    @JsonProperty("end")
    private Long end;

    @JsonProperty("events")
    private List<BifrostEventDto> events;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> nextCursor = JsonField.missing();

    @JsonProperty("range")
    private String range;

    @JsonProperty("start")
    private Long start;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostEventsResponse() {}

    private BifrostEventsResponse(Builder builder) {
        this.end = builder.end;
        this.events = Utils.copyList(builder.events);
        this.nextCursor = builder.nextCursor;
        this.range = builder.range;
        this.start = builder.start;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostEventsResponse}.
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
        builder.end = end;
        builder.events = Utils.mutableList(events);
        builder.nextCursor = nextCursor;
        builder.range = range;
        builder.start = start;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code end} property.
     *
     * @return the value, never null
     */
    public Long end() {
        return Utils.required(end, "end");
    }

    /**
     * The {@code events} property.
     *
     * @return the value, never null
     */
    public List<BifrostEventDto> events() {
        return Utils.required(events, "events");
    }

    /**
     * Opaque cursor for the next page; <code>None</code> when this was the last page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return nextCursor.asOptional();
    }

    /**
     * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
    }

    /**
     * The {@code start} property.
     *
     * @return the value, never null
     */
    public Long start() {
        return Utils.required(start, "start");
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
        BifrostEventsResponse that = (BifrostEventsResponse) o;
        return Objects.equals(end, that.end)
                && Objects.equals(events, that.events)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(range, that.range)
                && Objects.equals(start, that.start)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(end, events, nextCursor, range, start, additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostEventsResponse{"
                + "end="
                + end
                + ", events="
                + events
                + ", nextCursor="
                + nextCursor
                + ", range="
                + range
                + ", start="
                + start
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostEventsResponse}. */
    public static final class Builder {
        private Long end;
        private List<BifrostEventDto> events;
        private JsonField<String> nextCursor = JsonField.missing();
        private String range;
        private Long start;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code end} property.
         *
         * @param end the value
         * @return this builder
         */
        public Builder end(Long end) {
            this.end = end;
            return this;
        }

        /**
         * The {@code events} property.
         *
         * @param events the value
         * @return this builder
         */
        public Builder events(List<BifrostEventDto> events) {
            this.events = Utils.mutableList(events);
            return this;
        }

        /**
         * Adds an item to {@code events}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventsItem(BifrostEventDto item) {
            if (this.events == null) {
                this.events = new ArrayList<>();
            }
            this.events.add(item);
            return this;
        }

        /**
         * Opaque cursor for the next page; <code>None</code> when this was the last page.
         *
         * @param nextCursor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = JsonField.ofNullable(nextCursor);
            return this;
        }

        /**
         * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from
         * </code>/<code>to</code>.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
            return this;
        }

        /**
         * The {@code start} property.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(Long start) {
            this.start = start;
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
         * The {@code BifrostEventsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostEventsResponse build() {
            Utils.checkRequired(end, "end");
            Utils.checkRequired(events, "events");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(start, "start");
            return new BifrostEventsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostEventsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostEventsResponse fromJson(String json) {
        return Utils.parse(json, BifrostEventsResponse.class);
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
