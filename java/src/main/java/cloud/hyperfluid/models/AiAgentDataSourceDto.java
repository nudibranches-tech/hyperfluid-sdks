// This file is @generated
package cloud.hyperfluid.models;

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
 * A data dock the agent may read.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentDataSourceDto {
    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("tables")
    private List<String> tables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentDataSourceDto() {}

    private AiAgentDataSourceDto(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.slug = builder.slug;
        this.tables = Utils.copyList(builder.tables);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentDataSourceDto}.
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
        builder.dataDockId = dataDockId;
        builder.slug = slug;
        builder.tables = Utils.mutableList(tables);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A data dock of the agent's own environment.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The data dock's slug. Read from the data dock: the value sent in a request is ignored.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * Fully-qualified tables (<code>catalog.schema.table</code>) the agent may read in this dock.
     * Omitted or empty means the whole dock, which is what every agent created before this field
     * gets.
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
        AiAgentDataSourceDto that = (AiAgentDataSourceDto) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(slug, that.slug)
                && Objects.equals(tables, that.tables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId, slug, tables, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentDataSourceDto{"
                + "dataDockId="
                + dataDockId
                + ", slug="
                + slug
                + ", tables="
                + tables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentDataSourceDto}. */
    public static final class Builder {
        private UUID dataDockId;
        private String slug;
        private List<String> tables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A data dock of the agent's own environment.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The data dock's slug. Read from the data dock: the value sent in a request is ignored.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * Fully-qualified tables (<code>catalog.schema.table</code>) the agent may read in this
         * dock. Omitted or empty means the whole dock, which is what every agent created before
         * this field gets.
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
         * The {@code AiAgentDataSourceDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentDataSourceDto build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(slug, "slug");
            return new AiAgentDataSourceDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentDataSourceDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentDataSourceDto fromJson(String json) {
        return Utils.parse(json, AiAgentDataSourceDto.class);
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
