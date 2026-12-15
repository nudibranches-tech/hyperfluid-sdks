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
 * Where a part keeps its data, with the tables its migrations create.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchDatabase {
    @JsonProperty("declared_in")
    private FactOrigin declaredIn;

    @JsonProperty("engine")
    private DatabaseEngine engine;

    @JsonProperty("engine_from")
    private FactOrigin engineFrom;

    @JsonProperty("id")
    private String id;

    @JsonProperty("migrations_dir")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> migrationsDir = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("part")
    private String part;

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("tables")
    private List<DbTable> tables;

    @JsonProperty("volume")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volume = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchDatabase() {}

    private ArchDatabase(Builder builder) {
        this.declaredIn = builder.declaredIn;
        this.engine = builder.engine;
        this.engineFrom = builder.engineFrom;
        this.id = builder.id;
        this.migrationsDir = builder.migrationsDir;
        this.name = builder.name;
        this.part = builder.part;
        this.path = builder.path;
        this.tables = Utils.copyList(builder.tables);
        this.volume = builder.volume;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchDatabase}.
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
        builder.declaredIn = declaredIn;
        builder.engine = engine;
        builder.engineFrom = engineFrom;
        builder.id = id;
        builder.migrationsDir = migrationsDir;
        builder.name = name;
        builder.part = part;
        builder.path = path;
        builder.tables = Utils.mutableList(tables);
        builder.volume = volume;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code declared_in} property.
     *
     * @return the value, never null
     */
    public FactOrigin declaredIn() {
        return Utils.required(declaredIn, "declared_in");
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, never null
     */
    public DatabaseEngine engine() {
        return Utils.required(engine, "engine");
    }

    /**
     * The {@code engine_from} property.
     *
     * @return the value, never null
     */
    public FactOrigin engineFrom() {
        return Utils.required(engineFrom, "engine_from");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The directory of its migrations, from the repository root.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> migrationsDir() {
        return migrationsDir.asOptional();
    }

    /**
     * <code>app.db</code>, or the resource's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code part} property.
     *
     * @return the value, never null
     */
    public String part() {
        return Utils.required(part, "part");
    }

    /**
     * The file of a SQLite database.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The {@code tables} property.
     *
     * @return the value, never null
     */
    public List<DbTable> tables() {
        return Utils.required(tables, "tables");
    }

    /**
     * The volume it lives on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volume() {
        return volume.asOptional();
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
        ArchDatabase that = (ArchDatabase) o;
        return Objects.equals(declaredIn, that.declaredIn)
                && Objects.equals(engine, that.engine)
                && Objects.equals(engineFrom, that.engineFrom)
                && Objects.equals(id, that.id)
                && Objects.equals(migrationsDir, that.migrationsDir)
                && Objects.equals(name, that.name)
                && Objects.equals(part, that.part)
                && Objects.equals(path, that.path)
                && Objects.equals(tables, that.tables)
                && Objects.equals(volume, that.volume)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                declaredIn,
                engine,
                engineFrom,
                id,
                migrationsDir,
                name,
                part,
                path,
                tables,
                volume,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchDatabase{"
                + "declaredIn="
                + declaredIn
                + ", engine="
                + engine
                + ", engineFrom="
                + engineFrom
                + ", id="
                + id
                + ", migrationsDir="
                + migrationsDir
                + ", name="
                + name
                + ", part="
                + part
                + ", path="
                + path
                + ", tables="
                + tables
                + ", volume="
                + volume
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchDatabase}. */
    public static final class Builder {
        private FactOrigin declaredIn;
        private DatabaseEngine engine;
        private FactOrigin engineFrom;
        private String id;
        private JsonField<String> migrationsDir = JsonField.missing();
        private String name;
        private String part;
        private JsonField<String> path = JsonField.missing();
        private List<DbTable> tables;
        private JsonField<String> volume = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code declared_in} property.
         *
         * @param declaredIn the value
         * @return this builder
         */
        public Builder declaredIn(FactOrigin declaredIn) {
            this.declaredIn = declaredIn;
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(DatabaseEngine engine) {
            this.engine = engine;
            return this;
        }

        /**
         * The {@code engine_from} property.
         *
         * @param engineFrom the value
         * @return this builder
         */
        public Builder engineFrom(FactOrigin engineFrom) {
            this.engineFrom = engineFrom;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The directory of its migrations, from the repository root.
         *
         * @param migrationsDir the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder migrationsDir(String migrationsDir) {
            this.migrationsDir = JsonField.ofNullable(migrationsDir);
            return this;
        }

        /**
         * <code>app.db</code>, or the resource's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code part} property.
         *
         * @param part the value
         * @return this builder
         */
        public Builder part(String part) {
            this.part = part;
            return this;
        }

        /**
         * The file of a SQLite database.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The {@code tables} property.
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(List<DbTable> tables) {
            this.tables = Utils.mutableList(tables);
            return this;
        }

        /**
         * Adds an item to {@code tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesItem(DbTable item) {
            if (this.tables == null) {
                this.tables = new ArrayList<>();
            }
            this.tables.add(item);
            return this;
        }

        /**
         * The volume it lives on.
         *
         * @param volume the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volume(String volume) {
            this.volume = JsonField.ofNullable(volume);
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
         * The {@code ArchDatabase}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchDatabase build() {
            Utils.checkRequired(declaredIn, "declared_in");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(engineFrom, "engine_from");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(part, "part");
            Utils.checkRequired(tables, "tables");
            return new ArchDatabase(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchDatabase}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchDatabase fromJson(String json) {
        return Utils.parse(json, ArchDatabase.class);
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
