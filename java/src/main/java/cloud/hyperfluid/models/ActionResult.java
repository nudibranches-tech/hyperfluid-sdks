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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Result of executing an [<code>ActionType</code>] — the DML ran (and was audited via query
 * history); this reports the outcome, not the affected rows.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ActionResult {
    @JsonProperty("action_type_id")
    private UUID actionTypeId;

    @JsonProperty("executed")
    private Boolean executed;

    @JsonProperty("message")
    private String message;

    @JsonProperty("operation")
    private String operation;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ActionResult() {}

    private ActionResult(Builder builder) {
        this.actionTypeId = builder.actionTypeId;
        this.executed = builder.executed;
        this.message = builder.message;
        this.operation = builder.operation;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ActionResult}.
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
        builder.actionTypeId = actionTypeId;
        builder.executed = executed;
        builder.message = message;
        builder.operation = operation;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action_type_id} property.
     *
     * @return the value, never null
     */
    public UUID actionTypeId() {
        return Utils.required(actionTypeId, "action_type_id");
    }

    /**
     * The {@code executed} property.
     *
     * @return the value, never null
     */
    public Boolean executed() {
        return Utils.required(executed, "executed");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The {@code operation} property.
     *
     * @return the value, never null
     */
    public String operation() {
        return Utils.required(operation, "operation");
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
        ActionResult that = (ActionResult) o;
        return Objects.equals(actionTypeId, that.actionTypeId)
                && Objects.equals(executed, that.executed)
                && Objects.equals(message, that.message)
                && Objects.equals(operation, that.operation)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actionTypeId, executed, message, operation, additionalProperties);
    }

    @Override
    public String toString() {
        return "ActionResult{"
                + "actionTypeId="
                + actionTypeId
                + ", executed="
                + executed
                + ", message="
                + message
                + ", operation="
                + operation
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ActionResult}. */
    public static final class Builder {
        private UUID actionTypeId;
        private Boolean executed;
        private String message;
        private String operation;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action_type_id} property.
         *
         * @param actionTypeId the value
         * @return this builder
         */
        public Builder actionTypeId(UUID actionTypeId) {
            this.actionTypeId = actionTypeId;
            return this;
        }

        /**
         * The {@code executed} property.
         *
         * @param executed the value
         * @return this builder
         */
        public Builder executed(Boolean executed) {
            this.executed = executed;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The {@code operation} property.
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = operation;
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
         * The {@code ActionResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ActionResult build() {
            Utils.checkRequired(actionTypeId, "action_type_id");
            Utils.checkRequired(executed, "executed");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(operation, "operation");
            return new ActionResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code ActionResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ActionResult fromJson(String json) {
        return Utils.parse(json, ActionResult.class);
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
