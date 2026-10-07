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
public final class ListRunsResponse {
    @JsonProperty("runs")
    private List<PipelineRun> runs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ListRunsResponse() {}

    private ListRunsResponse(Builder builder) {
        this.runs = Utils.copyList(builder.runs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ListRunsResponse}.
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
        builder.runs = Utils.mutableList(runs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code runs} property.
     *
     * @return the value, never null
     */
    public List<PipelineRun> runs() {
        return Utils.required(runs, "runs");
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
        ListRunsResponse that = (ListRunsResponse) o;
        return Objects.equals(runs, that.runs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(runs, additionalProperties);
    }

    @Override
    public String toString() {
        return "ListRunsResponse{"
                + "runs="
                + runs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ListRunsResponse}. */
    public static final class Builder {
        private List<PipelineRun> runs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code runs} property.
         *
         * @param runs the value
         * @return this builder
         */
        public Builder runs(List<PipelineRun> runs) {
            this.runs = Utils.mutableList(runs);
            return this;
        }

        /**
         * Adds an item to {@code runs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRunsItem(PipelineRun item) {
            if (this.runs == null) {
                this.runs = new ArrayList<>();
            }
            this.runs.add(item);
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
         * The {@code ListRunsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ListRunsResponse build() {
            Utils.checkRequired(runs, "runs");
            return new ListRunsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ListRunsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ListRunsResponse fromJson(String json) {
        return Utils.parse(json, ListRunsResponse.class);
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
