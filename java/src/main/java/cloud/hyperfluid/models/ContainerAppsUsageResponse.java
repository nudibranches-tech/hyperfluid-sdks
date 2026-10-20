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
 * Usage of every container app of an environment over a range.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppsUsageResponse {
    @JsonProperty("apps")
    private List<ContainerAppUsageDto> apps;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("range")
    private String range;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppsUsageResponse() {}

    private ContainerAppsUsageResponse(Builder builder) {
        this.apps = Utils.copyList(builder.apps);
        this.harborId = builder.harborId;
        this.range = builder.range;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppsUsageResponse}.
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
        builder.apps = Utils.mutableList(apps);
        builder.harborId = harborId;
        builder.range = range;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * One entry per app of the environment, in the order of the app list. An app with no sample in
     * the range (stopped, never started, or metrics not collected yet) is present with empty
     * series.
     *
     * @return the value, never null
     */
    public List<ContainerAppUsageDto> apps() {
        return Utils.required(apps, "apps");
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
     * Wire form of the range (<code>"24h"</code>, …).
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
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
        ContainerAppsUsageResponse that = (ContainerAppsUsageResponse) o;
        return Objects.equals(apps, that.apps)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(range, that.range)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apps, harborId, range, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppsUsageResponse{"
                + "apps="
                + apps
                + ", harborId="
                + harborId
                + ", range="
                + range
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppsUsageResponse}. */
    public static final class Builder {
        private List<ContainerAppUsageDto> apps;
        private UUID harborId;
        private String range;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * One entry per app of the environment, in the order of the app list. An app with no sample
         * in the range (stopped, never started, or metrics not collected yet) is present with empty
         * series.
         *
         * @param apps the value
         * @return this builder
         */
        public Builder apps(List<ContainerAppUsageDto> apps) {
            this.apps = Utils.mutableList(apps);
            return this;
        }

        /**
         * Adds an item to {@code apps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppsItem(ContainerAppUsageDto item) {
            if (this.apps == null) {
                this.apps = new ArrayList<>();
            }
            this.apps.add(item);
            return this;
        }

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
         * Wire form of the range (<code>"24h"</code>, …).
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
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
         * The {@code ContainerAppsUsageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppsUsageResponse build() {
            Utils.checkRequired(apps, "apps");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(range, "range");
            return new ContainerAppsUsageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppsUsageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppsUsageResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppsUsageResponse.class);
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
