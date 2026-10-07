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
public final class ObservedFlows {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("flows")
    private List<ObservedFlow> flows;

    @JsonProperty("window")
    private String window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObservedFlows() {}

    private ObservedFlows(Builder builder) {
        this.available = builder.available;
        this.flows = Utils.copyList(builder.flows);
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObservedFlows}.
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
        builder.available = available;
        builder.flows = Utils.mutableList(flows);
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>false</code> when Hubble metrics are absent (Cilium not installed, or the dev cluster's
     * Hubble metrics aren't scraped) — the UI degrades to "not available" rather than showing an
     * empty (and misleadingly reassuring) flow list.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The {@code flows} property.
     *
     * @return the value, never null
     */
    public List<ObservedFlow> flows() {
        return Utils.required(flows, "flows");
    }

    /**
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public String window() {
        return Utils.required(window, "window");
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
        ObservedFlows that = (ObservedFlows) o;
        return Objects.equals(available, that.available)
                && Objects.equals(flows, that.flows)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(available, flows, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "ObservedFlows{"
                + "available="
                + available
                + ", flows="
                + flows
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObservedFlows}. */
    public static final class Builder {
        private Boolean available;
        private List<ObservedFlow> flows;
        private String window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>false</code> when Hubble metrics are absent (Cilium not installed, or the dev
         * cluster's Hubble metrics aren't scraped) — the UI degrades to "not available" rather than
         * showing an empty (and misleadingly reassuring) flow list.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The {@code flows} property.
         *
         * @param flows the value
         * @return this builder
         */
        public Builder flows(List<ObservedFlow> flows) {
            this.flows = Utils.mutableList(flows);
            return this;
        }

        /**
         * Adds an item to {@code flows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFlowsItem(ObservedFlow item) {
            if (this.flows == null) {
                this.flows = new ArrayList<>();
            }
            this.flows.add(item);
            return this;
        }

        /**
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(String window) {
            this.window = window;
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
         * The {@code ObservedFlows}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObservedFlows build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(flows, "flows");
            Utils.checkRequired(window, "window");
            return new ObservedFlows(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObservedFlows}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObservedFlows fromJson(String json) {
        return Utils.parse(json, ObservedFlows.class);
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
