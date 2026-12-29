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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class FakerTableOverview {
    @JsonProperty("annotations")
    private Map<String, String> annotations;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("fields")
    private List<FakerTableFields> fields;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("raw_sql")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rawSql = JsonField.missing();

    @JsonProperty("source")
    private ResourceSource source;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FakerTableOverview() {}

    private FakerTableOverview(Builder builder) {
        this.annotations = Utils.copyMap(builder.annotations);
        this.createdAt = builder.createdAt;
        this.dataContainerId = builder.dataContainerId;
        this.fields = Utils.copyList(builder.fields);
        this.id = builder.id;
        this.name = builder.name;
        this.rawSql = builder.rawSql;
        this.source = builder.source;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FakerTableOverview}.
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
        builder.annotations = Utils.mutableMap(annotations);
        builder.createdAt = createdAt;
        builder.dataContainerId = dataContainerId;
        builder.fields = Utils.mutableList(fields);
        builder.id = id;
        builder.name = name;
        builder.rawSql = rawSql;
        builder.source = source;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Annotations of the table when <code>source = Crd</code>. Empty otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> annotations() {
        return Optional.ofNullable(annotations);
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
     * The {@code data_container_id} property.
     *
     * @return the value, never null
     */
    public UUID dataContainerId() {
        return Utils.required(dataContainerId, "data_container_id");
    }

    /**
     * The {@code fields} property.
     *
     * @return the value, never null
     */
    public List<FakerTableFields> fields() {
        return Utils.required(fields, "fields");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code raw_sql} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rawSql() {
        return rawSql.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceSource> source() {
        return Optional.ofNullable(source);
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
        FakerTableOverview that = (FakerTableOverview) o;
        return Objects.equals(annotations, that.annotations)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(fields, that.fields)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(rawSql, that.rawSql)
                && Objects.equals(source, that.source)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                annotations,
                createdAt,
                dataContainerId,
                fields,
                id,
                name,
                rawSql,
                source,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FakerTableOverview{"
                + "annotations="
                + annotations
                + ", createdAt="
                + createdAt
                + ", dataContainerId="
                + dataContainerId
                + ", fields="
                + fields
                + ", id="
                + id
                + ", name="
                + name
                + ", rawSql="
                + rawSql
                + ", source="
                + source
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FakerTableOverview}. */
    public static final class Builder {
        private Map<String, String> annotations;
        private OffsetDateTime createdAt;
        private UUID dataContainerId;
        private List<FakerTableFields> fields;
        private UUID id;
        private String name;
        private JsonField<String> rawSql = JsonField.missing();
        private ResourceSource source;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Annotations of the table when <code>source = Crd</code>. Empty otherwise.
         *
         * @param annotations the value
         * @return this builder
         */
        public Builder annotations(Map<String, String> annotations) {
            this.annotations = Utils.mutableMap(annotations);
            return this;
        }

        /**
         * Puts an entry in {@code annotations}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAnnotationsItem(String key, String item) {
            if (this.annotations == null) {
                this.annotations = new LinkedHashMap<>();
            }
            this.annotations.put(key, item);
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
         * The {@code data_container_id} property.
         *
         * @param dataContainerId the value
         * @return this builder
         */
        public Builder dataContainerId(UUID dataContainerId) {
            this.dataContainerId = dataContainerId;
            return this;
        }

        /**
         * The {@code fields} property.
         *
         * @param fields the value
         * @return this builder
         */
        public Builder fields(List<FakerTableFields> fields) {
            this.fields = Utils.mutableList(fields);
            return this;
        }

        /**
         * Adds an item to {@code fields}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFieldsItem(FakerTableFields item) {
            if (this.fields == null) {
                this.fields = new ArrayList<>();
            }
            this.fields.add(item);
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code raw_sql} property.
         *
         * @param rawSql the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rawSql(String rawSql) {
            this.rawSql = JsonField.ofNullable(rawSql);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(ResourceSource source) {
            this.source = source;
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
         * The {@code FakerTableOverview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FakerTableOverview build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(fields, "fields");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(updatedAt, "updated_at");
            return new FakerTableOverview(this);
        }
    }

    /**
     * Parse {@code json} as {@code FakerTableOverview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FakerTableOverview fromJson(String json) {
        return Utils.parse(json, FakerTableOverview.class);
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
