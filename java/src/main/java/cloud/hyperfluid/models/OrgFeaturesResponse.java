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
public final class OrgFeaturesResponse {
    @JsonProperty("features")
    private List<OrgFeatureState> features;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgFeaturesResponse() {}

    private OrgFeaturesResponse(Builder builder) {
        this.features = Utils.copyList(builder.features);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgFeaturesResponse}.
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
        builder.features = Utils.mutableList(features);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code features} property.
     *
     * @return the value, never null
     */
    public List<OrgFeatureState> features() {
        return Utils.required(features, "features");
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
        OrgFeaturesResponse that = (OrgFeaturesResponse) o;
        return Objects.equals(features, that.features)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(features, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgFeaturesResponse{"
                + "features="
                + features
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgFeaturesResponse}. */
    public static final class Builder {
        private List<OrgFeatureState> features;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code features} property.
         *
         * @param features the value
         * @return this builder
         */
        public Builder features(List<OrgFeatureState> features) {
            this.features = Utils.mutableList(features);
            return this;
        }

        /**
         * Adds an item to {@code features}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFeaturesItem(OrgFeatureState item) {
            if (this.features == null) {
                this.features = new ArrayList<>();
            }
            this.features.add(item);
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
         * The {@code OrgFeaturesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgFeaturesResponse build() {
            Utils.checkRequired(features, "features");
            return new OrgFeaturesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgFeaturesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgFeaturesResponse fromJson(String json) {
        return Utils.parse(json, OrgFeaturesResponse.class);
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
