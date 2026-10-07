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
 * PATCH semantics are COALESCE-based: an absent/<code>null</code> field is left unchanged, and a
 * nullable field (<code>description</code>, <code>source_column</code>) cannot be cleared back to
 * <code>NULL</code> via PATCH — remapping a property away from a physical column is delete+recreate
 * for now.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdatePropertyDefinitionRequest {
    @JsonProperty("data_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dataType = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("is_primary_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> isPrimaryKey = JsonField.missing();

    @JsonProperty("is_title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> isTitle = JsonField.missing();

    @JsonProperty("source_column")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceColumn = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdatePropertyDefinitionRequest() {}

    private UpdatePropertyDefinitionRequest(Builder builder) {
        this.dataType = builder.dataType;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.isPrimaryKey = builder.isPrimaryKey;
        this.isTitle = builder.isTitle;
        this.sourceColumn = builder.sourceColumn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdatePropertyDefinitionRequest}.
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
     * The {@code data_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dataType() {
        return dataType.asOptional();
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
     * The {@code is_primary_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> isPrimaryKey() {
        return isPrimaryKey.asOptional();
    }

    /**
     * The {@code is_title} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> isTitle() {
        return isTitle.asOptional();
    }

    /**
     * The {@code source_column} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceColumn() {
        return sourceColumn.asOptional();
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
        UpdatePropertyDefinitionRequest that = (UpdatePropertyDefinitionRequest) o;
        return Objects.equals(dataType, that.dataType)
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
        return "UpdatePropertyDefinitionRequest{"
                + "dataType="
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

    /** Builds {@link UpdatePropertyDefinitionRequest}. */
    public static final class Builder {
        private JsonField<String> dataType = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<Boolean> isPrimaryKey = JsonField.missing();
        private JsonField<Boolean> isTitle = JsonField.missing();
        private JsonField<String> sourceColumn = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_type} property.
         *
         * @param dataType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataType(String dataType) {
            this.dataType = JsonField.ofNullable(dataType);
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
         * The {@code is_primary_key} property.
         *
         * @param isPrimaryKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder isPrimaryKey(Boolean isPrimaryKey) {
            this.isPrimaryKey = JsonField.ofNullable(isPrimaryKey);
            return this;
        }

        /**
         * The {@code is_title} property.
         *
         * @param isTitle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder isTitle(Boolean isTitle) {
            this.isTitle = JsonField.ofNullable(isTitle);
            return this;
        }

        /**
         * The {@code source_column} property.
         *
         * @param sourceColumn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceColumn(String sourceColumn) {
            this.sourceColumn = JsonField.ofNullable(sourceColumn);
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
         * The {@code UpdatePropertyDefinitionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdatePropertyDefinitionRequest build() {
            return new UpdatePropertyDefinitionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdatePropertyDefinitionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdatePropertyDefinitionRequest fromJson(String json) {
        return Utils.parse(json, UpdatePropertyDefinitionRequest.class);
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
