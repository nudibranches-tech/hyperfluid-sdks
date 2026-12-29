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

/**
 * An edit. Not <code>Debug</code>: it carries the credentials. The kind is immutable.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateStreamConnectorRequest {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> config = JsonField.missing();

    @JsonProperty("credentials")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> credentials = JsonField.missing();

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<StreamConnectorStateDto> state = JsonField.missing();

    @JsonProperty("tasks_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tasksMax = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateStreamConnectorRequest() {}

    private UpdateStreamConnectorRequest(Builder builder) {
        this.config = builder.config.map(Utils::copyMap);
        this.credentials = builder.credentials.map(Utils::copyMap);
        this.state = builder.state;
        this.tasksMax = builder.tasksMax;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateStreamConnectorRequest}.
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
        builder.config = config.map(Utils::mutableMap);
        builder.credentials = credentials.map(Utils::mutableMap);
        builder.state = state;
        builder.tasksMax = tasksMax;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The whole new config of the connector's kind.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> config() {
        return config.asOptional();
    }

    /**
     * Replaces the whole credential set; an empty object removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> credentials() {
        return credentials.asOptional();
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
     * <code>null</code> clears the override: the catalog default applies.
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
        UpdateStreamConnectorRequest that = (UpdateStreamConnectorRequest) o;
        return Objects.equals(config, that.config)
                && Objects.equals(credentials, that.credentials)
                && Objects.equals(state, that.state)
                && Objects.equals(tasksMax, that.tasksMax)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(config, credentials, state, tasksMax, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateStreamConnectorRequest{"
                + "config="
                + config
                + ", credentials="
                + credentials
                + ", state="
                + state
                + ", tasksMax="
                + tasksMax
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateStreamConnectorRequest}. */
    public static final class Builder {
        private JsonField<Map<String, Object>> config = JsonField.missing();
        private JsonField<Map<String, String>> credentials = JsonField.missing();
        private JsonField<StreamConnectorStateDto> state = JsonField.missing();
        private JsonField<Integer> tasksMax = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The whole new config of the connector's kind.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(Map<String, Object> config) {
            this.config = JsonField.ofNullable(Utils.mutableMap(config));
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
            Map<String, Object> items = this.config.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.config = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * Replaces the whole credential set; an empty object removes it.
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
         * <code>null</code> clears the override: the catalog default applies.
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
         * The {@code UpdateStreamConnectorRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateStreamConnectorRequest build() {
            return new UpdateStreamConnectorRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateStreamConnectorRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateStreamConnectorRequest fromJson(String json) {
        return Utils.parse(json, UpdateStreamConnectorRequest.class);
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
