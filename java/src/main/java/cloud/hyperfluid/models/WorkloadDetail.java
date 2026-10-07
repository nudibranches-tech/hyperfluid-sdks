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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadDetail {
    @JsonProperty("containers")
    private List<ContainerRow> containers;

    @JsonProperty("images")
    private List<ImageScanDetail> images;

    @JsonProperty("network")
    private DeclaredNetwork network;

    @JsonProperty("observed")
    private ObservedFlows observed;

    @JsonProperty("workload")
    private WorkloadRow workload;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadDetail() {}

    private WorkloadDetail(Builder builder) {
        this.containers = Utils.copyList(builder.containers);
        this.images = Utils.copyList(builder.images);
        this.network = builder.network;
        this.observed = builder.observed;
        this.workload = builder.workload;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadDetail}.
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
        builder.containers = Utils.mutableList(containers);
        builder.images = Utils.mutableList(images);
        builder.network = network;
        builder.observed = observed;
        builder.workload = workload;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code containers} property.
     *
     * @return the value, never null
     */
    public List<ContainerRow> containers() {
        return Utils.required(containers, "containers");
    }

    /**
     * The {@code images} property.
     *
     * @return the value, never null
     */
    public List<ImageScanDetail> images() {
        return Utils.required(images, "images");
    }

    /**
     * The {@code network} property.
     *
     * @return the value, never null
     */
    public DeclaredNetwork network() {
        return Utils.required(network, "network");
    }

    /**
     * The {@code observed} property.
     *
     * @return the value, never null
     */
    public ObservedFlows observed() {
        return Utils.required(observed, "observed");
    }

    /**
     * The {@code workload} property.
     *
     * @return the value, never null
     */
    public WorkloadRow workload() {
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
        WorkloadDetail that = (WorkloadDetail) o;
        return Objects.equals(containers, that.containers)
                && Objects.equals(images, that.images)
                && Objects.equals(network, that.network)
                && Objects.equals(observed, that.observed)
                && Objects.equals(workload, that.workload)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(containers, images, network, observed, workload, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadDetail{"
                + "containers="
                + containers
                + ", images="
                + images
                + ", network="
                + network
                + ", observed="
                + observed
                + ", workload="
                + workload
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadDetail}. */
    public static final class Builder {
        private List<ContainerRow> containers;
        private List<ImageScanDetail> images;
        private DeclaredNetwork network;
        private ObservedFlows observed;
        private WorkloadRow workload;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code containers} property.
         *
         * @param containers the value
         * @return this builder
         */
        public Builder containers(List<ContainerRow> containers) {
            this.containers = Utils.mutableList(containers);
            return this;
        }

        /**
         * Adds an item to {@code containers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContainersItem(ContainerRow item) {
            if (this.containers == null) {
                this.containers = new ArrayList<>();
            }
            this.containers.add(item);
            return this;
        }

        /**
         * The {@code images} property.
         *
         * @param images the value
         * @return this builder
         */
        public Builder images(List<ImageScanDetail> images) {
            this.images = Utils.mutableList(images);
            return this;
        }

        /**
         * Adds an item to {@code images}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addImagesItem(ImageScanDetail item) {
            if (this.images == null) {
                this.images = new ArrayList<>();
            }
            this.images.add(item);
            return this;
        }

        /**
         * The {@code network} property.
         *
         * @param network the value
         * @return this builder
         */
        public Builder network(DeclaredNetwork network) {
            this.network = network;
            return this;
        }

        /**
         * The {@code observed} property.
         *
         * @param observed the value
         * @return this builder
         */
        public Builder observed(ObservedFlows observed) {
            this.observed = observed;
            return this;
        }

        /**
         * The {@code workload} property.
         *
         * @param workload the value
         * @return this builder
         */
        public Builder workload(WorkloadRow workload) {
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
         * The {@code WorkloadDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadDetail build() {
            Utils.checkRequired(containers, "containers");
            Utils.checkRequired(images, "images");
            Utils.checkRequired(network, "network");
            Utils.checkRequired(observed, "observed");
            Utils.checkRequired(workload, "workload");
            return new WorkloadDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadDetail fromJson(String json) {
        return Utils.parse(json, WorkloadDetail.class);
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
