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
 * The declared object that allows an edge: what removing makes it stop.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeclaredBy {
    @JsonProperty("kind")
    private DeclaredKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("resource_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceKind = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeclaredBy() {}

    private DeclaredBy(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.resourceKind = builder.resourceKind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeclaredBy}.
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
        builder.kind = kind;
        builder.name = name;
        builder.resourceKind = resourceKind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public DeclaredKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The service link's name, or the exposed resource's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * For a public endpoint, the resource that exposes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceKind() {
        return resourceKind.asOptional();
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
        DeclaredBy that = (DeclaredBy) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, name, resourceKind, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeclaredBy{"
                + "kind="
                + kind
                + ", name="
                + name
                + ", resourceKind="
                + resourceKind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeclaredBy}. */
    public static final class Builder {
        private DeclaredKind kind;
        private String name;
        private JsonField<String> resourceKind = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(DeclaredKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The service link's name, or the exposed resource's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * For a public endpoint, the resource that exposes it.
         *
         * @param resourceKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceKind(String resourceKind) {
            this.resourceKind = JsonField.ofNullable(resourceKind);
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
         * The {@code DeclaredBy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeclaredBy build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new DeclaredBy(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeclaredBy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeclaredBy fromJson(String json) {
        return Utils.parse(json, DeclaredBy.class);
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
