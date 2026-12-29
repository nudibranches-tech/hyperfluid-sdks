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
public final class ResetKafkaConsumerGroupOffsetsResponse {
    @JsonProperty("dry_run")
    private Boolean dryRun;

    @JsonProperty("offsets")
    private List<KafkaConsumerGroupOffsetChange> offsets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResetKafkaConsumerGroupOffsetsResponse() {}

    private ResetKafkaConsumerGroupOffsetsResponse(Builder builder) {
        this.dryRun = builder.dryRun;
        this.offsets = Utils.copyList(builder.offsets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResetKafkaConsumerGroupOffsetsResponse}.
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
        builder.dryRun = dryRun;
        builder.offsets = Utils.mutableList(offsets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dry_run} property.
     *
     * @return the value, never null
     */
    public Boolean dryRun() {
        return Utils.required(dryRun, "dry_run");
    }

    /**
     * The {@code offsets} property.
     *
     * @return the value, never null
     */
    public List<KafkaConsumerGroupOffsetChange> offsets() {
        return Utils.required(offsets, "offsets");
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
        ResetKafkaConsumerGroupOffsetsResponse that = (ResetKafkaConsumerGroupOffsetsResponse) o;
        return Objects.equals(dryRun, that.dryRun)
                && Objects.equals(offsets, that.offsets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dryRun, offsets, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResetKafkaConsumerGroupOffsetsResponse{"
                + "dryRun="
                + dryRun
                + ", offsets="
                + offsets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResetKafkaConsumerGroupOffsetsResponse}. */
    public static final class Builder {
        private Boolean dryRun;
        private List<KafkaConsumerGroupOffsetChange> offsets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dry_run} property.
         *
         * @param dryRun the value
         * @return this builder
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * The {@code offsets} property.
         *
         * @param offsets the value
         * @return this builder
         */
        public Builder offsets(List<KafkaConsumerGroupOffsetChange> offsets) {
            this.offsets = Utils.mutableList(offsets);
            return this;
        }

        /**
         * Adds an item to {@code offsets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOffsetsItem(KafkaConsumerGroupOffsetChange item) {
            if (this.offsets == null) {
                this.offsets = new ArrayList<>();
            }
            this.offsets.add(item);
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
         * The {@code ResetKafkaConsumerGroupOffsetsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResetKafkaConsumerGroupOffsetsResponse build() {
            Utils.checkRequired(dryRun, "dry_run");
            Utils.checkRequired(offsets, "offsets");
            return new ResetKafkaConsumerGroupOffsetsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResetKafkaConsumerGroupOffsetsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResetKafkaConsumerGroupOffsetsResponse fromJson(String json) {
        return Utils.parse(json, ResetKafkaConsumerGroupOffsetsResponse.class);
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
