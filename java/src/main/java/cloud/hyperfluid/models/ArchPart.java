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
 * A deployable part: what builds it, what the Spec says of it, what it runs on.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchPart {
    @JsonProperty("built_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FactOrigin> builtFrom = JsonField.missing();

    @JsonProperty("declared_in")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FactOrigin> declaredIn = JsonField.missing();

    @JsonProperty("health")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> health = JsonField.missing();

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PartKind> kind = JsonField.missing();

    @JsonProperty("port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> port = JsonField.missing();

    @JsonProperty("runtime")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtime = JsonField.missing();

    @JsonProperty("runtime_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FactOrigin> runtimeFrom = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchPart() {}

    private ArchPart(Builder builder) {
        this.builtFrom = builder.builtFrom;
        this.declaredIn = builder.declaredIn;
        this.health = builder.health;
        this.image = builder.image;
        this.kind = builder.kind;
        this.port = builder.port;
        this.runtime = builder.runtime;
        this.runtimeFrom = builder.runtimeFrom;
        this.slug = builder.slug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchPart}.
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
        builder.builtFrom = builtFrom;
        builder.declaredIn = declaredIn;
        builder.health = health;
        builder.image = image;
        builder.kind = kind;
        builder.port = port;
        builder.runtime = runtime;
        builder.runtimeFrom = runtimeFrom;
        builder.slug = slug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code built_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FactOrigin> builtFrom() {
        return builtFrom.asOptional();
    }

    /**
     * The {@code declared_in} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FactOrigin> declaredIn() {
        return declaredIn.asOptional();
    }

    /**
     * The {@code health} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> health() {
        return health.asOptional();
    }

    /**
     * The base image (<code>python:3.12-slim</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PartKind> kind() {
        return kind.asOptional();
    }

    /**
     * The {@code port} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> port() {
        return port.asOptional();
    }

    /**
     * "Python 3.12", read from the Dockerfile's base image.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runtime() {
        return runtime.asOptional();
    }

    /**
     * The {@code runtime_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FactOrigin> runtimeFrom() {
        return runtimeFrom.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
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
        ArchPart that = (ArchPart) o;
        return Objects.equals(builtFrom, that.builtFrom)
                && Objects.equals(declaredIn, that.declaredIn)
                && Objects.equals(health, that.health)
                && Objects.equals(image, that.image)
                && Objects.equals(kind, that.kind)
                && Objects.equals(port, that.port)
                && Objects.equals(runtime, that.runtime)
                && Objects.equals(runtimeFrom, that.runtimeFrom)
                && Objects.equals(slug, that.slug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                builtFrom,
                declaredIn,
                health,
                image,
                kind,
                port,
                runtime,
                runtimeFrom,
                slug,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchPart{"
                + "builtFrom="
                + builtFrom
                + ", declaredIn="
                + declaredIn
                + ", health="
                + health
                + ", image="
                + image
                + ", kind="
                + kind
                + ", port="
                + port
                + ", runtime="
                + runtime
                + ", runtimeFrom="
                + runtimeFrom
                + ", slug="
                + slug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchPart}. */
    public static final class Builder {
        private JsonField<FactOrigin> builtFrom = JsonField.missing();
        private JsonField<FactOrigin> declaredIn = JsonField.missing();
        private JsonField<String> health = JsonField.missing();
        private JsonField<String> image = JsonField.missing();
        private JsonField<PartKind> kind = JsonField.missing();
        private JsonField<Integer> port = JsonField.missing();
        private JsonField<String> runtime = JsonField.missing();
        private JsonField<FactOrigin> runtimeFrom = JsonField.missing();
        private String slug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code built_from} property.
         *
         * @param builtFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder builtFrom(FactOrigin builtFrom) {
            this.builtFrom = JsonField.ofNullable(builtFrom);
            return this;
        }

        /**
         * The {@code declared_in} property.
         *
         * @param declaredIn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder declaredIn(FactOrigin declaredIn) {
            this.declaredIn = JsonField.ofNullable(declaredIn);
            return this;
        }

        /**
         * The {@code health} property.
         *
         * @param health the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder health(String health) {
            this.health = JsonField.ofNullable(health);
            return this;
        }

        /**
         * The base image (<code>python:3.12-slim</code>).
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(PartKind kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * The {@code port} property.
         *
         * @param port the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = JsonField.ofNullable(port);
            return this;
        }

        /**
         * "Python 3.12", read from the Dockerfile's base image.
         *
         * @param runtime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtime(String runtime) {
            this.runtime = JsonField.ofNullable(runtime);
            return this;
        }

        /**
         * The {@code runtime_from} property.
         *
         * @param runtimeFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtimeFrom(FactOrigin runtimeFrom) {
            this.runtimeFrom = JsonField.ofNullable(runtimeFrom);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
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
         * The {@code ArchPart}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchPart build() {
            Utils.checkRequired(slug, "slug");
            return new ArchPart(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchPart}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchPart fromJson(String json) {
        return Utils.parse(json, ArchPart.class);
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
