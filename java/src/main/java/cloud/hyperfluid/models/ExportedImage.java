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
 * One image a workload runs.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExportedImage {
    @JsonProperty("digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> digest = JsonField.missing();

    @JsonProperty("environment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> environment = JsonField.missing();

    @JsonProperty("image")
    private String image;

    @JsonProperty("kind")
    private WorkloadKind kind;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("workload")
    private String workload;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExportedImage() {}

    private ExportedImage(Builder builder) {
        this.digest = builder.digest;
        this.environment = builder.environment;
        this.image = builder.image;
        this.kind = builder.kind;
        this.namespace = builder.namespace;
        this.workload = builder.workload;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExportedImage}.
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
        builder.digest = digest;
        builder.environment = environment;
        builder.image = image;
        builder.kind = kind;
        builder.namespace = namespace;
        builder.workload = workload;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent while the cluster has not resolved the image yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> digest() {
        return digest.asOptional();
    }

    /**
     * The environment's slug; absent for a workload outside any environment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> environment() {
        return environment.asOptional();
    }

    /**
     * The {@code image} property.
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public WorkloadKind kind() {
        return Utils.required(kind, "kind");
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
     * The {@code workload} property.
     *
     * @return the value, never null
     */
    public String workload() {
        return Utils.required(workload, "workload");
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
        ExportedImage that = (ExportedImage) o;
        return Objects.equals(digest, that.digest)
                && Objects.equals(environment, that.environment)
                && Objects.equals(image, that.image)
                && Objects.equals(kind, that.kind)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(workload, that.workload)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                digest, environment, image, kind, namespace, workload, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExportedImage{"
                + "digest="
                + digest
                + ", environment="
                + environment
                + ", image="
                + image
                + ", kind="
                + kind
                + ", namespace="
                + namespace
                + ", workload="
                + workload
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExportedImage}. */
    public static final class Builder {
        private JsonField<String> digest = JsonField.missing();
        private JsonField<String> environment = JsonField.missing();
        private String image;
        private WorkloadKind kind;
        private String namespace;
        private String workload;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent while the cluster has not resolved the image yet.
         *
         * @param digest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder digest(String digest) {
            this.digest = JsonField.ofNullable(digest);
            return this;
        }

        /**
         * The environment's slug; absent for a workload outside any environment.
         *
         * @param environment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder environment(String environment) {
            this.environment = JsonField.ofNullable(environment);
            return this;
        }

        /**
         * The {@code image} property.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(WorkloadKind kind) {
            this.kind = kind;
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
         * The {@code workload} property.
         *
         * @param workload the value
         * @return this builder
         */
        public Builder workload(String workload) {
            this.workload = workload;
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
         * The {@code ExportedImage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExportedImage build() {
            Utils.checkRequired(image, "image");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(workload, "workload");
            return new ExportedImage(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExportedImage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExportedImage fromJson(String json) {
        return Utils.parse(json, ExportedImage.class);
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
