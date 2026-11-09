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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelServingResponse {
    @JsonProperty("config")
    private ModelConfig config;

    @JsonProperty("decision_surfaces")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<DecisionSurface>> decisionSurfaces = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("model_id")
    private String modelId;

    @JsonProperty("model_type")
    private ModelType modelType;

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ModelServingPhase> phase = JsonField.missing();

    @JsonProperty("ready_replicas")
    private Integer readyReplicas;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("resources")
    private ModelResources resources;

    @JsonProperty("runtime")
    private ModelRuntime runtime;

    @JsonProperty("total_replicas")
    private Integer totalReplicas;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelServingResponse() {}

    private ModelServingResponse(Builder builder) {
        this.config = builder.config;
        this.decisionSurfaces = builder.decisionSurfaces.map(Utils::copyList);
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.endpoint = builder.endpoint;
        this.message = builder.message;
        this.modelId = builder.modelId;
        this.modelType = builder.modelType;
        this.name = builder.name;
        this.phase = builder.phase;
        this.readyReplicas = builder.readyReplicas;
        this.reason = builder.reason;
        this.resources = builder.resources;
        this.runtime = builder.runtime;
        this.totalReplicas = builder.totalReplicas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelServingResponse}.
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
        builder.config = config;
        builder.decisionSurfaces = decisionSurfaces.map(Utils::mutableList);
        builder.displayName = displayName;
        builder.enabled = enabled;
        builder.endpoint = endpoint;
        builder.message = message;
        builder.modelId = modelId;
        builder.modelType = modelType;
        builder.name = name;
        builder.phase = phase;
        builder.readyReplicas = readyReplicas;
        builder.reason = reason;
        builder.resources = resources;
        builder.runtime = runtime;
        builder.totalReplicas = totalReplicas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, never null
     */
    public ModelConfig config() {
        return Utils.required(config, "config");
    }

    /**
     * The decision surfaces this serving exposes, as published by the operator (decision servings
     * only; <code>None</code> otherwise).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<DecisionSurface>> decisionSurfaces() {
        return decisionSurfaces.asOptional();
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
     * <code>false</code> when the workload has been stopped (#3712) — still listed, still
     * deletable, holding no GPU.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * OpenAI-compatible endpoint
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * The human sentence behind [<code>Self::phase</code>]. For an unschedulable pod this is the
     * SCHEDULER's own message, carried verbatim so the console can show it without kubectl (#3711).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Model identifier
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
     * CRD resource name
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ModelServingPhase> phase() {
        return phase.asOptional();
    }

    /**
     * Ready replicas
     *
     * @return the value, never null
     */
    public Integer readyReplicas() {
        return Utils.required(readyReplicas, "ready_replicas");
    }

    /**
     * Machine-readable reason behind [<code>Self::phase</code>] — <code>Unschedulable</code>,
     * <code>GpuBudgetExceeded</code>, <code>NotEntitled</code>… <code>None</code> while nothing is
     * wrong.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public ModelResources resources() {
        return Utils.required(resources, "resources");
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
     * Total desired replicas
     *
     * @return the value, never null
     */
    public Integer totalReplicas() {
        return Utils.required(totalReplicas, "total_replicas");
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
        ModelServingResponse that = (ModelServingResponse) o;
        return Objects.equals(config, that.config)
                && Objects.equals(decisionSurfaces, that.decisionSurfaces)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(message, that.message)
                && Objects.equals(modelId, that.modelId)
                && Objects.equals(modelType, that.modelType)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(readyReplicas, that.readyReplicas)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resources, that.resources)
                && Objects.equals(runtime, that.runtime)
                && Objects.equals(totalReplicas, that.totalReplicas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                decisionSurfaces,
                displayName,
                enabled,
                endpoint,
                message,
                modelId,
                modelType,
                name,
                phase,
                readyReplicas,
                reason,
                resources,
                runtime,
                totalReplicas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelServingResponse{"
                + "config="
                + config
                + ", decisionSurfaces="
                + decisionSurfaces
                + ", displayName="
                + displayName
                + ", enabled="
                + enabled
                + ", endpoint="
                + endpoint
                + ", message="
                + message
                + ", modelId="
                + modelId
                + ", modelType="
                + modelType
                + ", name="
                + name
                + ", phase="
                + phase
                + ", readyReplicas="
                + readyReplicas
                + ", reason="
                + reason
                + ", resources="
                + resources
                + ", runtime="
                + runtime
                + ", totalReplicas="
                + totalReplicas
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelServingResponse}. */
    public static final class Builder {
        private ModelConfig config;
        private JsonField<List<DecisionSurface>> decisionSurfaces = JsonField.missing();
        private String displayName;
        private Boolean enabled;
        private JsonField<String> endpoint = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String modelId;
        private ModelType modelType;
        private String name;
        private JsonField<ModelServingPhase> phase = JsonField.missing();
        private Integer readyReplicas;
        private JsonField<String> reason = JsonField.missing();
        private ModelResources resources;
        private ModelRuntime runtime;
        private Integer totalReplicas;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(ModelConfig config) {
            this.config = config;
            return this;
        }

        /**
         * The decision surfaces this serving exposes, as published by the operator (decision
         * servings only; <code>None</code> otherwise).
         *
         * @param decisionSurfaces the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisionSurfaces(List<DecisionSurface> decisionSurfaces) {
            this.decisionSurfaces = JsonField.ofNullable(Utils.mutableList(decisionSurfaces));
            return this;
        }

        /**
         * Adds an item to {@code decision_surfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDecisionSurfacesItem(DecisionSurface item) {
            List<DecisionSurface> items = this.decisionSurfaces.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.decisionSurfaces = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * <code>false</code> when the workload has been stopped (#3712) — still listed, still
         * deletable, holding no GPU.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * OpenAI-compatible endpoint
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * The human sentence behind [<code>Self::phase</code>]. For an unschedulable pod this is
         * the SCHEDULER's own message, carried verbatim so the console can show it without kubectl
         * (#3711).
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Model identifier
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
         * CRD resource name
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(ModelServingPhase phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * Ready replicas
         *
         * @param readyReplicas the value
         * @return this builder
         */
        public Builder readyReplicas(Integer readyReplicas) {
            this.readyReplicas = readyReplicas;
            return this;
        }

        /**
         * Machine-readable reason behind [<code>Self::phase</code>] — <code>Unschedulable</code>,
         * <code>GpuBudgetExceeded</code>, <code>NotEntitled</code>… <code>None</code> while nothing
         * is wrong.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(ModelResources resources) {
            this.resources = resources;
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
         * Total desired replicas
         *
         * @param totalReplicas the value
         * @return this builder
         */
        public Builder totalReplicas(Integer totalReplicas) {
            this.totalReplicas = totalReplicas;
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
         * The {@code ModelServingResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelServingResponse build() {
            Utils.checkRequired(config, "config");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(modelId, "model_id");
            Utils.checkRequired(modelType, "model_type");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(readyReplicas, "ready_replicas");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(runtime, "runtime");
            Utils.checkRequired(totalReplicas, "total_replicas");
            return new ModelServingResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelServingResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelServingResponse fromJson(String json) {
        return Utils.parse(json, ModelServingResponse.class);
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
