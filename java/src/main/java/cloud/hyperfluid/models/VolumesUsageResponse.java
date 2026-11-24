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
import java.util.UUID;

/**
 * Current fill of every volume of an environment.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumesUsageResponse {
    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("volumes")
    private List<VolumeFillDto> volumes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumesUsageResponse() {}

    private VolumesUsageResponse(Builder builder) {
        this.harborId = builder.harborId;
        this.volumes = Utils.copyList(builder.volumes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumesUsageResponse}.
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
        builder.harborId = harborId;
        builder.volumes = Utils.mutableList(volumes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * One entry per volume the kubelet reported in the last minutes, by name. A volume that is
     * absent has no recent figure (not attached, or its node serves no stats).
     *
     * @return the value, never null
     */
    public List<VolumeFillDto> volumes() {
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
        VolumesUsageResponse that = (VolumesUsageResponse) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(volumes, that.volumes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(harborId, volumes, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumesUsageResponse{"
                + "harborId="
                + harborId
                + ", volumes="
                + volumes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumesUsageResponse}. */
    public static final class Builder {
        private UUID harborId;
        private List<VolumeFillDto> volumes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * One entry per volume the kubelet reported in the last minutes, by name. A volume that is
         * absent has no recent figure (not attached, or its node serves no stats).
         *
         * @param volumes the value
         * @return this builder
         */
        public Builder volumes(List<VolumeFillDto> volumes) {
            this.volumes = Utils.mutableList(volumes);
            return this;
        }

        /**
         * Adds an item to {@code volumes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVolumesItem(VolumeFillDto item) {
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
         * The {@code VolumesUsageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumesUsageResponse build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(volumes, "volumes");
            return new VolumesUsageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumesUsageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumesUsageResponse fromJson(String json) {
        return Utils.parse(json, VolumesUsageResponse.class);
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
