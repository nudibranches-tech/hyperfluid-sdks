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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    @JsonProperty("kind")
    private String kind = "destination_outside_environments";

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> server = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdProjectWarningDestinationOutsideEnvironmentsVariant() {}

    private ArgocdProjectWarningDestinationOutsideEnvironmentsVariant(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.server = builder.server;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdProjectWarningDestinationOutsideEnvironmentsVariant}.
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
        builder.namespace = namespace;
        builder.server = server;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code server} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> server() {
        return server.asOptional();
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
        ArgocdProjectWarningDestinationOutsideEnvironmentsVariant that =
                (ArgocdProjectWarningDestinationOutsideEnvironmentsVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(server, that.server)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, name, namespace, server, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdProjectWarningDestinationOutsideEnvironmentsVariant{"
                + "kind="
                + kind
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", server="
                + server
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdProjectWarningDestinationOutsideEnvironmentsVariant}. */
    public static final class Builder {
        private String kind = "destination_outside_environments";
        private JsonField<String> name = JsonField.missing();
        private String namespace;
        private JsonField<String> server = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * The {@code server} property.
         *
         * @param server the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder server(String server) {
            this.server = JsonField.ofNullable(server);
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
         * The {@code ArgocdProjectWarningDestinationOutsideEnvironmentsVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdProjectWarningDestinationOutsideEnvironmentsVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(namespace, "namespace");
            return new ArgocdProjectWarningDestinationOutsideEnvironmentsVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdProjectWarningDestinationOutsideEnvironmentsVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdProjectWarningDestinationOutsideEnvironmentsVariant fromJson(String json) {
        return Utils.parse(json, ArgocdProjectWarningDestinationOutsideEnvironmentsVariant.class);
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
