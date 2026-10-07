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

/**
 * The persistent volumes of a container app, one entry per <code>spec.persistence</code> entry in
 * spec order — an app without persistence gets an empty list, not an error.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppVolumesResponse {
    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("volumes")
    private List<ContainerAppVolumeUsageDto> volumes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppVolumesResponse() {}

    private ContainerAppVolumesResponse(Builder builder) {
        this.resourceId = builder.resourceId;
        this.volumes = Utils.copyList(builder.volumes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppVolumesResponse}.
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
        builder.resourceId = resourceId;
        builder.volumes = Utils.mutableList(volumes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code volumes} property.
     *
     * @return the value, never null
     */
    public List<ContainerAppVolumeUsageDto> volumes() {
        return Utils.required(volumes, "volumes");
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
        ContainerAppVolumesResponse that = (ContainerAppVolumesResponse) o;
        return Objects.equals(resourceId, that.resourceId)
                && Objects.equals(volumes, that.volumes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resourceId, volumes, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppVolumesResponse{"
                + "resourceId="
                + resourceId
                + ", volumes="
                + volumes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppVolumesResponse}. */
    public static final class Builder {
        private String resourceId;
        private List<ContainerAppVolumeUsageDto> volumes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code volumes} property.
         *
         * @param volumes the value
         * @return this builder
         */
        public Builder volumes(List<ContainerAppVolumeUsageDto> volumes) {
            this.volumes = Utils.mutableList(volumes);
            return this;
        }

        /**
         * Adds an item to {@code volumes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVolumesItem(ContainerAppVolumeUsageDto item) {
            if (this.volumes == null) {
                this.volumes = new ArrayList<>();
            }
            this.volumes.add(item);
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
         * The {@code ContainerAppVolumesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppVolumesResponse build() {
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(volumes, "volumes");
            return new ContainerAppVolumesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppVolumesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppVolumesResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppVolumesResponse.class);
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
