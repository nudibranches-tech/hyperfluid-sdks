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

/**
 * A governed, parameterized write-back to an object type's backing Iceberg table — the Kinetic
 * layer's unit. Declares WHAT a write may do (target, operation, parameter shape); executing it
 * builds ONE constrained DML statement run through the caller's JWT (Vauban/OPA + Trino authorize
 * the actual write, and it is recorded in query history). Never arbitrary DML.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ActionType {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("creator_id")
    private UUID creatorId;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("object_type_id")
    private UUID objectTypeId;

    @JsonProperty("operation")
    private String operation;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("parameters")
    private List<ActionParameter> parameters;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ActionType() {}

    private ActionType(Builder builder) {
        this.apiName = builder.apiName;
        this.createdAt = builder.createdAt;
        this.creatorId = builder.creatorId;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.id = builder.id;
        this.objectTypeId = builder.objectTypeId;
        this.operation = builder.operation;
        this.organizationId = builder.organizationId;
        this.parameters = Utils.copyList(builder.parameters);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ActionType}.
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
        builder.createdAt = createdAt;
        builder.creatorId = creatorId;
        builder.description = description;
        builder.displayName = displayName;
        builder.id = id;
        builder.objectTypeId = objectTypeId;
        builder.operation = operation;
        builder.organizationId = organizationId;
        builder.parameters = Utils.mutableList(parameters);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Stable machine name, unique per org. Immutable after creation (same rationale as [<code>
     * ObjectType::api_name</code>]).
     *
     * @return the value, never null
     */
    public String apiName() {
        return Utils.required(apiName, "api_name");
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
     * The {@code creator_id} property.
     *
     * @return the value, never null
     */
    public UUID creatorId() {
        return Utils.required(creatorId, "creator_id");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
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
     * One of [<code>ACTION_OPERATIONS</code>].
     *
     * @return the value, never null
     */
    public String operation() {
        return Utils.required(operation, "operation");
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
     * Decoded straight from the JSONB <code>parameters</code> column.
     *
     * @return the value, never null
     */
    public List<ActionParameter> parameters() {
        return Utils.required(parameters, "parameters");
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
        ActionType that = (ActionType) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creatorId, that.creatorId)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(id, that.id)
                && Objects.equals(objectTypeId, that.objectTypeId)
                && Objects.equals(operation, that.operation)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(parameters, that.parameters)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                createdAt,
                creatorId,
                description,
                displayName,
                id,
                objectTypeId,
                operation,
                organizationId,
                parameters,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ActionType{"
                + "apiName="
                + apiName
                + ", createdAt="
                + createdAt
                + ", creatorId="
                + creatorId
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", id="
                + id
                + ", objectTypeId="
                + objectTypeId
                + ", operation="
                + operation
                + ", organizationId="
                + organizationId
                + ", parameters="
                + parameters
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ActionType}. */
    public static final class Builder {
        private String apiName;
        private OffsetDateTime createdAt;
        private UUID creatorId;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private UUID id;
        private UUID objectTypeId;
        private String operation;
        private UUID organizationId;
        private List<ActionParameter> parameters;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Stable machine name, unique per org. Immutable after creation (same rationale as [<code>
         * ObjectType::api_name</code>]).
         *
         * @param apiName the value
         * @return this builder
         */
        public Builder apiName(String apiName) {
            this.apiName = apiName;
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
         * The {@code creator_id} property.
         *
         * @param creatorId the value
         * @return this builder
         */
        public Builder creatorId(UUID creatorId) {
            this.creatorId = creatorId;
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
         * One of [<code>ACTION_OPERATIONS</code>].
         *
         * @param operation the value
         * @return this builder
         */
        public Builder operation(String operation) {
            this.operation = operation;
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
         * Decoded straight from the JSONB <code>parameters</code> column.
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
         * The {@code ActionType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ActionType build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(creatorId, "creator_id");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(objectTypeId, "object_type_id");
            Utils.checkRequired(operation, "operation");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(parameters, "parameters");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ActionType(this);
        }
    }

    /**
     * Parse {@code json} as {@code ActionType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ActionType fromJson(String json) {
        return Utils.parse(json, ActionType.class);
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
