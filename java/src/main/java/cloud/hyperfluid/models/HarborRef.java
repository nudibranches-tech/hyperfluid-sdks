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
 * Reference to the harbor (environment/project) this link belongs to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborRef {
    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> namespace = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborRef() {}

    private HarborRef(Builder builder) {
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborRef}.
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
        builder.name = name;
        builder.namespace = namespace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the harbor.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Namespace of the referenced Harbor CR, the organization control plane <code>hf-{org}</code>.
     * The console always sets it; the operator refuses to reconcile a CR without it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> namespace() {
        return namespace.asOptional();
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
        HarborRef that = (HarborRef) o;
        return Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, namespace, additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborRef{"
                + "name="
                + name
                + ", namespace="
                + namespace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborRef}. */
    public static final class Builder {
        private String name;
        private JsonField<String> namespace = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the harbor.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Namespace of the referenced Harbor CR, the organization control plane <code>hf-{org}
         * </code>. The console always sets it; the operator refuses to reconcile a CR without it.
         *
         * @param namespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = JsonField.ofNullable(namespace);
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
         * The {@code HarborRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborRef build() {
            Utils.checkRequired(name, "name");
            return new HarborRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborRef fromJson(String json) {
        return Utils.parse(json, HarborRef.class);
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
