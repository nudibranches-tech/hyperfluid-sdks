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

/**
 * <code>api_name</code> and <code>object_type_id</code> are deliberately absent — like [<code>
 * ObjectType::api_name</code>] and a link's endpoints, they are the action's structural identity;
 * retargeting is modelled as delete+recreate.
 *
 * <p>PATCH semantics are COALESCE-based: an absent/<code>null</code> field is left unchanged, and
 * the nullable <code>description</code> cannot be cleared back to <code>NULL</code> via PATCH (
 * <code>parameters</code> is not nullable — send <code>[]</code> to empty it).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateActionTypeRequest {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("operation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> operation = JsonField.missing();

    @JsonProperty("parameters")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ActionParameter>> parameters = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateActionTypeRequest() {}

    private UpdateActionTypeRequest(Builder builder) {
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.operation = builder.operation;
        this.parameters = builder.parameters.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateActionTypeRequest}.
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
        builder.description = description;
        builder.displayName = displayName;
        builder.operation = operation;
        builder.parameters = parameters.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * One of [<code>ACTION_OPERATIONS</code>] when present (validated by the service).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> operation() {
        return operation.asOptional();
    }

    /**
     * The {@code parameters} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ActionParameter>> parameters() {
        return parameters.asOptional();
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
        UpdateActionTypeRequest that = (UpdateActionTypeRequest) o;
        return Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(operation, that.operation)
                && Objects.equals(parameters, that.parameters)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, displayName, operation, parameters, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateActionTypeRequest{"
                + "description="
                + description
                + ", displayName="
                + displayName
                + ", operation="
                + operation
                + ", parameters="
                + parameters
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateActionTypeRequest}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> operation = JsonField.missing();
        private JsonField<List<ActionParameter>> parameters = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * One of [<code>ACTION_OPERATIONS</code>] when present (validated by the service).
         *
         * @param operation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = JsonField.ofNullable(operation);
            return this;
        }

        /**
         * The {@code parameters} property.
         *
         * @param parameters the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parameters(List<ActionParameter> parameters) {
            this.parameters = JsonField.ofNullable(Utils.mutableList(parameters));
            return this;
        }

        /**
         * Adds an item to {@code parameters}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addParametersItem(ActionParameter item) {
            List<ActionParameter> items = this.parameters.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.parameters = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdateActionTypeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateActionTypeRequest build() {
            return new UpdateActionTypeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateActionTypeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateActionTypeRequest fromJson(String json) {
        return Utils.parse(json, UpdateActionTypeRequest.class);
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
