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

/**
 * Body for <code>POST /ontology/generate</code> — points the copilot at a Data Dock (and optionally
 * narrows the grounding to one catalog/schema/table set).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GenerateOntologyRequest {
    @JsonProperty("catalog")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> catalog = JsonField.missing();

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("instructions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> instructions = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("schema")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schema = JsonField.missing();

    @JsonProperty("tables")
    private List<String> tables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GenerateOntologyRequest() {}

    private GenerateOntologyRequest(Builder builder) {
        this.catalog = builder.catalog;
        this.dataDockId = builder.dataDockId;
        this.instructions = builder.instructions;
        this.model = builder.model;
        this.schema = builder.schema;
        this.tables = Utils.copyList(builder.tables);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GenerateOntologyRequest}.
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
        builder.catalog = catalog;
        builder.dataDockId = dataDockId;
        builder.instructions = instructions;
        builder.model = model;
        builder.schema = schema;
        builder.tables = Utils.mutableList(tables);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Narrow grounding to one catalog (defaults to every catalog visible through the dock).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> catalog() {
        return catalog.asOptional();
    }

    /**
     * Data Dock whose schema grounds the generation (fetched with the caller's own JWT — same trust
     * boundary as the dashboard copilot and the SQL editor).
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Free-form extra guidance appended to the system prompt ("skip the audit_* tables", "prefer
     * plural display names in French"...).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> instructions() {
        return instructions.asOptional();
    }

    /**
     * Model override; defaults to the platform's generation model.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * Narrow grounding to one schema within <code>catalog</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schema() {
        return schema.asOptional();
    }

    /**
     * Narrow grounding to specific tables (by name, any schema/catalog matched above). Empty means
     * "every table in scope".
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tables() {
        return Optional.ofNullable(tables);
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
        GenerateOntologyRequest that = (GenerateOntologyRequest) o;
        return Objects.equals(catalog, that.catalog)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(instructions, that.instructions)
                && Objects.equals(model, that.model)
                && Objects.equals(schema, that.schema)
                && Objects.equals(tables, that.tables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalog, dataDockId, instructions, model, schema, tables, additionalProperties);
    }

    @Override
    public String toString() {
        return "GenerateOntologyRequest{"
                + "catalog="
                + catalog
                + ", dataDockId="
                + dataDockId
                + ", instructions="
                + instructions
                + ", model="
                + model
                + ", schema="
                + schema
                + ", tables="
                + tables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GenerateOntologyRequest}. */
    public static final class Builder {
        private JsonField<String> catalog = JsonField.missing();
        private UUID dataDockId;
        private JsonField<String> instructions = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> schema = JsonField.missing();
        private List<String> tables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Narrow grounding to one catalog (defaults to every catalog visible through the dock).
         *
         * @param catalog the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = JsonField.ofNullable(catalog);
            return this;
        }

        /**
         * Data Dock whose schema grounds the generation (fetched with the caller's own JWT — same
         * trust boundary as the dashboard copilot and the SQL editor).
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Free-form extra guidance appended to the system prompt ("skip the audit_* tables",
         * "prefer plural display names in French"...).
         *
         * @param instructions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder instructions(String instructions) {
            this.instructions = JsonField.ofNullable(instructions);
            return this;
        }

        /**
         * Model override; defaults to the platform's generation model.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Narrow grounding to one schema within <code>catalog</code>.
         *
         * @param schema the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schema(String schema) {
            this.schema = JsonField.ofNullable(schema);
            return this;
        }

        /**
         * Narrow grounding to specific tables (by name, any schema/catalog matched above). Empty
         * means "every table in scope".
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(List<String> tables) {
            this.tables = Utils.mutableList(tables);
            return this;
        }

        /**
         * Adds an item to {@code tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesItem(String item) {
            if (this.tables == null) {
                this.tables = new ArrayList<>();
            }
            this.tables.add(item);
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
         * The {@code GenerateOntologyRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GenerateOntologyRequest build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            return new GenerateOntologyRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code GenerateOntologyRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GenerateOntologyRequest fromJson(String json) {
        return Utils.parse(json, GenerateOntologyRequest.class);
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
