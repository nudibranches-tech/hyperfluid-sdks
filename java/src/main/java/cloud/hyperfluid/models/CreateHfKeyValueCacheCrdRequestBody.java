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
public final class CreateHfKeyValueCacheCrdRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("maxmemory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemory = JsonField.missing();

    @JsonProperty("maxmemory_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemoryPolicy = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("port_forward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> portForward = JsonField.missing();

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateHfKeyValueCacheCrdRequestBody() {}

    private CreateHfKeyValueCacheCrdRequestBody(Builder builder) {
        this.description = builder.description;
        this.egress = builder.egress;
        this.image = builder.image;
        this.maxmemory = builder.maxmemory;
        this.maxmemoryPolicy = builder.maxmemoryPolicy;
        this.name = builder.name;
        this.portForward = builder.portForward;
        this.resources = builder.resources;
        this.tags = Utils.copyList(builder.tags);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateHfKeyValueCacheCrdRequestBody}.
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
        builder.maxmemory = maxmemory;
        builder.maxmemoryPolicy = maxmemoryPolicy;
        builder.name = name;
        builder.portForward = portForward;
        builder.resources = resources;
        builder.tags = Utils.mutableList(tags);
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
     * Valkey container image. Omit to use the platform's image, and to follow it when it changes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
    }

    /**
     * Valkey maxmemory setting (e.g. "256mb").
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemory() {
        return maxmemory.asOptional();
    }

    /**
     * Valkey eviction policy.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemoryPolicy() {
        return maxmemoryPolicy.asOptional();
    }

    /**
     * Must be a valid RFC 1035 label: lowercase, starts with a letter, ends with a letter or digit,
     * only letters/digits/hyphens in between.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Port forwarding: <code>true</code> lets principals holding <code>
     * hf_key_value_cache:port_forward</code> on this cache open tunnels to its port with <code>
     * hfctl port-forward cache/&lt;name&gt; 6379</code>. Omit, or <code>false</code>, to keep it
     * off (it is never defaulted). <code>true</code> is refused with 403 <code>
     * PORT_FORWARD_DISABLED</code> while the platform administrator keeps the <code>
     * key_value_caches_port_forward</code> rule off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> portForward() {
        return portForward.asOptional();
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
     * User-defined tags.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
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
        CreateHfKeyValueCacheCrdRequestBody that = (CreateHfKeyValueCacheCrdRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(image, that.image)
                && Objects.equals(maxmemory, that.maxmemory)
                && Objects.equals(maxmemoryPolicy, that.maxmemoryPolicy)
                && Objects.equals(name, that.name)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(resources, that.resources)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                egress,
                image,
                maxmemory,
                maxmemoryPolicy,
                name,
                portForward,
                resources,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateHfKeyValueCacheCrdRequestBody{"
                + "description="
                + description
                + ", egress="
                + egress
                + ", image="
                + image
                + ", maxmemory="
                + maxmemory
                + ", maxmemoryPolicy="
                + maxmemoryPolicy
                + ", name="
                + name
                + ", portForward="
                + portForward
                + ", resources="
                + resources
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateHfKeyValueCacheCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<String> image = JsonField.missing();
        private JsonField<String> maxmemory = JsonField.missing();
        private JsonField<String> maxmemoryPolicy = JsonField.missing();
        private String name;
        private JsonField<Boolean> portForward = JsonField.missing();
        private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();
        private List<String> tags;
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
         * Valkey container image. Omit to use the platform's image, and to follow it when it
         * changes.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * Valkey maxmemory setting (e.g. "256mb").
         *
         * @param maxmemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemory(String maxmemory) {
            this.maxmemory = JsonField.ofNullable(maxmemory);
            return this;
        }

        /**
         * Valkey eviction policy.
         *
         * @param maxmemoryPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemoryPolicy(String maxmemoryPolicy) {
            this.maxmemoryPolicy = JsonField.ofNullable(maxmemoryPolicy);
            return this;
        }

        /**
         * Must be a valid RFC 1035 label: lowercase, starts with a letter, ends with a letter or
         * digit, only letters/digits/hyphens in between.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Port forwarding: <code>true</code> lets principals holding <code>
         * hf_key_value_cache:port_forward</code> on this cache open tunnels to its port with <code>
         * hfctl port-forward cache/&lt;name&gt; 6379</code>. Omit, or <code>false</code>, to keep
         * it off (it is never defaulted). <code>true</code> is refused with 403 <code>
         * PORT_FORWARD_DISABLED</code> while the platform administrator keeps the <code>
         * key_value_caches_port_forward</code> rule off.
         *
         * @param portForward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = JsonField.ofNullable(portForward);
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
         * User-defined tags.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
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
         * The {@code CreateHfKeyValueCacheCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateHfKeyValueCacheCrdRequestBody build() {
            Utils.checkRequired(name, "name");
            return new CreateHfKeyValueCacheCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateHfKeyValueCacheCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateHfKeyValueCacheCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateHfKeyValueCacheCrdRequestBody.class);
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
