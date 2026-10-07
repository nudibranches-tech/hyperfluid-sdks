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
 * One proposed [<code>PropertyDefinition</code>] on a [<code>ProposedObjectType</code>].
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProposedProperty {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("data_type")
    private String dataType;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("is_primary_key")
    private Boolean isPrimaryKey;

    @JsonProperty("is_title")
    private Boolean isTitle;

    @JsonProperty("source_column")
    private String sourceColumn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProposedProperty() {}

    private ProposedProperty(Builder builder) {
        this.apiName = builder.apiName;
        this.dataType = builder.dataType;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.isPrimaryKey = builder.isPrimaryKey;
        this.isTitle = builder.isTitle;
        this.sourceColumn = builder.sourceColumn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProposedProperty}.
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
        builder.dataType = dataType;
        builder.description = description;
        builder.displayName = displayName;
        builder.isPrimaryKey = isPrimaryKey;
        builder.isTitle = isTitle;
        builder.sourceColumn = sourceColumn;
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
     * One of string|integer|double|boolean|date|timestamp (open-ended like [<code>
     * PropertyDefinition::data_type</code>] — not validated against a closed set, since the
     * vocabulary is free-form by design).
     *
     * @return the value, never null
     */
    public String dataType() {
        return Utils.required(dataType, "data_type");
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
     * The {@code is_primary_key} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> isPrimaryKey() {
        return Optional.ofNullable(isPrimaryKey);
    }

    /**
     * The {@code is_title} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> isTitle() {
        return Optional.ofNullable(isTitle);
    }

    /**
     * The {@code source_column} property.
     *
     * @return the value, never null
     */
    public String sourceColumn() {
        return Utils.required(sourceColumn, "source_column");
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
        ProposedProperty that = (ProposedProperty) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(dataType, that.dataType)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(isPrimaryKey, that.isPrimaryKey)
                && Objects.equals(isTitle, that.isTitle)
                && Objects.equals(sourceColumn, that.sourceColumn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                dataType,
                description,
                displayName,
                isPrimaryKey,
                isTitle,
                sourceColumn,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ProposedProperty{"
                + "apiName="
                + apiName
                + ", dataType="
                + dataType
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", isPrimaryKey="
                + isPrimaryKey
                + ", isTitle="
                + isTitle
                + ", sourceColumn="
                + sourceColumn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProposedProperty}. */
    public static final class Builder {
        private String apiName;
        private String dataType;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private Boolean isPrimaryKey;
        private Boolean isTitle;
        private String sourceColumn;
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
         * One of string|integer|double|boolean|date|timestamp (open-ended like [<code>
         * PropertyDefinition::data_type</code>] — not validated against a closed set, since the
         * vocabulary is free-form by design).
         *
         * @param dataType the value
         * @return this builder
         */
        public Builder dataType(String dataType) {
            this.dataType = dataType;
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
         * The {@code is_primary_key} property.
         *
         * @param isPrimaryKey the value
         * @return this builder
         */
        public Builder isPrimaryKey(Boolean isPrimaryKey) {
            this.isPrimaryKey = isPrimaryKey;
            return this;
        }

        /**
         * The {@code is_title} property.
         *
         * @param isTitle the value
         * @return this builder
         */
        public Builder isTitle(Boolean isTitle) {
            this.isTitle = isTitle;
            return this;
        }

        /**
         * The {@code source_column} property.
         *
         * @param sourceColumn the value
         * @return this builder
         */
        public Builder sourceColumn(String sourceColumn) {
            this.sourceColumn = sourceColumn;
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
         * The {@code ProposedProperty}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProposedProperty build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(dataType, "data_type");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(sourceColumn, "source_column");
            return new ProposedProperty(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProposedProperty}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProposedProperty fromJson(String json) {
        return Utils.parse(json, ProposedProperty.class);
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
