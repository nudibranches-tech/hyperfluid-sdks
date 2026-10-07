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
 * One proposed [<code>LinkType</code>], with its endpoints named by <code>api_name</code> (not
 * <code>Uuid</code> — those don't exist yet) so it can only ever reference an object type present
 * in the same proposal.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProposedLinkType {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("cardinality")
    private String cardinality;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("source_object_type")
    private String sourceObjectType;

    @JsonProperty("source_property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceProperty = JsonField.missing();

    @JsonProperty("target_object_type")
    private String targetObjectType;

    @JsonProperty("target_property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> targetProperty = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProposedLinkType() {}

    private ProposedLinkType(Builder builder) {
        this.apiName = builder.apiName;
        this.cardinality = builder.cardinality;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.sourceObjectType = builder.sourceObjectType;
        this.sourceProperty = builder.sourceProperty;
        this.targetObjectType = builder.targetObjectType;
        this.targetProperty = builder.targetProperty;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProposedLinkType}.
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
        builder.sourceObjectType = sourceObjectType;
        builder.sourceProperty = sourceProperty;
        builder.targetObjectType = targetObjectType;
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
     * One of [<code>LINK_CARDINALITIES</code>] — re-validated by both <code>
     * OntologyCopilotService::generate</code> and <code>apply_proposal</code>; an invalid value is
     * dropped, never trusted as-is.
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
     * The {@code source_object_type} property.
     *
     * @return the value, never null
     */
    public String sourceObjectType() {
        return Utils.required(sourceObjectType, "source_object_type");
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
     * The {@code target_object_type} property.
     *
     * @return the value, never null
     */
    public String targetObjectType() {
        return Utils.required(targetObjectType, "target_object_type");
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
        ProposedLinkType that = (ProposedLinkType) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(cardinality, that.cardinality)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(sourceObjectType, that.sourceObjectType)
                && Objects.equals(sourceProperty, that.sourceProperty)
                && Objects.equals(targetObjectType, that.targetObjectType)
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
                sourceObjectType,
                sourceProperty,
                targetObjectType,
                targetProperty,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ProposedLinkType{"
                + "apiName="
                + apiName
                + ", cardinality="
                + cardinality
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", sourceObjectType="
                + sourceObjectType
                + ", sourceProperty="
                + sourceProperty
                + ", targetObjectType="
                + targetObjectType
                + ", targetProperty="
                + targetProperty
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProposedLinkType}. */
    public static final class Builder {
        private String apiName;
        private String cardinality;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private String sourceObjectType;
        private JsonField<String> sourceProperty = JsonField.missing();
        private String targetObjectType;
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
         * One of [<code>LINK_CARDINALITIES</code>] — re-validated by both <code>
         * OntologyCopilotService::generate</code> and <code>apply_proposal</code>; an invalid value
         * is dropped, never trusted as-is.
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
         * The {@code source_object_type} property.
         *
         * @param sourceObjectType the value
         * @return this builder
         */
        public Builder sourceObjectType(String sourceObjectType) {
            this.sourceObjectType = sourceObjectType;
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
         * The {@code target_object_type} property.
         *
         * @param targetObjectType the value
         * @return this builder
         */
        public Builder targetObjectType(String targetObjectType) {
            this.targetObjectType = targetObjectType;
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
         * The {@code ProposedLinkType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProposedLinkType build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(cardinality, "cardinality");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(sourceObjectType, "source_object_type");
            Utils.checkRequired(targetObjectType, "target_object_type");
            return new ProposedLinkType(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProposedLinkType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProposedLinkType fromJson(String json) {
        return Utils.parse(json, ProposedLinkType.class);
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
