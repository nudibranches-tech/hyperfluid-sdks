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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A create. Not <code>Debug</code>: it carries the credentials.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateStreamConnectorRequest {
    @JsonProperty("config")
    private Map<String, Object> config;

    @JsonProperty("credentials")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> credentials = JsonField.missing();

    @JsonProperty("kafka_service_id")
    private UUID kafkaServiceId;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StreamConnectorStateDto> state = JsonField.missing();

    @JsonProperty("tasks_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tasksMax = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateStreamConnectorRequest() {}

    private CreateStreamConnectorRequest(Builder builder) {
        this.config = Utils.copyMap(builder.config);
        this.credentials = builder.credentials.map(Utils::copyMap);
        this.kafkaServiceId = builder.kafkaServiceId;
        this.kind = builder.kind;
        this.name = builder.name;
        this.state = builder.state;
        this.tasksMax = builder.tasksMax;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateStreamConnectorRequest}.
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
        builder.credentials = credentials.map(Utils::mutableMap);
        builder.kafkaServiceId = kafkaServiceId;
        builder.kind = kind;
        builder.name = name;
        builder.state = state;
        builder.tasksMax = tasksMax;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The config of the kind: <code>{"&lt;member&gt;": {...}}</code>, exactly the member the kind
     * names.
     *
     * @return the value, never null
     */
    public Map<String, Object> config() {
        return Utils.required(config, "config");
    }

    /**
     * Secret values (<code>token</code>, <code>username</code>, <code>password</code> as the kind
     * allows). Never returned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> credentials() {
        return credentials.asOptional();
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
     * A kind of the catalog (<code>GET .../stream-connectors/catalog</code>). Immutable.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * A DNS label, unique in the environment.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
     * At most the catalog maximum of the kind. Absent: the catalog default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tasksMax() {
        return tasksMax.asOptional();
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
        CreateStreamConnectorRequest that = (CreateStreamConnectorRequest) o;
        return Objects.equals(config, that.config)
                && Objects.equals(credentials, that.credentials)
                && Objects.equals(kafkaServiceId, that.kafkaServiceId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(state, that.state)
                && Objects.equals(tasksMax, that.tasksMax)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                credentials,
                kafkaServiceId,
                kind,
                name,
                state,
                tasksMax,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateStreamConnectorRequest{"
                + "config="
                + config
                + ", credentials="
                + credentials
                + ", kafkaServiceId="
                + kafkaServiceId
                + ", kind="
                + kind
                + ", name="
                + name
                + ", state="
                + state
                + ", tasksMax="
                + tasksMax
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateStreamConnectorRequest}. */
    public static final class Builder {
        private Map<String, Object> config;
        private JsonField<Map<String, String>> credentials = JsonField.missing();
        private UUID kafkaServiceId;
        private String kind;
        private String name;
        private JsonField<StreamConnectorStateDto> state = JsonField.missing();
        private JsonField<Integer> tasksMax = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The config of the kind: <code>{"&lt;member&gt;": {...}}</code>, exactly the member the
         * kind names.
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
         * Secret values (<code>token</code>, <code>username</code>, <code>password</code> as the
         * kind allows). Never returned.
         *
         * @param credentials the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credentials(Map<String, String> credentials) {
            this.credentials = JsonField.ofNullable(Utils.mutableMap(credentials));
            return this;
        }

        /**
         * Puts an entry in {@code credentials}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCredentialsItem(String key, String item) {
            Map<String, String> items = this.credentials.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.credentials = JsonField.ofNullable(items);
            }
            items.put(key, item);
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
         * A kind of the catalog (<code>GET .../stream-connectors/catalog</code>). Immutable.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * A DNS label, unique in the environment.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * At most the catalog maximum of the kind. Absent: the catalog default.
         *
         * @param tasksMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tasksMax(Integer tasksMax) {
            this.tasksMax = JsonField.ofNullable(tasksMax);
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
         * The {@code CreateStreamConnectorRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateStreamConnectorRequest build() {
            Utils.checkRequired(config, "config");
            Utils.checkRequired(kafkaServiceId, "kafka_service_id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new CreateStreamConnectorRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateStreamConnectorRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateStreamConnectorRequest fromJson(String json) {
        return Utils.parse(json, CreateStreamConnectorRequest.class);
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
