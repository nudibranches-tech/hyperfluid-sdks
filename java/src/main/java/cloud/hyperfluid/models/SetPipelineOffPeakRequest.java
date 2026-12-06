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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Request body for PUT /organizations/{org_id}/pipelines/{pipeline_id}/off-peak
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetPipelineOffPeakRequest {
    @JsonProperty("off_peak")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffPeakMode> offPeak = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetPipelineOffPeakRequest() {}

    private SetPipelineOffPeakRequest(Builder builder) {
        this.offPeak = builder.offPeak;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetPipelineOffPeakRequest}.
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
        builder.offPeak = offPeak;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code off_peak} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffPeakMode> offPeak() {
        return offPeak.asOptional();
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
        SetPipelineOffPeakRequest that = (SetPipelineOffPeakRequest) o;
        return Objects.equals(offPeak, that.offPeak)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(offPeak, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetPipelineOffPeakRequest{"
                + "offPeak="
                + offPeak
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetPipelineOffPeakRequest}. */
    public static final class Builder {
        private JsonField<OffPeakMode> offPeak = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code off_peak} property.
         *
         * @param offPeak the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offPeak(OffPeakMode offPeak) {
            this.offPeak = JsonField.ofNullable(offPeak);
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
         * The {@code SetPipelineOffPeakRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetPipelineOffPeakRequest build() {
            return new SetPipelineOffPeakRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetPipelineOffPeakRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetPipelineOffPeakRequest fromJson(String json) {
        return Utils.parse(json, SetPipelineOffPeakRequest.class);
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
