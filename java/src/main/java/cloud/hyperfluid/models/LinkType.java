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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A typed, directed relationship between two Object Types — the analogue of a JOIN between their
 * backing tables. Relationships are modelled explicitly, never inferred.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LinkType {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("cardinality")
    private String cardinality;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("source_object_type_id")
    private UUID sourceObjectTypeId;

    @JsonProperty("source_property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceProperty = JsonField.missing();

    @JsonProperty("target_object_type_id")
    private UUID targetObjectTypeId;

    @JsonProperty("target_property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> targetProperty = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LinkType() {}

    private LinkType(Builder builder) {
        this.apiName = builder.apiName;
        this.cardinality = builder.cardinality;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.sourceObjectTypeId = builder.sourceObjectTypeId;
        this.sourceProperty = builder.sourceProperty;
        this.targetObjectTypeId = builder.targetObjectTypeId;
        this.targetProperty = builder.targetProperty;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LinkType}.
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
        builder.cardinality = cardinality;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.displayName = displayName;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.sourceObjectTypeId = sourceObjectTypeId;
        builder.sourceProperty = sourceProperty;
        builder.targetObjectTypeId = targetObjectTypeId;
        builder.targetProperty = targetProperty;
        builder.updatedAt = updatedAt;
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
     * <code>one_to_one</code>, <code>one_to_many</code> or <code>many_to_many</code>.
     *
     * @return the value, never null
     */
    public String cardinality() {
        return Utils.required(cardinality, "cardinality");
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code source_object_type_id} property.
     *
     * @return the value, never null
     */
    public UUID sourceObjectTypeId() {
        return Utils.required(sourceObjectTypeId, "source_object_type_id");
    }

    /**
     * The {@code source_property} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceProperty() {
        return sourceProperty.asOptional();
    }

    /**
     * The {@code target_object_type_id} property.
     *
     * @return the value, never null
     */
    public UUID targetObjectTypeId() {
        return Utils.required(targetObjectTypeId, "target_object_type_id");
    }

    /**
     * The {@code target_property} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> targetProperty() {
        return targetProperty.asOptional();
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
        LinkType that = (LinkType) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(cardinality, that.cardinality)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(sourceObjectTypeId, that.sourceObjectTypeId)
                && Objects.equals(sourceProperty, that.sourceProperty)
                && Objects.equals(targetObjectTypeId, that.targetObjectTypeId)
                && Objects.equals(targetProperty, that.targetProperty)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                cardinality,
                createdAt,
                description,
                displayName,
                id,
                organizationId,
                sourceObjectTypeId,
                sourceProperty,
                targetObjectTypeId,
                targetProperty,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LinkType{"
                + "apiName="
                + apiName
                + ", cardinality="
                + cardinality
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", id="
                + id
                + ", organizationId="
                + organizationId
                + ", sourceObjectTypeId="
                + sourceObjectTypeId
                + ", sourceProperty="
                + sourceProperty
                + ", targetObjectTypeId="
                + targetObjectTypeId
                + ", targetProperty="
                + targetProperty
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LinkType}. */
    public static final class Builder {
        private String apiName;
        private String cardinality;
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private UUID id;
        private UUID organizationId;
        private UUID sourceObjectTypeId;
        private JsonField<String> sourceProperty = JsonField.missing();
        private UUID targetObjectTypeId;
        private JsonField<String> targetProperty = JsonField.missing();
        private OffsetDateTime updatedAt;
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
         * <code>one_to_one</code>, <code>one_to_many</code> or <code>many_to_many</code>.
         *
         * @param cardinality the value
         * @return this builder
         */
        public Builder cardinality(String cardinality) {
            this.cardinality = cardinality;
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
         * The {@code source_object_type_id} property.
         *
         * @param sourceObjectTypeId the value
         * @return this builder
         */
        public Builder sourceObjectTypeId(UUID sourceObjectTypeId) {
            this.sourceObjectTypeId = sourceObjectTypeId;
            return this;
        }

        /**
         * The {@code source_property} property.
         *
         * @param sourceProperty the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceProperty(String sourceProperty) {
            this.sourceProperty = JsonField.ofNullable(sourceProperty);
            return this;
        }

        /**
         * The {@code target_object_type_id} property.
         *
         * @param targetObjectTypeId the value
         * @return this builder
         */
        public Builder targetObjectTypeId(UUID targetObjectTypeId) {
            this.targetObjectTypeId = targetObjectTypeId;
            return this;
        }

        /**
         * The {@code target_property} property.
         *
         * @param targetProperty the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetProperty(String targetProperty) {
            this.targetProperty = JsonField.ofNullable(targetProperty);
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
         * The {@code LinkType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LinkType build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(cardinality, "cardinality");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(sourceObjectTypeId, "source_object_type_id");
            Utils.checkRequired(targetObjectTypeId, "target_object_type_id");
            Utils.checkRequired(updatedAt, "updated_at");
            return new LinkType(this);
        }
    }

    /**
     * Parse {@code json} as {@code LinkType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LinkType fromJson(String json) {
        return Utils.parse(json, LinkType.class);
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
