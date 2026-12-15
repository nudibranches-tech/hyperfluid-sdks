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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What one version of an app touches, as the rules read it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VersionFacts {
    @JsonProperty("exposed")
    private List<String> exposed;

    @JsonProperty("models")
    private List<ModelFact> models;

    @JsonProperty("monthly_credits")
    private Long monthlyCredits;

    @JsonProperty("resources")
    private List<ResourceFact> resources;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VersionFacts() {}

    private VersionFacts(Builder builder) {
        this.exposed = Utils.copyList(builder.exposed);
        this.models = Utils.copyList(builder.models);
        this.monthlyCredits = builder.monthlyCredits;
        this.resources = Utils.copyList(builder.resources);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VersionFacts}.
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
        builder.exposed = Utils.mutableList(exposed);
        builder.models = Utils.mutableList(models);
        builder.monthlyCredits = monthlyCredits;
        builder.resources = Utils.mutableList(resources);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The parts exposed on their public route, as the deploy wires them (<code>wiring.expose</code>
     * ): the <code>web</code> parts of the version's <code>yggdrasil.yaml</code>. Reachable from
     * outside the organization.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> exposed() {
        return Optional.ofNullable(exposed);
    }

    /**
     * The {@code models} property.
     *
     * @return the value, never null
     */
    public List<ModelFact> models() {
        return Utils.required(models, "models");
    }

    /**
     * The monthly ceiling of the app's model keys in Production, in credits (rounded up): the only
     * cost the platform knows of an app before it runs.
     *
     * @return the value, never null
     */
    public Long monthlyCredits() {
        return Utils.required(monthlyCredits, "monthly_credits");
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public List<ResourceFact> resources() {
        return Utils.required(resources, "resources");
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
        VersionFacts that = (VersionFacts) o;
        return Objects.equals(exposed, that.exposed)
                && Objects.equals(models, that.models)
                && Objects.equals(monthlyCredits, that.monthlyCredits)
                && Objects.equals(resources, that.resources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exposed, models, monthlyCredits, resources, additionalProperties);
    }

    @Override
    public String toString() {
        return "VersionFacts{"
                + "exposed="
                + exposed
                + ", models="
                + models
                + ", monthlyCredits="
                + monthlyCredits
                + ", resources="
                + resources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VersionFacts}. */
    public static final class Builder {
        private List<String> exposed;
        private List<ModelFact> models;
        private Long monthlyCredits;
        private List<ResourceFact> resources;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The parts exposed on their public route, as the deploy wires them (<code>wiring.expose
         * </code>): the <code>web</code> parts of the version's <code>yggdrasil.yaml</code>.
         * Reachable from outside the organization.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(List<String> exposed) {
            this.exposed = Utils.mutableList(exposed);
            return this;
        }

        /**
         * Adds an item to {@code exposed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExposedItem(String item) {
            if (this.exposed == null) {
                this.exposed = new ArrayList<>();
            }
            this.exposed.add(item);
            return this;
        }

        /**
         * The {@code models} property.
         *
         * @param models the value
         * @return this builder
         */
        public Builder models(List<ModelFact> models) {
            this.models = Utils.mutableList(models);
            return this;
        }

        /**
         * Adds an item to {@code models}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addModelsItem(ModelFact item) {
            if (this.models == null) {
                this.models = new ArrayList<>();
            }
            this.models.add(item);
            return this;
        }

        /**
         * The monthly ceiling of the app's model keys in Production, in credits (rounded up): the
         * only cost the platform knows of an app before it runs.
         *
         * @param monthlyCredits the value
         * @return this builder
         */
        public Builder monthlyCredits(Long monthlyCredits) {
            this.monthlyCredits = monthlyCredits;
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<ResourceFact> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(ResourceFact item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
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
         * The {@code VersionFacts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VersionFacts build() {
            Utils.checkRequired(models, "models");
            Utils.checkRequired(monthlyCredits, "monthly_credits");
            Utils.checkRequired(resources, "resources");
            return new VersionFacts(this);
        }
    }

    /**
     * Parse {@code json} as {@code VersionFacts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VersionFacts fromJson(String json) {
        return Utils.parse(json, VersionFacts.class);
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
