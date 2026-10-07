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
public final class CreateObjectTypeRequest {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("backing_catalog")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backingCatalog = JsonField.missing();

    @JsonProperty("backing_schema")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backingSchema = JsonField.missing();

    @JsonProperty("backing_table")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backingTable = JsonField.missing();

    @JsonProperty("color")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> color = JsonField.missing();

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDockId = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("icon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> icon = JsonField.missing();

    @JsonProperty("plural_display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pluralDisplayName = JsonField.missing();

    @JsonProperty("primary_key_column")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> primaryKeyColumn = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateObjectTypeRequest() {}

    private CreateObjectTypeRequest(Builder builder) {
        this.apiName = builder.apiName;
        this.backingCatalog = builder.backingCatalog;
        this.backingSchema = builder.backingSchema;
        this.backingTable = builder.backingTable;
        this.color = builder.color;
        this.dataDockId = builder.dataDockId;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.icon = builder.icon;
        this.pluralDisplayName = builder.pluralDisplayName;
        this.primaryKeyColumn = builder.primaryKeyColumn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateObjectTypeRequest}.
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
        builder.backingCatalog = backingCatalog;
        builder.backingSchema = backingSchema;
        builder.backingTable = backingTable;
        builder.color = color;
        builder.dataDockId = dataDockId;
        builder.description = description;
        builder.displayName = displayName;
        builder.icon = icon;
        builder.pluralDisplayName = pluralDisplayName;
        builder.primaryKeyColumn = primaryKeyColumn;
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
     * The {@code backing_catalog} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backingCatalog() {
        return backingCatalog.asOptional();
    }

    /**
     * The {@code backing_schema} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backingSchema() {
        return backingSchema.asOptional();
    }

    /**
     * The {@code backing_table} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backingTable() {
        return backingTable.asOptional();
    }

    /**
     * The {@code color} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> color() {
        return color.asOptional();
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> dataDockId() {
        return dataDockId.asOptional();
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
     * The {@code icon} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> icon() {
        return icon.asOptional();
    }

    /**
     * The {@code plural_display_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pluralDisplayName() {
        return pluralDisplayName.asOptional();
    }

    /**
     * The {@code primary_key_column} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> primaryKeyColumn() {
        return primaryKeyColumn.asOptional();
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
        CreateObjectTypeRequest that = (CreateObjectTypeRequest) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(backingCatalog, that.backingCatalog)
                && Objects.equals(backingSchema, that.backingSchema)
                && Objects.equals(backingTable, that.backingTable)
                && Objects.equals(color, that.color)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(icon, that.icon)
                && Objects.equals(pluralDisplayName, that.pluralDisplayName)
                && Objects.equals(primaryKeyColumn, that.primaryKeyColumn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                backingCatalog,
                backingSchema,
                backingTable,
                color,
                dataDockId,
                description,
                displayName,
                icon,
                pluralDisplayName,
                primaryKeyColumn,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateObjectTypeRequest{"
                + "apiName="
                + apiName
                + ", backingCatalog="
                + backingCatalog
                + ", backingSchema="
                + backingSchema
                + ", backingTable="
                + backingTable
                + ", color="
                + color
                + ", dataDockId="
                + dataDockId
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", icon="
                + icon
                + ", pluralDisplayName="
                + pluralDisplayName
                + ", primaryKeyColumn="
                + primaryKeyColumn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateObjectTypeRequest}. */
    public static final class Builder {
        private String apiName;
        private JsonField<String> backingCatalog = JsonField.missing();
        private JsonField<String> backingSchema = JsonField.missing();
        private JsonField<String> backingTable = JsonField.missing();
        private JsonField<String> color = JsonField.missing();
        private JsonField<UUID> dataDockId = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private JsonField<String> icon = JsonField.missing();
        private JsonField<String> pluralDisplayName = JsonField.missing();
        private JsonField<String> primaryKeyColumn = JsonField.missing();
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
         * The {@code backing_catalog} property.
         *
         * @param backingCatalog the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backingCatalog(String backingCatalog) {
            this.backingCatalog = JsonField.ofNullable(backingCatalog);
            return this;
        }

        /**
         * The {@code backing_schema} property.
         *
         * @param backingSchema the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backingSchema(String backingSchema) {
            this.backingSchema = JsonField.ofNullable(backingSchema);
            return this;
        }

        /**
         * The {@code backing_table} property.
         *
         * @param backingTable the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backingTable(String backingTable) {
            this.backingTable = JsonField.ofNullable(backingTable);
            return this;
        }

        /**
         * The {@code color} property.
         *
         * @param color the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder color(String color) {
            this.color = JsonField.ofNullable(color);
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = JsonField.ofNullable(dataDockId);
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
         * The {@code icon} property.
         *
         * @param icon the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder icon(String icon) {
            this.icon = JsonField.ofNullable(icon);
            return this;
        }

        /**
         * The {@code plural_display_name} property.
         *
         * @param pluralDisplayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pluralDisplayName(String pluralDisplayName) {
            this.pluralDisplayName = JsonField.ofNullable(pluralDisplayName);
            return this;
        }

        /**
         * The {@code primary_key_column} property.
         *
         * @param primaryKeyColumn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder primaryKeyColumn(String primaryKeyColumn) {
            this.primaryKeyColumn = JsonField.ofNullable(primaryKeyColumn);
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
         * The {@code CreateObjectTypeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateObjectTypeRequest build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(displayName, "display_name");
            return new CreateObjectTypeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateObjectTypeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateObjectTypeRequest fromJson(String json) {
        return Utils.parse(json, CreateObjectTypeRequest.class);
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
