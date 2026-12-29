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
 * One MirrorMaker 2 connector of the replication.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReplicationConnectorResponse {
    @JsonProperty("name")
    private String name;

    @JsonProperty("state")
    private String state;

    @JsonProperty("tasks")
    private List<ReplicationTaskResponse> tasks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReplicationConnectorResponse() {}

    private ReplicationConnectorResponse(Builder builder) {
        this.name = builder.name;
        this.state = builder.state;
        this.tasks = Utils.copyList(builder.tasks);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReplicationConnectorResponse}.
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
        builder.name = name;
        builder.state = state;
        builder.tasks = Utils.mutableList(tasks);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The Connect state of the connector (<code>RUNNING</code>, <code>FAILED</code>, ...).
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code tasks} property.
     *
     * @return the value, never null
     */
    public List<ReplicationTaskResponse> tasks() {
        return Utils.required(tasks, "tasks");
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
        ReplicationConnectorResponse that = (ReplicationConnectorResponse) o;
        return Objects.equals(name, that.name)
                && Objects.equals(state, that.state)
                && Objects.equals(tasks, that.tasks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, state, tasks, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReplicationConnectorResponse{"
                + "name="
                + name
                + ", state="
                + state
                + ", tasks="
                + tasks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReplicationConnectorResponse}. */
    public static final class Builder {
        private String name;
        private String state;
        private List<ReplicationTaskResponse> tasks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The Connect state of the connector (<code>RUNNING</code>, <code>FAILED</code>, ...).
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code tasks} property.
         *
         * @param tasks the value
         * @return this builder
         */
        public Builder tasks(List<ReplicationTaskResponse> tasks) {
            this.tasks = Utils.mutableList(tasks);
            return this;
        }

        /**
         * Adds an item to {@code tasks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTasksItem(ReplicationTaskResponse item) {
            if (this.tasks == null) {
                this.tasks = new ArrayList<>();
            }
            this.tasks.add(item);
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
         * The {@code ReplicationConnectorResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReplicationConnectorResponse build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(tasks, "tasks");
            return new ReplicationConnectorResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReplicationConnectorResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReplicationConnectorResponse fromJson(String json) {
        return Utils.parse(json, ReplicationConnectorResponse.class);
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
