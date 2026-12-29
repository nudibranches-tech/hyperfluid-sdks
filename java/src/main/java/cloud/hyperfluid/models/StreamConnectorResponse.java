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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StreamConnectorResponse {
    @JsonProperty("config")
    private Map<String, Object> config;

    @JsonProperty("connector_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> connectorState = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("has_credentials")
    private Boolean hasCredentials;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kafka_service_id")
    private UUID kafkaServiceId;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StreamConnectorStateDto> state = JsonField.missing();

    @JsonProperty("tasks")
    private List<StreamConnectorTaskResponse> tasks;

    @JsonProperty("tasks_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tasksMax = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StreamConnectorResponse() {}

    private StreamConnectorResponse(Builder builder) {
        this.config = Utils.copyMap(builder.config);
        this.connectorState = builder.connectorState;
        this.createdAt = builder.createdAt;
        this.harborId = builder.harborId;
        this.hasCredentials = builder.hasCredentials;
        this.id = builder.id;
        this.kafkaServiceId = builder.kafkaServiceId;
        this.kind = builder.kind;
        this.message = builder.message;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.state = builder.state;
        this.tasks = Utils.copyList(builder.tasks);
        this.tasksMax = builder.tasksMax;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StreamConnectorResponse}.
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
        builder.config = Utils.mutableMap(config);
        builder.connectorState = connectorState;
        builder.createdAt = createdAt;
        builder.harborId = harborId;
        builder.hasCredentials = hasCredentials;
        builder.id = id;
        builder.kafkaServiceId = kafkaServiceId;
        builder.kind = kind;
        builder.message = message;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.state = state;
        builder.tasks = Utils.mutableList(tasks);
        builder.tasksMax = tasksMax;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> config() {
        return Utils.required(config, "config");
    }

    /**
     * The Kafka Connect state of the connector (<code>RUNNING</code>, <code>FAILED</code>...).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> connectorState() {
        return connectorState.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Whether the connector holds credentials. Their values are never returned.
     *
     * @return the value, never null
     */
    public Boolean hasCredentials() {
        return Utils.required(hasCredentials, "has_credentials");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kafka_service_id} property.
     *
     * @return the value, never null
     */
    public UUID kafkaServiceId() {
        return Utils.required(kafkaServiceId, "kafka_service_id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * <code>Pending</code>, <code>Running</code>, <code>Paused</code>, <code>Stopped</code>, <code>
     * Failed</code> or <code>Deleting</code>.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<StreamConnectorStateDto> state() {
        return state.asOptional();
    }

    /**
     * The {@code tasks} property.
     *
     * @return the value, never null
     */
    public List<StreamConnectorTaskResponse> tasks() {
        return Utils.required(tasks, "tasks");
    }

    /**
     * The {@code tasks_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tasksMax() {
        return tasksMax.asOptional();
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        StreamConnectorResponse that = (StreamConnectorResponse) o;
        return Objects.equals(config, that.config)
                && Objects.equals(connectorState, that.connectorState)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(hasCredentials, that.hasCredentials)
                && Objects.equals(id, that.id)
                && Objects.equals(kafkaServiceId, that.kafkaServiceId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(state, that.state)
                && Objects.equals(tasks, that.tasks)
                && Objects.equals(tasksMax, that.tasksMax)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                connectorState,
                createdAt,
                harborId,
                hasCredentials,
                id,
                kafkaServiceId,
                kind,
                message,
                name,
                organizationId,
                phase,
                state,
                tasks,
                tasksMax,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StreamConnectorResponse{"
                + "config="
                + config
                + ", connectorState="
                + connectorState
                + ", createdAt="
                + createdAt
                + ", harborId="
                + harborId
                + ", hasCredentials="
                + hasCredentials
                + ", id="
                + id
                + ", kafkaServiceId="
                + kafkaServiceId
                + ", kind="
                + kind
                + ", message="
                + message
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", state="
                + state
                + ", tasks="
                + tasks
                + ", tasksMax="
                + tasksMax
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StreamConnectorResponse}. */
    public static final class Builder {
        private Map<String, Object> config;
        private JsonField<String> connectorState = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID harborId;
        private Boolean hasCredentials;
        private UUID id;
        private UUID kafkaServiceId;
        private String kind;
        private JsonField<String> message = JsonField.missing();
        private String name;
        private UUID organizationId;
        private String phase;
        private JsonField<StreamConnectorStateDto> state = JsonField.missing();
        private List<StreamConnectorTaskResponse> tasks;
        private JsonField<Integer> tasksMax = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(Map<String, Object> config) {
            this.config = Utils.mutableMap(config);
            return this;
        }

        /**
         * Puts an entry in {@code config}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConfigItem(String key, Object item) {
            if (this.config == null) {
                this.config = new LinkedHashMap<>();
            }
            this.config.put(key, item);
            return this;
        }

        /**
         * The Kafka Connect state of the connector (<code>RUNNING</code>, <code>FAILED</code>...).
         *
         * @param connectorState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder connectorState(String connectorState) {
            this.connectorState = JsonField.ofNullable(connectorState);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Whether the connector holds credentials. Their values are never returned.
         *
         * @param hasCredentials the value
         * @return this builder
         */
        public Builder hasCredentials(Boolean hasCredentials) {
            this.hasCredentials = hasCredentials;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kafka_service_id} property.
         *
         * @param kafkaServiceId the value
         * @return this builder
         */
        public Builder kafkaServiceId(UUID kafkaServiceId) {
            this.kafkaServiceId = kafkaServiceId;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * <code>Pending</code>, <code>Running</code>, <code>Paused</code>, <code>Stopped</code>,
         * <code>Failed</code> or <code>Deleting</code>.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder state(StreamConnectorStateDto state) {
            this.state = JsonField.ofNullable(state);
            return this;
        }

        /**
         * The {@code tasks} property.
         *
         * @param tasks the value
         * @return this builder
         */
        public Builder tasks(List<StreamConnectorTaskResponse> tasks) {
            this.tasks = Utils.mutableList(tasks);
            return this;
        }

        /**
         * Adds an item to {@code tasks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTasksItem(StreamConnectorTaskResponse item) {
            if (this.tasks == null) {
                this.tasks = new ArrayList<>();
            }
            this.tasks.add(item);
            return this;
        }

        /**
         * The {@code tasks_max} property.
         *
         * @param tasksMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tasksMax(Integer tasksMax) {
            this.tasksMax = JsonField.ofNullable(tasksMax);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code StreamConnectorResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StreamConnectorResponse build() {
            Utils.checkRequired(config, "config");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(hasCredentials, "has_credentials");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kafkaServiceId, "kafka_service_id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(tasks, "tasks");
            Utils.checkRequired(updatedAt, "updated_at");
            return new StreamConnectorResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code StreamConnectorResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StreamConnectorResponse fromJson(String json) {
        return Utils.parse(json, StreamConnectorResponse.class);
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
