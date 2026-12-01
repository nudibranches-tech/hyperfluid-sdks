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
public final class ResourceMetricsResponse {
    @JsonProperty("end")
    private Long end;

    @JsonProperty("panels")
    private List<MetricPanelDto> panels;

    @JsonProperty("range")
    private String range;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("start")
    private Long start;

    @JsonProperty("step_seconds")
    private Long stepSeconds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceMetricsResponse() {}

    private ResourceMetricsResponse(Builder builder) {
        this.end = builder.end;
        this.panels = Utils.copyList(builder.panels);
        this.range = builder.range;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.start = builder.start;
        this.stepSeconds = builder.stepSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceMetricsResponse}.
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
        builder.end = end;
        builder.panels = Utils.mutableList(panels);
        builder.range = range;
        builder.resourceId = resourceId;
        builder.resourceType = resourceType;
        builder.start = start;
        builder.stepSeconds = stepSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * End of the window read, unix seconds.
     *
     * @return the value, never null
     */
    public Long end() {
        return Utils.required(end, "end");
    }

    /**
     * The {@code panels} property.
     *
     * @return the value, never null
     */
    public List<MetricPanelDto> panels() {
        return Utils.required(panels, "panels");
    }

    /**
     * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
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
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * Start of the window read, unix seconds.
     *
     * @return the value, never null
     */
    public Long start() {
        return Utils.required(start, "start");
    }

    /**
     * The {@code step_seconds} property.
     *
     * @return the value, never null
     */
    public Long stepSeconds() {
        return Utils.required(stepSeconds, "step_seconds");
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
        ResourceMetricsResponse that = (ResourceMetricsResponse) o;
        return Objects.equals(end, that.end)
                && Objects.equals(panels, that.panels)
                && Objects.equals(range, that.range)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(start, that.start)
                && Objects.equals(stepSeconds, that.stepSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                end,
                panels,
                range,
                resourceId,
                resourceType,
                start,
                stepSeconds,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceMetricsResponse{"
                + "end="
                + end
                + ", panels="
                + panels
                + ", range="
                + range
                + ", resourceId="
                + resourceId
                + ", resourceType="
                + resourceType
                + ", start="
                + start
                + ", stepSeconds="
                + stepSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceMetricsResponse}. */
    public static final class Builder {
        private Long end;
        private List<MetricPanelDto> panels;
        private String range;
        private String resourceId;
        private String resourceType;
        private Long start;
        private Long stepSeconds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * End of the window read, unix seconds.
         *
         * @param end the value
         * @return this builder
         */
        public Builder end(Long end) {
            this.end = end;
            return this;
        }

        /**
         * The {@code panels} property.
         *
         * @param panels the value
         * @return this builder
         */
        public Builder panels(List<MetricPanelDto> panels) {
            this.panels = Utils.mutableList(panels);
            return this;
        }

        /**
         * Adds an item to {@code panels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPanelsItem(MetricPanelDto item) {
            if (this.panels == null) {
                this.panels = new ArrayList<>();
            }
            this.panels.add(item);
            return this;
        }

        /**
         * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from
         * </code>/<code>to</code>.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
            return this;
        }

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
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * Start of the window read, unix seconds.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(Long start) {
            this.start = start;
            return this;
        }

        /**
         * The {@code step_seconds} property.
         *
         * @param stepSeconds the value
         * @return this builder
         */
        public Builder stepSeconds(Long stepSeconds) {
            this.stepSeconds = stepSeconds;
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
         * The {@code ResourceMetricsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceMetricsResponse build() {
            Utils.checkRequired(end, "end");
            Utils.checkRequired(panels, "panels");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(start, "start");
            Utils.checkRequired(stepSeconds, "step_seconds");
            return new ResourceMetricsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceMetricsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceMetricsResponse fromJson(String json) {
        return Utils.parse(json, ResourceMetricsResponse.class);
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
