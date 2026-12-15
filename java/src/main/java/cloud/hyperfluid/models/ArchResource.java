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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Infrastructure the Spec declares that is not a database: a bucket, a secret.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchResource {
    @JsonProperty("declared_in")
    private FactOrigin declaredIn;

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private YggResourceKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("part")
    private String part;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchResource() {}

    private ArchResource(Builder builder) {
        this.declaredIn = builder.declaredIn;
        this.id = builder.id;
        this.kind = builder.kind;
        this.name = builder.name;
        this.part = builder.part;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchResource}.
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
        builder.id = id;
        builder.kind = kind;
        builder.name = name;
        builder.part = part;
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public YggResourceKind kind() {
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
     * The {@code part} property.
     *
     * @return the value, never null
     */
    public String part() {
        return Utils.required(part, "part");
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
        ArchResource that = (ArchResource) o;
        return Objects.equals(declaredIn, that.declaredIn)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(part, that.part)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(declaredIn, id, kind, name, part, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchResource{"
                + "declaredIn="
                + declaredIn
                + ", id="
                + id
                + ", kind="
                + kind
                + ", name="
                + name
                + ", part="
                + part
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchResource}. */
    public static final class Builder {
        private FactOrigin declaredIn;
        private String id;
        private YggResourceKind kind;
        private String name;
        private String part;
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(YggResourceKind kind) {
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
         * The {@code ArchResource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchResource build() {
            Utils.checkRequired(declaredIn, "declared_in");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(part, "part");
            return new ArchResource(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchResource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchResource fromJson(String json) {
        return Utils.parse(json, ArchResource.class);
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
