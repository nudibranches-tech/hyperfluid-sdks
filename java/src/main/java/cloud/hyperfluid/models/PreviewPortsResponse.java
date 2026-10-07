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
 * Declared ports first, in their configured order, then detected-only ports ascending. The picker
 * defaults to the first entry, so this ordering is part of the contract.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewPortsResponse {
    @JsonProperty("ports")
    private List<PreviewPort> ports;

    @JsonProperty("skipped")
    private List<SkippedPreviewPort> skipped;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewPortsResponse() {}

    private PreviewPortsResponse(Builder builder) {
        this.ports = Utils.copyList(builder.ports);
        this.skipped = Utils.copyList(builder.skipped);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewPortsResponse}.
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
        builder.ports = Utils.mutableList(ports);
        builder.skipped = Utils.mutableList(skipped);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ports} property.
     *
     * @return the value, never null
     */
    public List<PreviewPort> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * The {@code skipped} property.
     *
     * @return the value, never null
     */
    public List<SkippedPreviewPort> skipped() {
        return Utils.required(skipped, "skipped");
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
        PreviewPortsResponse that = (PreviewPortsResponse) o;
        return Objects.equals(ports, that.ports)
                && Objects.equals(skipped, that.skipped)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ports, skipped, additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewPortsResponse{"
                + "ports="
                + ports
                + ", skipped="
                + skipped
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewPortsResponse}. */
    public static final class Builder {
        private List<PreviewPort> ports;
        private List<SkippedPreviewPort> skipped;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ports} property.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<PreviewPort> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(PreviewPort item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * The {@code skipped} property.
         *
         * @param skipped the value
         * @return this builder
         */
        public Builder skipped(List<SkippedPreviewPort> skipped) {
            this.skipped = Utils.mutableList(skipped);
            return this;
        }

        /**
         * Adds an item to {@code skipped}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkippedItem(SkippedPreviewPort item) {
            if (this.skipped == null) {
                this.skipped = new ArrayList<>();
            }
            this.skipped.add(item);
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
         * The {@code PreviewPortsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewPortsResponse build() {
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(skipped, "skipped");
            return new PreviewPortsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewPortsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewPortsResponse fromJson(String json) {
        return Utils.parse(json, PreviewPortsResponse.class);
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
