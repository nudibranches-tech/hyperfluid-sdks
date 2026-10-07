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
 * Resource requests and limits for the container. <code>limits.cpu</code> is intentionally omitted
 * from most defaults: an unset CPU limit avoids CPU throttling (the kernel CFS scheduler throttles
 * containers that hit their quota even when the node has spare capacity). Set it only when you need
 * hard isolation guarantees.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceRequirementsSpec {
    @JsonProperty("limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceSpec> limits = JsonField.missing();

    @JsonProperty("requests")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceSpec> requests = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceRequirementsSpec() {}

    private ResourceRequirementsSpec(Builder builder) {
        this.limits = builder.limits;
        this.requests = builder.requests;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceRequirementsSpec}.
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
        builder.limits = limits;
        builder.requests = requests;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceSpec> limits() {
        return limits.asOptional();
    }

    /**
     * The {@code requests} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceSpec> requests() {
        return requests.asOptional();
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
        ResourceRequirementsSpec that = (ResourceRequirementsSpec) o;
        return Objects.equals(limits, that.limits)
                && Objects.equals(requests, that.requests)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limits, requests, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceRequirementsSpec{"
                + "limits="
                + limits
                + ", requests="
                + requests
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceRequirementsSpec}. */
    public static final class Builder {
        private JsonField<ResourceSpec> limits = JsonField.missing();
        private JsonField<ResourceSpec> requests = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code limits} property.
         *
         * @param limits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limits(ResourceSpec limits) {
            this.limits = JsonField.ofNullable(limits);
            return this;
        }

        /**
         * The {@code requests} property.
         *
         * @param requests the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requests(ResourceSpec requests) {
            this.requests = JsonField.ofNullable(requests);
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
         * The {@code ResourceRequirementsSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceRequirementsSpec build() {
            return new ResourceRequirementsSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceRequirementsSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceRequirementsSpec fromJson(String json) {
        return Utils.parse(json, ResourceRequirementsSpec.class);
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
