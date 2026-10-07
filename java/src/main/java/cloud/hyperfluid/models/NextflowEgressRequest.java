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
import java.util.Optional;

/**
 * Egress an environment's head and tasks are granted **on top of** the fixed platform baseline
 * (DNS, the API server, the object store, the platform pipeline-source list). The baseline is not
 * editable and never appears here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowEgressRequest {
    @JsonProperty("allowlists")
    private List<String> allowlists;

    @JsonProperty("fqdns")
    private List<String> fqdns;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowEgressRequest() {}

    private NextflowEgressRequest(Builder builder) {
        this.allowlists = Utils.copyList(builder.allowlists);
        this.fqdns = Utils.copyList(builder.fqdns);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowEgressRequest}.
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
        builder.allowlists = Utils.mutableList(allowlists);
        builder.fqdns = Utils.mutableList(fqdns);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Names of the harbor's egress allow-lists to attach.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowlists() {
        return Optional.ofNullable(allowlists);
    }

    /**
     * Public FQDNs the head and tasks may reach on 443 (<code>example.com</code>, <code>
     * *.example.org</code>). No IP literals, no bare wildcards.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> fqdns() {
        return Optional.ofNullable(fqdns);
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
        NextflowEgressRequest that = (NextflowEgressRequest) o;
        return Objects.equals(allowlists, that.allowlists)
                && Objects.equals(fqdns, that.fqdns)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowlists, fqdns, additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowEgressRequest{"
                + "allowlists="
                + allowlists
                + ", fqdns="
                + fqdns
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowEgressRequest}. */
    public static final class Builder {
        private List<String> allowlists;
        private List<String> fqdns;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Names of the harbor's egress allow-lists to attach.
         *
         * @param allowlists the value
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = Utils.mutableList(allowlists);
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            if (this.allowlists == null) {
                this.allowlists = new ArrayList<>();
            }
            this.allowlists.add(item);
            return this;
        }

        /**
         * Public FQDNs the head and tasks may reach on 443 (<code>example.com</code>, <code>
         * *.example.org</code>). No IP literals, no bare wildcards.
         *
         * @param fqdns the value
         * @return this builder
         */
        public Builder fqdns(List<String> fqdns) {
            this.fqdns = Utils.mutableList(fqdns);
            return this;
        }

        /**
         * Adds an item to {@code fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFqdnsItem(String item) {
            if (this.fqdns == null) {
                this.fqdns = new ArrayList<>();
            }
            this.fqdns.add(item);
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
         * The {@code NextflowEgressRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowEgressRequest build() {
            return new NextflowEgressRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowEgressRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowEgressRequest fromJson(String json) {
        return Utils.parse(json, NextflowEgressRequest.class);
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
