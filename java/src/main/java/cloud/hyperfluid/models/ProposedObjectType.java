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
 * One proposed [<code>ObjectType</code>], ungrounded (no <code>id</code>/<code>organization_id
 * </code> — those only exist once <code>apply_proposal</code> persists it).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProposedObjectType {
    @JsonProperty("api_name")
    private String apiName;

    @JsonProperty("backing_table")
    private String backingTable;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("plural_display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pluralDisplayName = JsonField.missing();

    @JsonProperty("primary_key_column")
    private String primaryKeyColumn;

    @JsonProperty("properties")
    private List<ProposedProperty> properties;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProposedObjectType() {}

    private ProposedObjectType(Builder builder) {
        this.apiName = builder.apiName;
        this.backingTable = builder.backingTable;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.pluralDisplayName = builder.pluralDisplayName;
        this.primaryKeyColumn = builder.primaryKeyColumn;
        this.properties = Utils.copyList(builder.properties);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProposedObjectType}.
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
        builder.backingTable = backingTable;
        builder.description = description;
        builder.displayName = displayName;
        builder.pluralDisplayName = pluralDisplayName;
        builder.primaryKeyColumn = primaryKeyColumn;
        builder.properties = Utils.mutableList(properties);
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
     * The {@code backing_table} property.
     *
     * @return the value, never null
     */
    public String backingTable() {
        return Utils.required(backingTable, "backing_table");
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
     * @return the value, never null
     */
    public String primaryKeyColumn() {
        return Utils.required(primaryKeyColumn, "primary_key_column");
    }

    /**
     * The {@code properties} property.
     *
     * @return the value, never null
     */
    public List<ProposedProperty> properties() {
        return Utils.required(properties, "properties");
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
        ProposedObjectType that = (ProposedObjectType) o;
        return Objects.equals(apiName, that.apiName)
                && Objects.equals(backingTable, that.backingTable)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(pluralDisplayName, that.pluralDisplayName)
                && Objects.equals(primaryKeyColumn, that.primaryKeyColumn)
                && Objects.equals(properties, that.properties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiName,
                backingTable,
                description,
                displayName,
                pluralDisplayName,
                primaryKeyColumn,
                properties,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ProposedObjectType{"
                + "apiName="
                + apiName
                + ", backingTable="
                + backingTable
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", pluralDisplayName="
                + pluralDisplayName
                + ", primaryKeyColumn="
                + primaryKeyColumn
                + ", properties="
                + properties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProposedObjectType}. */
    public static final class Builder {
        private String apiName;
        private String backingTable;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private JsonField<String> pluralDisplayName = JsonField.missing();
        private String primaryKeyColumn;
        private List<ProposedProperty> properties;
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
         * The {@code backing_table} property.
         *
         * @param backingTable the value
         * @return this builder
         */
        public Builder backingTable(String backingTable) {
            this.backingTable = backingTable;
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
         * @param primaryKeyColumn the value
         * @return this builder
         */
        public Builder primaryKeyColumn(String primaryKeyColumn) {
            this.primaryKeyColumn = primaryKeyColumn;
            return this;
        }

        /**
         * The {@code properties} property.
         *
         * @param properties the value
         * @return this builder
         */
        public Builder properties(List<ProposedProperty> properties) {
            this.properties = Utils.mutableList(properties);
            return this;
        }

        /**
         * Adds an item to {@code properties}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPropertiesItem(ProposedProperty item) {
            if (this.properties == null) {
                this.properties = new ArrayList<>();
            }
            this.properties.add(item);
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
         * The {@code ProposedObjectType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProposedObjectType build() {
            Utils.checkRequired(apiName, "api_name");
            Utils.checkRequired(backingTable, "backing_table");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(primaryKeyColumn, "primary_key_column");
            Utils.checkRequired(properties, "properties");
            return new ProposedObjectType(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProposedObjectType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProposedObjectType fromJson(String json) {
        return Utils.parse(json, ProposedObjectType.class);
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
