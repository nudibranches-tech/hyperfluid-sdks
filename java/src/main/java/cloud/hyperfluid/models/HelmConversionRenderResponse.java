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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionRenderResponse {
    @JsonProperty("chart_name")
    private String chartName;

    @JsonProperty("chart_version")
    private String chartVersion;

    @JsonProperty("objects")
    private Long objects;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionRenderResponse() {}

    private HelmConversionRenderResponse(Builder builder) {
        this.chartName = builder.chartName;
        this.chartVersion = builder.chartVersion;
        this.objects = builder.objects;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionRenderResponse}.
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
        builder.chartName = chartName;
        builder.chartVersion = chartVersion;
        builder.objects = objects;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code chart_name} property.
     *
     * @return the value, never null
     */
    public String chartName() {
        return Utils.required(chartName, "chart_name");
    }

    /**
     * The {@code chart_version} property.
     *
     * @return the value, never null
     */
    public String chartVersion() {
        return Utils.required(chartVersion, "chart_version");
    }

    /**
     * The {@code objects} property.
     *
     * @return the value, never null
     */
    public Long objects() {
        return Utils.required(objects, "objects");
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
        HelmConversionRenderResponse that = (HelmConversionRenderResponse) o;
        return Objects.equals(chartName, that.chartName)
                && Objects.equals(chartVersion, that.chartVersion)
                && Objects.equals(objects, that.objects)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chartName, chartVersion, objects, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionRenderResponse{"
                + "chartName="
                + chartName
                + ", chartVersion="
                + chartVersion
                + ", objects="
                + objects
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionRenderResponse}. */
    public static final class Builder {
        private String chartName;
        private String chartVersion;
        private Long objects;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code chart_name} property.
         *
         * @param chartName the value
         * @return this builder
         */
        public Builder chartName(String chartName) {
            this.chartName = chartName;
            return this;
        }

        /**
         * The {@code chart_version} property.
         *
         * @param chartVersion the value
         * @return this builder
         */
        public Builder chartVersion(String chartVersion) {
            this.chartVersion = chartVersion;
            return this;
        }

        /**
         * The {@code objects} property.
         *
         * @param objects the value
         * @return this builder
         */
        public Builder objects(Long objects) {
            this.objects = objects;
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
         * The {@code HelmConversionRenderResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionRenderResponse build() {
            Utils.checkRequired(chartName, "chart_name");
            Utils.checkRequired(chartVersion, "chart_version");
            Utils.checkRequired(objects, "objects");
            return new HelmConversionRenderResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionRenderResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionRenderResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionRenderResponse.class);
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
