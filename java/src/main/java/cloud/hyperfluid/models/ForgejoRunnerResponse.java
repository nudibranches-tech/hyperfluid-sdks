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
import java.util.UUID;

/**
 * Response DTO for a <code>ForgejoRunner</code> CR, including live status fields for polling in the
 * UI.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ForgejoRunnerResponse {
    @JsonProperty("allowlists")
    private List<String> allowlists;

    @JsonProperty("extra_egress_fqdns")
    private List<String> extraEgressFqdns;

    @JsonProperty("flavor")
    private RunnerFlavorDto flavor;

    @JsonProperty("generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> generation = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> labels = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("registry_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> registryHost = JsonField.missing();

    @JsonProperty("replicas")
    private Integer replicas;

    @JsonProperty("resources")
    private RunnerResourcesDto resources;

    @JsonProperty("runner_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerImage = JsonField.missing();

    @JsonProperty("status")
    private ForgejoRunnerStatusResponse status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForgejoRunnerResponse() {}

    private ForgejoRunnerResponse(Builder builder) {
        this.allowlists = Utils.copyList(builder.allowlists);
        this.extraEgressFqdns = Utils.copyList(builder.extraEgressFqdns);
        this.flavor = builder.flavor;
        this.generation = builder.generation;
        this.harborId = builder.harborId;
        this.labels = builder.labels.map(Utils::copyList);
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.registryHost = builder.registryHost;
        this.replicas = builder.replicas;
        this.resources = builder.resources;
        this.runnerImage = builder.runnerImage;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForgejoRunnerResponse}.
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
        builder.allowlists = Utils.mutableList(allowlists);
        builder.extraEgressFqdns = Utils.mutableList(extraEgressFqdns);
        builder.flavor = flavor;
        builder.generation = generation;
        builder.harborId = harborId;
        builder.labels = labels.map(Utils::mutableList);
        builder.name = name;
        builder.organizationId = organizationId;
        builder.registryHost = registryHost;
        builder.replicas = replicas;
        builder.resources = resources;
        builder.runnerImage = runnerImage;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Names of the egress allow-lists attached to this runner.
     *
     * @return the value, never null
     */
    public List<String> allowlists() {
        return Utils.required(allowlists, "allowlists");
    }

    /**
     * Extra egress FQDNs as stored on the CR, including the platform registry host the console
     * injects at creation.
     *
     * @return the value, never null
     */
    public List<String> extraEgressFqdns() {
        return Utils.required(extraEgressFqdns, "extra_egress_fqdns");
    }

    /**
     * The {@code flavor} property.
     *
     * @return the value, never null
     */
    public RunnerFlavorDto flavor() {
        return Utils.required(flavor, "flavor");
    }

    /**
     * <code>metadata.generation</code> of the CR; compare with <code>
     * status.egress_observed_generation</code> to detect a pending network change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> generation() {
        return generation.asOptional();
    }

    /**
     * Owning harbor UUID (from <code>spec.harbor_id</code>).
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Runner registration labels (from <code>spec.labels</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> labels() {
        return labels.asOptional();
    }

    /**
     * CR <code>metadata.name</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Owning organization UUID (from <code>spec.organization_id</code>).
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * Platform OCI registry host CI jobs push to (from <code>spec.registry_host</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> registryHost() {
        return registryHost.asOptional();
    }

    /**
     * Configured replica count (from <code>spec.replicas</code>).
     *
     * @return the value, never null
     */
    public Integer replicas() {
        return Utils.required(replicas, "replicas");
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public RunnerResourcesDto resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * Runner container image (from <code>spec.runner_image</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerImage() {
        return runnerImage.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public ForgejoRunnerStatusResponse status() {
        return Utils.required(status, "status");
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
        ForgejoRunnerResponse that = (ForgejoRunnerResponse) o;
        return Objects.equals(allowlists, that.allowlists)
                && Objects.equals(extraEgressFqdns, that.extraEgressFqdns)
                && Objects.equals(flavor, that.flavor)
                && Objects.equals(generation, that.generation)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(labels, that.labels)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(registryHost, that.registryHost)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(resources, that.resources)
                && Objects.equals(runnerImage, that.runnerImage)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowlists,
                extraEgressFqdns,
                flavor,
                generation,
                harborId,
                labels,
                name,
                organizationId,
                registryHost,
                replicas,
                resources,
                runnerImage,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ForgejoRunnerResponse{"
                + "allowlists="
                + allowlists
                + ", extraEgressFqdns="
                + extraEgressFqdns
                + ", flavor="
                + flavor
                + ", generation="
                + generation
                + ", harborId="
                + harborId
                + ", labels="
                + labels
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", registryHost="
                + registryHost
                + ", replicas="
                + replicas
                + ", resources="
                + resources
                + ", runnerImage="
                + runnerImage
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForgejoRunnerResponse}. */
    public static final class Builder {
        private List<String> allowlists;
        private List<String> extraEgressFqdns;
        private RunnerFlavorDto flavor;
        private JsonField<Long> generation = JsonField.missing();
        private UUID harborId;
        private JsonField<List<String>> labels = JsonField.missing();
        private String name;
        private UUID organizationId;
        private JsonField<String> registryHost = JsonField.missing();
        private Integer replicas;
        private RunnerResourcesDto resources;
        private JsonField<String> runnerImage = JsonField.missing();
        private ForgejoRunnerStatusResponse status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Names of the egress allow-lists attached to this runner.
         *
         * @param allowlists the value
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = Utils.mutableList(allowlists);
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            if (this.allowlists == null) {
                this.allowlists = new ArrayList<>();
            }
            this.allowlists.add(item);
            return this;
        }

        /**
         * Extra egress FQDNs as stored on the CR, including the platform registry host the console
         * injects at creation.
         *
         * @param extraEgressFqdns the value
         * @return this builder
         */
        public Builder extraEgressFqdns(List<String> extraEgressFqdns) {
            this.extraEgressFqdns = Utils.mutableList(extraEgressFqdns);
            return this;
        }

        /**
         * Adds an item to {@code extra_egress_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraEgressFqdnsItem(String item) {
            if (this.extraEgressFqdns == null) {
                this.extraEgressFqdns = new ArrayList<>();
            }
            this.extraEgressFqdns.add(item);
            return this;
        }

        /**
         * The {@code flavor} property.
         *
         * @param flavor the value
         * @return this builder
         */
        public Builder flavor(RunnerFlavorDto flavor) {
            this.flavor = flavor;
            return this;
        }

        /**
         * <code>metadata.generation</code> of the CR; compare with <code>
         * status.egress_observed_generation</code> to detect a pending network change.
         *
         * @param generation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder generation(Long generation) {
            this.generation = JsonField.ofNullable(generation);
            return this;
        }

        /**
         * Owning harbor UUID (from <code>spec.harbor_id</code>).
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Runner registration labels (from <code>spec.labels</code>).
         *
         * @param labels the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder labels(List<String> labels) {
            this.labels = JsonField.ofNullable(Utils.mutableList(labels));
            return this;
        }

        /**
         * Adds an item to {@code labels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLabelsItem(String item) {
            List<String> items = this.labels.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.labels = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * CR <code>metadata.name</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Owning organization UUID (from <code>spec.organization_id</code>).
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * Platform OCI registry host CI jobs push to (from <code>spec.registry_host</code>).
         *
         * @param registryHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder registryHost(String registryHost) {
            this.registryHost = JsonField.ofNullable(registryHost);
            return this;
        }

        /**
         * Configured replica count (from <code>spec.replicas</code>).
         *
         * @param replicas the value
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = replicas;
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(RunnerResourcesDto resources) {
            this.resources = resources;
            return this;
        }

        /**
         * Runner container image (from <code>spec.runner_image</code>).
         *
         * @param runnerImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerImage(String runnerImage) {
            this.runnerImage = JsonField.ofNullable(runnerImage);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ForgejoRunnerStatusResponse status) {
            this.status = status;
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
         * The {@code ForgejoRunnerResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForgejoRunnerResponse build() {
            Utils.checkRequired(allowlists, "allowlists");
            Utils.checkRequired(extraEgressFqdns, "extra_egress_fqdns");
            Utils.checkRequired(flavor, "flavor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(replicas, "replicas");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(status, "status");
            return new ForgejoRunnerResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForgejoRunnerResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForgejoRunnerResponse fromJson(String json) {
        return Utils.parse(json, ForgejoRunnerResponse.class);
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
