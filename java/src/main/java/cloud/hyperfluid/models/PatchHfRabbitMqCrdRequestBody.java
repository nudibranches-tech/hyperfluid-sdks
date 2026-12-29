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
public final class PatchHfRabbitMqCrdRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("plugins")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<RabbitMqPlugin>> plugins = JsonField.missing();

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();

    @JsonProperty("storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storage = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchHfRabbitMqCrdRequestBody() {}

    private PatchHfRabbitMqCrdRequestBody(Builder builder) {
        this.description = builder.description;
        this.egress = builder.egress;
        this.image = builder.image;
        this.plugins = builder.plugins.map(Utils::copyList);
        this.replicas = builder.replicas;
        this.resources = builder.resources;
        this.storage = builder.storage;
        this.tags = builder.tags.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchHfRabbitMqCrdRequestBody}.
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
        builder.description = description;
        builder.egress = egress;
        builder.image = image;
        builder.plugins = plugins.map(Utils::mutableList);
        builder.replicas = replicas;
        builder.resources = resources;
        builder.storage = storage;
        builder.tags = tags.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional description.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * RabbitMQ container image.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
    }

    /**
     * Plugins to enable, from the fixed allowlist. Replaces the current list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<RabbitMqPlugin>> plugins() {
        return plugins.asOptional();
    }

    /**
     * Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster cannot be scaled down,
     * and a lower value is rejected with a 400.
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
     * Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is rejected with a 400.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storage() {
        return storage.asOptional();
    }

    /**
     * User-defined tags.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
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
        PatchHfRabbitMqCrdRequestBody that = (PatchHfRabbitMqCrdRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(image, that.image)
                && Objects.equals(plugins, that.plugins)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resources, that.resources)
                && Objects.equals(storage, that.storage)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                egress,
                image,
                plugins,
                replicas,
                resources,
                storage,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchHfRabbitMqCrdRequestBody{"
                + "description="
                + description
                + ", egress="
                + egress
                + ", image="
                + image
                + ", plugins="
                + plugins
                + ", replicas="
                + replicas
                + ", resources="
                + resources
                + ", storage="
                + storage
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchHfRabbitMqCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<String> image = JsonField.missing();
        private JsonField<List<RabbitMqPlugin>> plugins = JsonField.missing();
        private JsonField<Integer> replicas = JsonField.missing();
        private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();
        private JsonField<String> storage = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional description.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * RabbitMQ container image.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * Plugins to enable, from the fixed allowlist. Replaces the current list.
         *
         * @param plugins the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plugins(List<RabbitMqPlugin> plugins) {
            this.plugins = JsonField.ofNullable(Utils.mutableList(plugins));
            return this;
        }

        /**
         * Adds an item to {@code plugins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPluginsItem(RabbitMqPlugin item) {
            List<RabbitMqPlugin> items = this.plugins.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.plugins = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster cannot be scaled
         * down, and a lower value is rejected with a 400.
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
         * Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is rejected with a
         * 400.
         *
         * @param storage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storage(String storage) {
            this.storage = JsonField.ofNullable(storage);
            return this;
        }

        /**
         * User-defined tags.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code PatchHfRabbitMqCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchHfRabbitMqCrdRequestBody build() {
            return new PatchHfRabbitMqCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchHfRabbitMqCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchHfRabbitMqCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchHfRabbitMqCrdRequestBody.class);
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
