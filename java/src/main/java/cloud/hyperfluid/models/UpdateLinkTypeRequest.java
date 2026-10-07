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
 * The two endpoints (<code>source_object_type_id</code>/<code>target_object_type_id</code>) are
 * absent — like <code>ObjectType::api_name</code>, they are the link's structural identity;
 * retargeting a link is modelled as delete+recreate.
 *
 * <p>PATCH semantics are COALESCE-based: an absent/<code>null</code> field is left unchanged, and
 * the nullable join columns (<code>source_property</code>/ <code>target_property</code>) cannot be
 * cleared back to <code>NULL</code> via PATCH.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateLinkTypeRequest {
    @JsonProperty("cardinality")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cardinality = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("source_property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceProperty = JsonField.missing();

    @JsonProperty("target_property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> targetProperty = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateLinkTypeRequest() {}

    private UpdateLinkTypeRequest(Builder builder) {
        this.cardinality = builder.cardinality;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.sourceProperty = builder.sourceProperty;
        this.targetProperty = builder.targetProperty;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateLinkTypeRequest}.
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
        builder.cardinality = cardinality;
        builder.description = description;
        builder.displayName = displayName;
        builder.sourceProperty = sourceProperty;
        builder.targetProperty = targetProperty;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cardinality} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cardinality() {
        return cardinality.asOptional();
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
     * The {@code source_property} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceProperty() {
        return sourceProperty.asOptional();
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
        UpdateLinkTypeRequest that = (UpdateLinkTypeRequest) o;
        return Objects.equals(cardinality, that.cardinality)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(sourceProperty, that.sourceProperty)
                && Objects.equals(targetProperty, that.targetProperty)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cardinality,
                description,
                displayName,
                sourceProperty,
                targetProperty,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateLinkTypeRequest{"
                + "cardinality="
                + cardinality
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", sourceProperty="
                + sourceProperty
                + ", targetProperty="
                + targetProperty
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateLinkTypeRequest}. */
    public static final class Builder {
        private JsonField<String> cardinality = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> sourceProperty = JsonField.missing();
        private JsonField<String> targetProperty = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cardinality} property.
         *
         * @param cardinality the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cardinality(String cardinality) {
            this.cardinality = JsonField.ofNullable(cardinality);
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
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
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
         * The {@code UpdateLinkTypeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateLinkTypeRequest build() {
            return new UpdateLinkTypeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateLinkTypeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateLinkTypeRequest fromJson(String json) {
        return Utils.parse(json, UpdateLinkTypeRequest.class);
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
