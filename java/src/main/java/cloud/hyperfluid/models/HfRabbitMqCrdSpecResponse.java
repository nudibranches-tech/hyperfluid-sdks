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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HfRabbitMqCrdSpecResponse {
    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("plugins")
    private List<RabbitMqPlugin> plugins;

    @JsonProperty("ready_replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> readyReplicas = JsonField.missing();

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();

    @JsonProperty("storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfRabbitMqCrdSpecResponse() {}

    private HfRabbitMqCrdSpecResponse(Builder builder) {
        this.image = builder.image;
        this.plugins = Utils.copyList(builder.plugins);
        this.readyReplicas = builder.readyReplicas;
        this.replicas = builder.replicas;
        this.resources = builder.resources;
        this.storage = builder.storage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfRabbitMqCrdSpecResponse}.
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
        builder.image = image;
        builder.plugins = Utils.mutableList(plugins);
        builder.readyReplicas = readyReplicas;
        builder.replicas = replicas;
        builder.resources = resources;
        builder.storage = storage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The image the broker runs: the operator's resolved image once it has reconciled, otherwise
     * the pinned <code>spec.image</code>. Absent only before the first reconcile of a broker that
     * pins none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
    }

    /**
     * The {@code plugins} property.
     *
     * @return the value, never null
     */
    public List<RabbitMqPlugin> plugins() {
        return Utils.required(plugins, "plugins");
    }

    /**
     * Nodes that are ready, from the CR status.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> readyReplicas() {
        return readyReplicas.asOptional();
    }

    /**
     * Pinned node count; absent when the broker tracks the platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceRequirementsSpec> resources() {
        return resources.asOptional();
    }

    /**
     * Pinned volume size; absent when the broker tracks the platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storage() {
        return storage.asOptional();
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
        HfRabbitMqCrdSpecResponse that = (HfRabbitMqCrdSpecResponse) o;
        return Objects.equals(image, that.image)
                && Objects.equals(plugins, that.plugins)
                && Objects.equals(readyReplicas, that.readyReplicas)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resources, that.resources)
                && Objects.equals(storage, that.storage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                image, plugins, readyReplicas, replicas, resources, storage, additionalProperties);
    }

    @Override
    public String toString() {
        return "HfRabbitMqCrdSpecResponse{"
                + "image="
                + image
                + ", plugins="
                + plugins
                + ", readyReplicas="
                + readyReplicas
                + ", replicas="
                + replicas
                + ", resources="
                + resources
                + ", storage="
                + storage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfRabbitMqCrdSpecResponse}. */
    public static final class Builder {
        private JsonField<String> image = JsonField.missing();
        private List<RabbitMqPlugin> plugins;
        private JsonField<Integer> readyReplicas = JsonField.missing();
        private JsonField<Integer> replicas = JsonField.missing();
        private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();
        private JsonField<String> storage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The image the broker runs: the operator's resolved image once it has reconciled,
         * otherwise the pinned <code>spec.image</code>. Absent only before the first reconcile of a
         * broker that pins none.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * The {@code plugins} property.
         *
         * @param plugins the value
         * @return this builder
         */
        public Builder plugins(List<RabbitMqPlugin> plugins) {
            this.plugins = Utils.mutableList(plugins);
            return this;
        }

        /**
         * Adds an item to {@code plugins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPluginsItem(RabbitMqPlugin item) {
            if (this.plugins == null) {
                this.plugins = new ArrayList<>();
            }
            this.plugins.add(item);
            return this;
        }

        /**
         * Nodes that are ready, from the CR status.
         *
         * @param readyReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder readyReplicas(Integer readyReplicas) {
            this.readyReplicas = JsonField.ofNullable(readyReplicas);
            return this;
        }

        /**
         * Pinned node count; absent when the broker tracks the platform default.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resources(ResourceRequirementsSpec resources) {
            this.resources = JsonField.ofNullable(resources);
            return this;
        }

        /**
         * Pinned volume size; absent when the broker tracks the platform default.
         *
         * @param storage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storage(String storage) {
            this.storage = JsonField.ofNullable(storage);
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
         * The {@code HfRabbitMqCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfRabbitMqCrdSpecResponse build() {
            Utils.checkRequired(plugins, "plugins");
            return new HfRabbitMqCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfRabbitMqCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfRabbitMqCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, HfRabbitMqCrdSpecResponse.class);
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
