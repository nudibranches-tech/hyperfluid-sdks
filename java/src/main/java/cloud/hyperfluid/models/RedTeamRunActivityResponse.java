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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What a running audit's agents did lately, newest last.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRunActivityResponse {
    @JsonProperty("agents")
    private Integer agents;

    @JsonProperty("events")
    private List<RedTeamActivityEventResponse> events;

    @JsonProperty("files_read")
    private Integer filesRead;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRunActivityResponse() {}

    private RedTeamRunActivityResponse(Builder builder) {
        this.agents = builder.agents;
        this.events = Utils.copyList(builder.events);
        this.filesRead = builder.filesRead;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRunActivityResponse}.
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
        builder.agents = agents;
        builder.events = Utils.mutableList(events);
        builder.filesRead = filesRead;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Agents seen so far, the coordinator included.
     *
     * @return the value, never null
     */
    public Integer agents() {
        return Utils.required(agents, "agents");
    }

    /**
     * The {@code events} property.
     *
     * @return the value, never null
     */
    public List<RedTeamActivityEventResponse> events() {
        return Utils.required(events, "events");
    }

    /**
     * Distinct files read so far.
     *
     * @return the value, never null
     */
    public Integer filesRead() {
        return Utils.required(filesRead, "files_read");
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
        RedTeamRunActivityResponse that = (RedTeamRunActivityResponse) o;
        return Objects.equals(agents, that.agents)
                && Objects.equals(events, that.events)
                && Objects.equals(filesRead, that.filesRead)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agents, events, filesRead, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRunActivityResponse{"
                + "agents="
                + agents
                + ", events="
                + events
                + ", filesRead="
                + filesRead
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRunActivityResponse}. */
    public static final class Builder {
        private Integer agents;
        private List<RedTeamActivityEventResponse> events;
        private Integer filesRead;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Agents seen so far, the coordinator included.
         *
         * @param agents the value
         * @return this builder
         */
        public Builder agents(Integer agents) {
            this.agents = agents;
            return this;
        }

        /**
         * The {@code events} property.
         *
         * @param events the value
         * @return this builder
         */
        public Builder events(List<RedTeamActivityEventResponse> events) {
            this.events = Utils.mutableList(events);
            return this;
        }

        /**
         * Adds an item to {@code events}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventsItem(RedTeamActivityEventResponse item) {
            if (this.events == null) {
                this.events = new ArrayList<>();
            }
            this.events.add(item);
            return this;
        }

        /**
         * Distinct files read so far.
         *
         * @param filesRead the value
         * @return this builder
         */
        public Builder filesRead(Integer filesRead) {
            this.filesRead = filesRead;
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
         * The {@code RedTeamRunActivityResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRunActivityResponse build() {
            Utils.checkRequired(agents, "agents");
            Utils.checkRequired(events, "events");
            Utils.checkRequired(filesRead, "files_read");
            return new RedTeamRunActivityResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRunActivityResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRunActivityResponse fromJson(String json) {
        return Utils.parse(json, RedTeamRunActivityResponse.class);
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
