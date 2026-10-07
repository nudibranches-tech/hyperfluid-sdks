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
 * Body for <code>POST /ontology/action-types/{id}/execute</code> — the caller-supplied values,
 * keyed by parameter <code>api_name</code>. <code>primary_key</code> identifies the target row and
 * is required for <code>modify</code>/<code>delete</code> (ignored for <code>create</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExecuteActionRequest {
    @JsonProperty("parameters")
    private Map<String, Object> parameters;

    @JsonProperty("primary_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> primaryKey = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExecuteActionRequest() {}

    private ExecuteActionRequest(Builder builder) {
        this.parameters = Utils.copyMap(builder.parameters);
        this.primaryKey = builder.primaryKey;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExecuteActionRequest}.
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
        builder.parameters = Utils.mutableMap(parameters);
        builder.primaryKey = primaryKey;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>parameter api_name -&gt; value</code>. Each key must name a declared parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> parameters() {
        return Optional.ofNullable(parameters);
    }

    /**
     * Primary-key value of the row to modify/delete (rendered via the PK property's typed literal).
     * Required for <code>modify</code>/<code>delete</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> primaryKey() {
        return primaryKey.asOptional();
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
        ExecuteActionRequest that = (ExecuteActionRequest) o;
        return Objects.equals(parameters, that.parameters)
                && Objects.equals(primaryKey, that.primaryKey)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parameters, primaryKey, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExecuteActionRequest{"
                + "parameters="
                + parameters
                + ", primaryKey="
                + primaryKey
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExecuteActionRequest}. */
    public static final class Builder {
        private Map<String, Object> parameters;
        private JsonField<String> primaryKey = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>parameter api_name -&gt; value</code>. Each key must name a declared parameter.
         *
         * @param parameters the value
         * @return this builder
         */
        public Builder parameters(Map<String, Object> parameters) {
            this.parameters = Utils.mutableMap(parameters);
            return this;
        }

        /**
         * Puts an entry in {@code parameters}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putParametersItem(String key, Object item) {
            if (this.parameters == null) {
                this.parameters = new LinkedHashMap<>();
            }
            this.parameters.put(key, item);
            return this;
        }

        /**
         * Primary-key value of the row to modify/delete (rendered via the PK property's typed
         * literal). Required for <code>modify</code>/<code>delete</code>.
         *
         * @param primaryKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder primaryKey(String primaryKey) {
            this.primaryKey = JsonField.ofNullable(primaryKey);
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
         * The {@code ExecuteActionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExecuteActionRequest build() {
            return new ExecuteActionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExecuteActionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExecuteActionRequest fromJson(String json) {
        return Utils.parse(json, ExecuteActionRequest.class);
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
