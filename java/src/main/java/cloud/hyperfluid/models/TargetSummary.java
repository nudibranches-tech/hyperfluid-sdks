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
 * What the requester holds today and how they asked before.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TargetSummary {
    @JsonProperty("approved_90d")
    private Integer approved90d;

    @JsonProperty("hidden_lines")
    private Integer hiddenLines;

    @JsonProperty("lines")
    private List<TargetLine> lines;

    @JsonProperty("rejected_90d")
    private Integer rejected90d;

    @JsonProperty("requests_90d")
    private Integer requests90d;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TargetSummary() {}

    private TargetSummary(Builder builder) {
        this.approved90d = builder.approved90d;
        this.hiddenLines = builder.hiddenLines;
        this.lines = Utils.copyList(builder.lines);
        this.rejected90d = builder.rejected90d;
        this.requests90d = builder.requests90d;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TargetSummary}.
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
        builder.approved90d = approved90d;
        builder.hiddenLines = hiddenLines;
        builder.lines = Utils.mutableList(lines);
        builder.rejected90d = rejected90d;
        builder.requests90d = requests90d;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approved_90d} property.
     *
     * @return the value, never null
     */
    public Integer approved90d() {
        return Utils.required(approved90d, "approved_90d");
    }

    /**
     * Bindings in environments the viewer cannot read, counted and not named.
     *
     * @return the value, never null
     */
    public Integer hiddenLines() {
        return Utils.required(hiddenLines, "hidden_lines");
    }

    /**
     * The requester's own bindings in the organization and in the environments the viewer can read.
     *
     * @return the value, never null
     */
    public List<TargetLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The {@code rejected_90d} property.
     *
     * @return the value, never null
     */
    public Integer rejected90d() {
        return Utils.required(rejected90d, "rejected_90d");
    }

    /**
     * Requests the requester opened in the last 90 days, this one excluded.
     *
     * @return the value, never null
     */
    public Integer requests90d() {
        return Utils.required(requests90d, "requests_90d");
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
        TargetSummary that = (TargetSummary) o;
        return Objects.equals(approved90d, that.approved90d)
                && Objects.equals(hiddenLines, that.hiddenLines)
                && Objects.equals(lines, that.lines)
                && Objects.equals(rejected90d, that.rejected90d)
                && Objects.equals(requests90d, that.requests90d)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approved90d, hiddenLines, lines, rejected90d, requests90d, additionalProperties);
    }

    @Override
    public String toString() {
        return "TargetSummary{"
                + "approved90d="
                + approved90d
                + ", hiddenLines="
                + hiddenLines
                + ", lines="
                + lines
                + ", rejected90d="
                + rejected90d
                + ", requests90d="
                + requests90d
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TargetSummary}. */
    public static final class Builder {
        private Integer approved90d;
        private Integer hiddenLines;
        private List<TargetLine> lines;
        private Integer rejected90d;
        private Integer requests90d;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approved_90d} property.
         *
         * @param approved90d the value
         * @return this builder
         */
        public Builder approved90d(Integer approved90d) {
            this.approved90d = approved90d;
            return this;
        }

        /**
         * Bindings in environments the viewer cannot read, counted and not named.
         *
         * @param hiddenLines the value
         * @return this builder
         */
        public Builder hiddenLines(Integer hiddenLines) {
            this.hiddenLines = hiddenLines;
            return this;
        }

        /**
         * The requester's own bindings in the organization and in the environments the viewer can
         * read.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<TargetLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(TargetLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * The {@code rejected_90d} property.
         *
         * @param rejected90d the value
         * @return this builder
         */
        public Builder rejected90d(Integer rejected90d) {
            this.rejected90d = rejected90d;
            return this;
        }

        /**
         * Requests the requester opened in the last 90 days, this one excluded.
         *
         * @param requests90d the value
         * @return this builder
         */
        public Builder requests90d(Integer requests90d) {
            this.requests90d = requests90d;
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
         * The {@code TargetSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TargetSummary build() {
            Utils.checkRequired(approved90d, "approved_90d");
            Utils.checkRequired(hiddenLines, "hidden_lines");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(rejected90d, "rejected_90d");
            Utils.checkRequired(requests90d, "requests_90d");
            return new TargetSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code TargetSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TargetSummary fromJson(String json) {
        return Utils.parse(json, TargetSummary.class);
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
