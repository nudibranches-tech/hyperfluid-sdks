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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Extra configuration for the model serving instance.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelConfig {
    @JsonProperty("decision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecisionServingConfig> decision = JsonField.missing();

    @JsonProperty("extraArgs")
    private List<String> extraArgs;

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("maxModelLen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxModelLen = JsonField.missing();

    @JsonProperty("schedulingPolicy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SchedulingPolicy> schedulingPolicy = JsonField.missing();

    @JsonProperty("servedModelName")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> servedModelName = JsonField.missing();

    @JsonProperty("storageUri")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> storageUri = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelConfig() {}

    private ModelConfig(Builder builder) {
        this.decision = builder.decision;
        this.extraArgs = Utils.copyList(builder.extraArgs);
        this.image = builder.image;
        this.maxModelLen = builder.maxModelLen;
        this.schedulingPolicy = builder.schedulingPolicy;
        this.servedModelName = builder.servedModelName;
        this.storageUri = builder.storageUri;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelConfig}.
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
        builder.decision = decision;
        builder.extraArgs = Utils.mutableList(extraArgs);
        builder.image = image;
        builder.maxModelLen = maxModelLen;
        builder.schedulingPolicy = schedulingPolicy;
        builder.servedModelName = servedModelName;
        builder.storageUri = storageUri;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code decision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DecisionServingConfig> decision() {
        return decision.asOptional();
    }

    /**
     * Extra CLI arguments passed to the runtime
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> extraArgs() {
        return Optional.ofNullable(extraArgs);
    }

    /**
     * Container image override (decision and transcription servings). Absent means the platform
     * default, resolved at reconcile time and never written here, so an image bump reaches existing
     * servings.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
    }

    /**
     * Maximum model context length (vLLM --max-model-len)
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxModelLen() {
        return maxModelLen.asOptional();
    }

    /**
     * The {@code schedulingPolicy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SchedulingPolicy> schedulingPolicy() {
        return schedulingPolicy.asOptional();
    }

    /**
     * Served model name override
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> servedModelName() {
        return servedModelName.asOptional();
    }

    /**
     * Custom storage URI (e.g. s3:// or pvc://)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> storageUri() {
        return storageUri.asOptional();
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
        ModelConfig that = (ModelConfig) o;
        return Objects.equals(decision, that.decision)
                && Objects.equals(extraArgs, that.extraArgs)
                && Objects.equals(image, that.image)
                && Objects.equals(maxModelLen, that.maxModelLen)
                && Objects.equals(schedulingPolicy, that.schedulingPolicy)
                && Objects.equals(servedModelName, that.servedModelName)
                && Objects.equals(storageUri, that.storageUri)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                decision,
                extraArgs,
                image,
                maxModelLen,
                schedulingPolicy,
                servedModelName,
                storageUri,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelConfig{"
                + "decision="
                + decision
                + ", extraArgs="
                + extraArgs
                + ", image="
                + image
                + ", maxModelLen="
                + maxModelLen
                + ", schedulingPolicy="
                + schedulingPolicy
                + ", servedModelName="
                + servedModelName
                + ", storageUri="
                + storageUri
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelConfig}. */
    public static final class Builder {
        private JsonField<DecisionServingConfig> decision = JsonField.missing();
        private List<String> extraArgs;
        private JsonField<String> image = JsonField.missing();
        private JsonField<Integer> maxModelLen = JsonField.missing();
        private JsonField<SchedulingPolicy> schedulingPolicy = JsonField.missing();
        private JsonField<String> servedModelName = JsonField.missing();
        private JsonField<String> storageUri = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code decision} property.
         *
         * @param decision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decision(DecisionServingConfig decision) {
            this.decision = JsonField.ofNullable(decision);
            return this;
        }

        /**
         * Extra CLI arguments passed to the runtime
         *
         * @param extraArgs the value
         * @return this builder
         */
        public Builder extraArgs(List<String> extraArgs) {
            this.extraArgs = Utils.mutableList(extraArgs);
            return this;
        }

        /**
         * Adds an item to {@code extraArgs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraArgsItem(String item) {
            if (this.extraArgs == null) {
                this.extraArgs = new ArrayList<>();
            }
            this.extraArgs.add(item);
            return this;
        }

        /**
         * Container image override (decision and transcription servings). Absent means the platform
         * default, resolved at reconcile time and never written here, so an image bump reaches
         * existing servings.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * Maximum model context length (vLLM --max-model-len)
         *
         * @param maxModelLen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxModelLen(Integer maxModelLen) {
            this.maxModelLen = JsonField.ofNullable(maxModelLen);
            return this;
        }

        /**
         * The {@code schedulingPolicy} property.
         *
         * @param schedulingPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedulingPolicy(SchedulingPolicy schedulingPolicy) {
            this.schedulingPolicy = JsonField.ofNullable(schedulingPolicy);
            return this;
        }

        /**
         * Served model name override
         *
         * @param servedModelName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder servedModelName(String servedModelName) {
            this.servedModelName = JsonField.ofNullable(servedModelName);
            return this;
        }

        /**
         * Custom storage URI (e.g. s3:// or pvc://)
         *
         * @param storageUri the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageUri(String storageUri) {
            this.storageUri = JsonField.ofNullable(storageUri);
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
         * The {@code ModelConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelConfig build() {
            return new ModelConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelConfig fromJson(String json) {
        return Utils.parse(json, ModelConfig.class);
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
