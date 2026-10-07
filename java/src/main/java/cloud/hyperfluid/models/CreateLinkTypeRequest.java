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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateLinkTypeRequest {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("cardinality")
    private String cardinality;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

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

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateLinkTypeRequest() {}

    private CreateLinkTypeRequest(Builder builder) {
        this.apiName = builder.apiName;
        this.cardinality = builder.cardinality;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.sourceObjectTypeId = builder.sourceObjectTypeId;
        this.sourceProperty = builder.sourceProperty;
        this.targetObjectTypeId = builder.targetObjectTypeId;
        this.targetProperty = builder.targetProperty;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateLinkTypeRequest}.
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
        builder.description = description;
        builder.displayName = displayName;
        builder.sourceObjectTypeId = sourceObjectTypeId;
        builder.sourceProperty = sourceProperty;
        builder.targetObjectTypeId = targetObjectTypeId;
        builder.targetProperty = targetProperty;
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
     * The {@code cardinality} property.
     *
     * @return the value, never null
     */
    public String cardinality() {
        return Utils.required(cardinality, "cardinality");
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
        CreateLinkTypeRequest that = (CreateLinkTypeRequest) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(cardinality, that.cardinality)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(sourceObjectTypeId, that.sourceObjectTypeId)
                && Objects.equals(sourceProperty, that.sourceProperty)
                && Objects.equals(targetObjectTypeId, that.targetObjectTypeId)
                && Objects.equals(targetProperty, that.targetProperty)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                cardinality,
                description,
                displayName,
                sourceObjectTypeId,
                sourceProperty,
                targetObjectTypeId,
                targetProperty,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateLinkTypeRequest{"
                + "apiName="
                + apiName
                + ", cardinality="
                + cardinality
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", sourceObjectTypeId="
                + sourceObjectTypeId
                + ", sourceProperty="
                + sourceProperty
                + ", targetObjectTypeId="
                + targetObjectTypeId
                + ", targetProperty="
                + targetProperty
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateLinkTypeRequest}. */
    public static final class Builder {
        private String apiName;
        private String cardinality;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private UUID sourceObjectTypeId;
        private JsonField<String> sourceProperty = JsonField.missing();
        private UUID targetObjectTypeId;
        private JsonField<String> targetProperty = JsonField.missing();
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
         * The {@code cardinality} property.
         *
         * @param cardinality the value
         * @return this builder
         */
        public Builder cardinality(String cardinality) {
            this.cardinality = cardinality;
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
         * The {@code CreateLinkTypeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateLinkTypeRequest build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(cardinality, "cardinality");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(sourceObjectTypeId, "source_object_type_id");
            Utils.checkRequired(targetObjectTypeId, "target_object_type_id");
            return new CreateLinkTypeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateLinkTypeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateLinkTypeRequest fromJson(String json) {
        return Utils.parse(json, CreateLinkTypeRequest.class);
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
