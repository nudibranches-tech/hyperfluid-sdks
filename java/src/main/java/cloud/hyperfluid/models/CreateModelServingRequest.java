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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateModelServingRequest {
    @JsonProperty("cpu")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpu = JsonField.missing();

    @JsonProperty("decision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecisionServingConfig> decision = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("gpu")
    private Integer gpu;

    @JsonProperty("max_model_len")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxModelLen = JsonField.missing();

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("model_id")
    private String modelId;

    @JsonProperty("model_type")
    private ModelType modelType;

    @JsonProperty("runtime")
    private ModelRuntime runtime;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateModelServingRequest() {}

    private CreateModelServingRequest(Builder builder) {
        this.cpu = builder.cpu;
        this.decision = builder.decision;
        this.displayName = builder.displayName;
        this.gpu = builder.gpu;
        this.maxModelLen = builder.maxModelLen;
        this.memory = builder.memory;
        this.modelId = builder.modelId;
        this.modelType = builder.modelType;
        this.runtime = builder.runtime;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateModelServingRequest}.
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
        builder.cpu = cpu;
        builder.decision = decision;
        builder.displayName = displayName;
        builder.gpu = gpu;
        builder.maxModelLen = maxModelLen;
        builder.memory = memory;
        builder.modelId = modelId;
        builder.modelType = modelType;
        builder.runtime = runtime;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent requests 2 cores. A
     * transcription model on CPU takes its thread count from it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpu() {
        return cpu.asOptional();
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
     * Human-readable display name
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * GPU count
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> gpu() {
        return Optional.ofNullable(gpu);
    }

    /**
     * Maximum model context length (optional, for generation models)
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxModelLen() {
        return maxModelLen.asOptional();
    }

    /**
     * Memory request (e.g. "8Gi")
     *
     * @return the value, empty when unset
     */
    public Optional<String> memory() {
        return Optional.ofNullable(memory);
    }

    /**
     * Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")
     *
     * @return the value, never null
     */
    public String modelId() {
        return Utils.required(modelId, "model_id");
    }

    /**
     * The {@code model_type} property.
     *
     * @return the value, never null
     */
    public ModelType modelType() {
        return Utils.required(modelType, "model_type");
    }

    /**
     * The {@code runtime} property.
     *
     * @return the value, never null
     */
    public ModelRuntime runtime() {
        return Utils.required(runtime, "runtime");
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
        CreateModelServingRequest that = (CreateModelServingRequest) o;
        return Objects.equals(cpu, that.cpu)
                && Objects.equals(decision, that.decision)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(gpu, that.gpu)
                && Objects.equals(maxModelLen, that.maxModelLen)
                && Objects.equals(memory, that.memory)
                && Objects.equals(modelId, that.modelId)
                && Objects.equals(modelType, that.modelType)
                && Objects.equals(runtime, that.runtime)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cpu,
                decision,
                displayName,
                gpu,
                maxModelLen,
                memory,
                modelId,
                modelType,
                runtime,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateModelServingRequest{"
                + "cpu="
                + cpu
                + ", decision="
                + decision
                + ", displayName="
                + displayName
                + ", gpu="
                + gpu
                + ", maxModelLen="
                + maxModelLen
                + ", memory="
                + memory
                + ", modelId="
                + modelId
                + ", modelType="
                + modelType
                + ", runtime="
                + runtime
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateModelServingRequest}. */
    public static final class Builder {
        private JsonField<String> cpu = JsonField.missing();
        private JsonField<DecisionServingConfig> decision = JsonField.missing();
        private String displayName;
        private Integer gpu;
        private JsonField<Integer> maxModelLen = JsonField.missing();
        private String memory;
        private String modelId;
        private ModelType modelType;
        private ModelRuntime runtime;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent requests 2 cores. A
         * transcription model on CPU takes its thread count from it.
         *
         * @param cpu the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = JsonField.ofNullable(cpu);
            return this;
        }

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
         * Human-readable display name
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * GPU count
         *
         * @param gpu the value
         * @return this builder
         */
        public Builder gpu(Integer gpu) {
            this.gpu = gpu;
            return this;
        }

        /**
         * Maximum model context length (optional, for generation models)
         *
         * @param maxModelLen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxModelLen(Integer maxModelLen) {
            this.maxModelLen = JsonField.ofNullable(maxModelLen);
            return this;
        }

        /**
         * Memory request (e.g. "8Gi")
         *
         * @param memory the value
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        /**
         * Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")
         *
         * @param modelId the value
         * @return this builder
         */
        public Builder modelId(String modelId) {
            this.modelId = modelId;
            return this;
        }

        /**
         * The {@code model_type} property.
         *
         * @param modelType the value
         * @return this builder
         */
        public Builder modelType(ModelType modelType) {
            this.modelType = modelType;
            return this;
        }

        /**
         * The {@code runtime} property.
         *
         * @param runtime the value
         * @return this builder
         */
        public Builder runtime(ModelRuntime runtime) {
            this.runtime = runtime;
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
         * The {@code CreateModelServingRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateModelServingRequest build() {
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(modelId, "model_id");
            Utils.checkRequired(modelType, "model_type");
            Utils.checkRequired(runtime, "runtime");
            return new CreateModelServingRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateModelServingRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateModelServingRequest fromJson(String json) {
        return Utils.parse(json, CreateModelServingRequest.class);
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
