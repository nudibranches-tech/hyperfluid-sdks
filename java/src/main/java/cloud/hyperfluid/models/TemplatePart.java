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
 * One deployable part of a template, with what runs it and what it keeps.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TemplatePart {
    @JsonProperty("bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TemplateBucket> bucket = JsonField.missing();

    @JsonProperty("database")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TemplateDatabase> database = JsonField.missing();

    @JsonProperty("health")
    private String health;

    @JsonProperty("kind")
    private PartKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("runtime")
    private String runtime;

    @JsonProperty("volume")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TemplateVolume> volume = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TemplatePart() {}

    private TemplatePart(Builder builder) {
        this.bucket = builder.bucket;
        this.database = builder.database;
        this.health = builder.health;
        this.kind = builder.kind;
        this.name = builder.name;
        this.port = builder.port;
        this.runtime = builder.runtime;
        this.volume = builder.volume;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TemplatePart}.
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
        builder.bucket = bucket;
        builder.database = database;
        builder.health = health;
        builder.kind = kind;
        builder.name = name;
        builder.port = port;
        builder.runtime = runtime;
        builder.volume = volume;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TemplateBucket> bucket() {
        return bucket.asOptional();
    }

    /**
     * The {@code database} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TemplateDatabase> database() {
        return database.asOptional();
    }

    /**
     * The path the platform probes.
     *
     * @return the value, never null
     */
    public String health() {
        return Utils.required(health, "health");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public PartKind kind() {
        return Utils.required(kind, "kind");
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
     * The {@code port} property.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * "Python 3.12".
     *
     * @return the value, never null
     */
    public String runtime() {
        return Utils.required(runtime, "runtime");
    }

    /**
     * The {@code volume} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TemplateVolume> volume() {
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
        TemplatePart that = (TemplatePart) o;
        return Objects.equals(bucket, that.bucket)
                && Objects.equals(database, that.database)
                && Objects.equals(health, that.health)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(port, that.port)
                && Objects.equals(runtime, that.runtime)
                && Objects.equals(volume, that.volume)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucket, database, health, kind, name, port, runtime, volume, additionalProperties);
    }

    @Override
    public String toString() {
        return "TemplatePart{"
                + "bucket="
                + bucket
                + ", database="
                + database
                + ", health="
                + health
                + ", kind="
                + kind
                + ", name="
                + name
                + ", port="
                + port
                + ", runtime="
                + runtime
                + ", volume="
                + volume
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TemplatePart}. */
    public static final class Builder {
        private JsonField<TemplateBucket> bucket = JsonField.missing();
        private JsonField<TemplateDatabase> database = JsonField.missing();
        private String health;
        private PartKind kind;
        private String name;
        private Integer port;
        private String runtime;
        private JsonField<TemplateVolume> volume = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucket(TemplateBucket bucket) {
            this.bucket = JsonField.ofNullable(bucket);
            return this;
        }

        /**
         * The {@code database} property.
         *
         * @param database the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder database(TemplateDatabase database) {
            this.database = JsonField.ofNullable(database);
            return this;
        }

        /**
         * The path the platform probes.
         *
         * @param health the value
         * @return this builder
         */
        public Builder health(String health) {
            this.health = health;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(PartKind kind) {
            this.kind = kind;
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
         * The {@code port} property.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * "Python 3.12".
         *
         * @param runtime the value
         * @return this builder
         */
        public Builder runtime(String runtime) {
            this.runtime = runtime;
            return this;
        }

        /**
         * The {@code volume} property.
         *
         * @param volume the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volume(TemplateVolume volume) {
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
         * The {@code TemplatePart}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TemplatePart build() {
            Utils.checkRequired(health, "health");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(port, "port");
            Utils.checkRequired(runtime, "runtime");
            return new TemplatePart(this);
        }
    }

    /**
     * Parse {@code json} as {@code TemplatePart}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TemplatePart fromJson(String json) {
        return Utils.parse(json, TemplatePart.class);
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
