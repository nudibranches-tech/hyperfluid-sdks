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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateActionTypeRequest {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("object_type_id")
    private UUID objectTypeId;

    @JsonProperty("operation")
    private String operation;

    @JsonProperty("parameters")
    private List<ActionParameter> parameters;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateActionTypeRequest() {}

    private CreateActionTypeRequest(Builder builder) {
        this.apiName = builder.apiName;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.objectTypeId = builder.objectTypeId;
        this.operation = builder.operation;
        this.parameters = Utils.copyList(builder.parameters);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateActionTypeRequest}.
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
        builder.apiName = apiName;
        builder.description = description;
        builder.displayName = displayName;
        builder.objectTypeId = objectTypeId;
        builder.operation = operation;
        builder.parameters = Utils.mutableList(parameters);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code api_name} property.
     *
     * @return the value, never null
     */
    public String apiName() {
        return Utils.required(apiName, "api_name");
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
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The {@code object_type_id} property.
     *
     * @return the value, never null
     */
    public UUID objectTypeId() {
        return Utils.required(objectTypeId, "object_type_id");
    }

    /**
     * One of [<code>ACTION_OPERATIONS</code>] (validated by the service).
     *
     * @return the value, never null
     */
    public String operation() {
        return Utils.required(operation, "operation");
    }

    /**
     * The {@code parameters} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ActionParameter>> parameters() {
        return Optional.ofNullable(parameters);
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
        CreateActionTypeRequest that = (CreateActionTypeRequest) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(objectTypeId, that.objectTypeId)
                && Objects.equals(operation, that.operation)
                && Objects.equals(parameters, that.parameters)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                description,
                displayName,
                objectTypeId,
                operation,
                parameters,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateActionTypeRequest{"
                + "apiName="
                + apiName
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", objectTypeId="
                + objectTypeId
                + ", operation="
                + operation
                + ", parameters="
                + parameters
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateActionTypeRequest}. */
    public static final class Builder {
        private String apiName;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private UUID objectTypeId;
        private String operation;
        private List<ActionParameter> parameters;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code api_name} property.
         *
         * @param apiName the value
         * @return this builder
         */
        public Builder apiName(String apiName) {
            this.apiName = apiName;
            return this;
        }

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
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The {@code object_type_id} property.
         *
         * @param objectTypeId the value
         * @return this builder
         */
        public Builder objectTypeId(UUID objectTypeId) {
            this.objectTypeId = objectTypeId;
            return this;
        }

        /**
         * One of [<code>ACTION_OPERATIONS</code>] (validated by the service).
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = operation;
            return this;
        }

        /**
         * The {@code parameters} property.
         *
         * @param parameters the value
         * @return this builder
         */
        public Builder parameters(List<ActionParameter> parameters) {
            this.parameters = Utils.mutableList(parameters);
            return this;
        }

        /**
         * Adds an item to {@code parameters}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addParametersItem(ActionParameter item) {
            if (this.parameters == null) {
                this.parameters = new ArrayList<>();
            }
            this.parameters.add(item);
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
         * The {@code CreateActionTypeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateActionTypeRequest build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(objectTypeId, "object_type_id");
            Utils.checkRequired(operation, "operation");
            return new CreateActionTypeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateActionTypeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateActionTypeRequest fromJson(String json) {
        return Utils.parse(json, CreateActionTypeRequest.class);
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
