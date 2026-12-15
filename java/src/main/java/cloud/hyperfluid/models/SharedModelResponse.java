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
public final class SharedModelResponse {
    @JsonProperty("active_model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> activeModel = JsonField.missing();

    @JsonProperty("context_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> contextTokens = JsonField.missing();

    @JsonProperty("cpu")
    private String cpu;

    @JsonProperty("decision_price_micro_credits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> decisionPriceMicroCredits = JsonField.missing();

    @JsonProperty("decision_surfaces")
    private List<DecisionSurface> decisionSurfaces;

    @JsonProperty("default_reasoning_effort")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultReasoningEffort = JsonField.missing();

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("gpu")
    private Integer gpu;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("max_output_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxOutputTokens = JsonField.missing();

    @JsonProperty("max_replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxReplicas = JsonField.missing();

    @JsonProperty("memory")
    private String memory;

    @JsonProperty("model_type")
    private String modelType;

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("protocol")
    private ModelProtocol protocol;

    @JsonProperty("quantization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> quantization = JsonField.missing();

    @JsonProperty("reasoning_efforts")
    private List<String> reasoningEfforts;

    @JsonProperty("reasoning_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReasoningKind> reasoningKind = JsonField.missing();

    @JsonProperty("replicas")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicas = JsonField.missing();

    @JsonProperty("runtime")
    private String runtime;

    @JsonProperty("servable")
    private Boolean servable;

    @JsonProperty("served_model_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> servedModelName = JsonField.missing();

    @JsonProperty("tool_calling")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> toolCalling = JsonField.missing();

    @JsonProperty("transcription_price_micro_credits_per_second")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> transcriptionPriceMicroCreditsPerSecond = JsonField.missing();

    @JsonProperty("unservable_detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unservableDetail = JsonField.missing();

    @JsonProperty("unservable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unservableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SharedModelResponse() {}

    private SharedModelResponse(Builder builder) {
        this.activeModel = builder.activeModel;
        this.contextTokens = builder.contextTokens;
        this.cpu = builder.cpu;
        this.decisionPriceMicroCredits = builder.decisionPriceMicroCredits;
        this.decisionSurfaces = Utils.copyList(builder.decisionSurfaces);
        this.defaultReasoningEffort = builder.defaultReasoningEffort;
        this.endpoint = builder.endpoint;
        this.gpu = builder.gpu;
        this.kind = builder.kind;
        this.maxOutputTokens = builder.maxOutputTokens;
        this.maxReplicas = builder.maxReplicas;
        this.memory = builder.memory;
        this.modelType = builder.modelType;
        this.name = builder.name;
        this.phase = builder.phase;
        this.protocol = builder.protocol;
        this.quantization = builder.quantization;
        this.reasoningEfforts = Utils.copyList(builder.reasoningEfforts);
        this.reasoningKind = builder.reasoningKind;
        this.replicas = builder.replicas;
        this.runtime = builder.runtime;
        this.servable = builder.servable;
        this.servedModelName = builder.servedModelName;
        this.toolCalling = builder.toolCalling;
        this.transcriptionPriceMicroCreditsPerSecond =
                builder.transcriptionPriceMicroCreditsPerSecond;
        this.unservableDetail = builder.unservableDetail;
        this.unservableReason = builder.unservableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SharedModelResponse}.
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
        builder.activeModel = activeModel;
        builder.contextTokens = contextTokens;
        builder.cpu = cpu;
        builder.decisionPriceMicroCredits = decisionPriceMicroCredits;
        builder.decisionSurfaces = Utils.mutableList(decisionSurfaces);
        builder.defaultReasoningEffort = defaultReasoningEffort;
        builder.endpoint = endpoint;
        builder.gpu = gpu;
        builder.kind = kind;
        builder.maxOutputTokens = maxOutputTokens;
        builder.maxReplicas = maxReplicas;
        builder.memory = memory;
        builder.modelType = modelType;
        builder.name = name;
        builder.phase = phase;
        builder.protocol = protocol;
        builder.quantization = quantization;
        builder.reasoningEfforts = Utils.mutableList(reasoningEfforts);
        builder.reasoningKind = reasoningKind;
        builder.replicas = replicas;
        builder.runtime = runtime;
        builder.servable = servable;
        builder.servedModelName = servedModelName;
        builder.toolCalling = toolCalling;
        builder.transcriptionPriceMicroCreditsPerSecond = transcriptionPriceMicroCreditsPerSecond;
        builder.unservableDetail = unservableDetail;
        builder.unservableReason = unservableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Flavor-only: the highest-weight ready target's shared-model name (the one shown to users as
     * "active").
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> activeModel() {
        return activeModel.asOptional();
    }

    /**
     * Served context window; a flavor carries its active target's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> contextTokens() {
        return contextTokens.asOptional();
    }

    /**
     * CPU resources
     *
     * @return the value, never null
     */
    public String cpu() {
        return Utils.required(cpu, "cpu");
    }

    /**
     * Price of one decision in micro-credits, as the gateway bills it: the serving's own price,
     * else the gateway default for a decision model. A decision flavor carries its active target's.
     * <code>null</code> when no decision price applies to the row.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> decisionPriceMicroCredits() {
        return decisionPriceMicroCredits.asOptional();
    }

    /**
     * Decision surfaces the serving declares (<code>systemone</code>, <code>chat-logprobs</code>,
     * <code>score</code>); a decision flavor carries its active target's. Empty for a model that
     * declares none — a generation model still answers decisions through <code>chat-logprobs</code>
     * without declaring it. <code>serde(default)</code> so a gateway that predates decision models
     * parses as "none declared".
     *
     * @return the value, empty when unset
     */
    public Optional<List<DecisionSurface>> decisionSurfaces() {
        return Optional.ofNullable(decisionSurfaces);
    }

    /**
     * The effort that runs when a request names none, one of <code>reasoning_efforts</code>; a
     * flavor carries its active target's. <code>null</code> when the model declares no default.
     * <code>serde(default)</code> for a gateway that predates the field.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> defaultReasoningEffort() {
        return defaultReasoningEffort.asOptional();
    }

    /**
     * Endpoint URL
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * GPU count — one container's limit, so a per-pod figure. Multiply by <code>replicas</code> for
     * what the model occupies cluster-wide.
     *
     * @return the value, never null
     */
    public Integer gpu() {
        return Utils.required(gpu, "gpu");
    }

    /**
     * <code>"model"</code> for a raw shared model, <code>"flavor"</code> for a platform-owned
     * <code>ModelFlavor</code> binding (ADR-0032). Existing entries carry <code>kind:
     * "model"</code> and <code>None</code> for the fields below, so this stays backward-compatible
     * for callers that don't know about flavors yet.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Output limit the serving reports to clients (a flavor carries its active target's); <code>
     * null</code> when unknown. <code>serde(default)</code> for a gateway that predates the field.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxOutputTokens() {
        return maxOutputTokens.asOptional();
    }

    /**
     * Autoscaler ceiling (<code>spec.scaling.maxReplicas</code>, or a classic InferenceService's
     * <code>predictor.maxReplicas</code>); <code>null</code> when the pod count is fixed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxReplicas() {
        return maxReplicas.asOptional();
    }

    /**
     * Memory resources
     *
     * @return the value, never null
     */
    public String memory() {
        return Utils.required(memory, "memory");
    }

    /**
     * Model type (generation, embedding, ocr)
     *
     * @return the value, never null
     */
    public String modelType() {
        return Utils.required(modelType, "model_type");
    }

    /**
     * InferenceService name (or external-model name), or a flavor's public routing name when <code>
     * kind == "flavor"</code>
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Current phase (Ready, Provisioning, Failed) — or a flavor's phase (Bound, Degraded, Unbound)
     * when <code>kind == "flavor"</code>
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ModelProtocol> protocol() {
        return Optional.ofNullable(protocol);
    }

    /**
     * Quantization label of the served weights (<code>FP8</code>, <code>AWQ</code>, <code>Q4_K_M
     * </code>…); a flavor carries its active target's. <code>null</code> when unknown. <code>
     * serde(default)</code> for a gateway that predates the field.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> quantization() {
        return quantization.asOptional();
    }

    /**
     * Reasoning efforts the serving declares (a flavor carries its active target's); empty = no
     * effort menu. <code>serde(default)</code> for a gateway that predates the field.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> reasoningEfforts() {
        return Optional.ofNullable(reasoningEfforts);
    }

    /**
     * The {@code reasoning_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReasoningKind> reasoningKind() {
        return reasoningKind.asOptional();
    }

    /**
     * Pods behind the serving: <code>1</code> for the ordinary single-pod serving, <code>0</code>
     * for one scaled to zero, the autoscaler's floor when <code>max_replicas</code> is set. <code>
     * null</code> when there is no serving to measure — an externally-hosted model, or a <code>
     * kind: "flavor"</code> row, which names a binding rather than a deployment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicas() {
        return replicas.asOptional();
    }

    /**
     * Inference engine (<code>vllm</code>, <code>sglang</code>, <code>tgi</code>, …), <code>
     * external</code> for a model hosted off-cluster, or <code>unknown</code> when the serving's
     * spec names none.
     *
     * @return the value, never null
     */
    public String runtime() {
        return Utils.required(runtime, "runtime");
    }

    /**
     * Whether the platform can actually serve traffic to this model.
     *
     * <p>The default is <code>true</code>, NOT <code>serde</code>'s default for a <code>bool</code>
     * . This struct also parses the gateway's catalog JSON, and during a rollout the gateway may
     * still be a build that predates the field: defaulting to <code>false</code> there would mark
     * every model unservable at once and empty every picker in the console. "Assume usable unless
     * told otherwise" is the only safe direction for a compatibility default.
     *
     * <p>This is a read-only response DTO, not a CRD spec — the platform rule against persisting a
     * default into a <code>spec</code> does not apply: nothing here is ever written back to
     * Kubernetes.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> servable() {
        return Optional.ofNullable(servable);
    }

    /**
     * Served model name (the OpenAI <code>model</code> id)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> servedModelName() {
        return servedModelName.asOptional();
    }

    /**
     * Whether the model advertises tool calling; a flavor carries its active target's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> toolCalling() {
        return toolCalling.asOptional();
    }

    /**
     * Price of one second of transcribed audio in micro-credits, as the gateway bills it: the
     * serving's own price, else the gateway default. <code>null</code> on every row that is not a
     * transcription model, and on a transcription row of a gateway that predates the field. <code>0
     * </code> is a price: it means the model is free, not that none applies.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> transcriptionPriceMicroCreditsPerSecond() {
        return transcriptionPriceMicroCreditsPerSecond.asOptional();
    }

    /**
     * Free-text detail for an administrator, when the platform has something specific to add beyond
     * the code. <code>null</code> unless the gateway filled it in.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unservableDetail() {
        return unservableDetail.asOptional();
    }

    /**
     * Stable machine code for why not (<code>unsupported_protocol</code> / <code>unknown_protocol
     * </code>), <code>null</code> when <code>servable</code>. The console translates the code; the
     * operator branches on it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unservableReason() {
        return unservableReason.asOptional();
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
        SharedModelResponse that = (SharedModelResponse) o;
        return Objects.equals(activeModel, that.activeModel)
                && Objects.equals(contextTokens, that.contextTokens)
                && Objects.equals(cpu, that.cpu)
                && Objects.equals(decisionPriceMicroCredits, that.decisionPriceMicroCredits)
                && Objects.equals(decisionSurfaces, that.decisionSurfaces)
                && Objects.equals(defaultReasoningEffort, that.defaultReasoningEffort)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(gpu, that.gpu)
                && Objects.equals(kind, that.kind)
                && Objects.equals(maxOutputTokens, that.maxOutputTokens)
                && Objects.equals(maxReplicas, that.maxReplicas)
                && Objects.equals(memory, that.memory)
                && Objects.equals(modelType, that.modelType)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(quantization, that.quantization)
                && Objects.equals(reasoningEfforts, that.reasoningEfforts)
                && Objects.equals(reasoningKind, that.reasoningKind)
                && Objects.equals(replicas, that.replicas)
                && Objects.equals(runtime, that.runtime)
                && Objects.equals(servable, that.servable)
                && Objects.equals(servedModelName, that.servedModelName)
                && Objects.equals(toolCalling, that.toolCalling)
                && Objects.equals(
                        transcriptionPriceMicroCreditsPerSecond,
                        that.transcriptionPriceMicroCreditsPerSecond)
                && Objects.equals(unservableDetail, that.unservableDetail)
                && Objects.equals(unservableReason, that.unservableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeModel,
                contextTokens,
                cpu,
                decisionPriceMicroCredits,
                decisionSurfaces,
                defaultReasoningEffort,
                endpoint,
                gpu,
                kind,
                maxOutputTokens,
                maxReplicas,
                memory,
                modelType,
                name,
                phase,
                protocol,
                quantization,
                reasoningEfforts,
                reasoningKind,
                replicas,
                runtime,
                servable,
                servedModelName,
                toolCalling,
                transcriptionPriceMicroCreditsPerSecond,
                unservableDetail,
                unservableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SharedModelResponse{"
                + "activeModel="
                + activeModel
                + ", contextTokens="
                + contextTokens
                + ", cpu="
                + cpu
                + ", decisionPriceMicroCredits="
                + decisionPriceMicroCredits
                + ", decisionSurfaces="
                + decisionSurfaces
                + ", defaultReasoningEffort="
                + defaultReasoningEffort
                + ", endpoint="
                + endpoint
                + ", gpu="
                + gpu
                + ", kind="
                + kind
                + ", maxOutputTokens="
                + maxOutputTokens
                + ", maxReplicas="
                + maxReplicas
                + ", memory="
                + memory
                + ", modelType="
                + modelType
                + ", name="
                + name
                + ", phase="
                + phase
                + ", protocol="
                + protocol
                + ", quantization="
                + quantization
                + ", reasoningEfforts="
                + reasoningEfforts
                + ", reasoningKind="
                + reasoningKind
                + ", replicas="
                + replicas
                + ", runtime="
                + runtime
                + ", servable="
                + servable
                + ", servedModelName="
                + servedModelName
                + ", toolCalling="
                + toolCalling
                + ", transcriptionPriceMicroCreditsPerSecond="
                + transcriptionPriceMicroCreditsPerSecond
                + ", unservableDetail="
                + unservableDetail
                + ", unservableReason="
                + unservableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SharedModelResponse}. */
    public static final class Builder {
        private JsonField<String> activeModel = JsonField.missing();
        private JsonField<Integer> contextTokens = JsonField.missing();
        private String cpu;
        private JsonField<Long> decisionPriceMicroCredits = JsonField.missing();
        private List<DecisionSurface> decisionSurfaces;
        private JsonField<String> defaultReasoningEffort = JsonField.missing();
        private JsonField<String> endpoint = JsonField.missing();
        private Integer gpu;
        private String kind;
        private JsonField<Integer> maxOutputTokens = JsonField.missing();
        private JsonField<Integer> maxReplicas = JsonField.missing();
        private String memory;
        private String modelType;
        private String name;
        private String phase;
        private ModelProtocol protocol;
        private JsonField<String> quantization = JsonField.missing();
        private List<String> reasoningEfforts;
        private JsonField<ReasoningKind> reasoningKind = JsonField.missing();
        private JsonField<Integer> replicas = JsonField.missing();
        private String runtime;
        private Boolean servable;
        private JsonField<String> servedModelName = JsonField.missing();
        private JsonField<Boolean> toolCalling = JsonField.missing();
        private JsonField<Long> transcriptionPriceMicroCreditsPerSecond = JsonField.missing();
        private JsonField<String> unservableDetail = JsonField.missing();
        private JsonField<String> unservableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Flavor-only: the highest-weight ready target's shared-model name (the one shown to users
         * as "active").
         *
         * @param activeModel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeModel(String activeModel) {
            this.activeModel = JsonField.ofNullable(activeModel);
            return this;
        }

        /**
         * Served context window; a flavor carries its active target's.
         *
         * @param contextTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contextTokens(Integer contextTokens) {
            this.contextTokens = JsonField.ofNullable(contextTokens);
            return this;
        }

        /**
         * CPU resources
         *
         * @param cpu the value
         * @return this builder
         */
        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * Price of one decision in micro-credits, as the gateway bills it: the serving's own price,
         * else the gateway default for a decision model. A decision flavor carries its active
         * target's. <code>null</code> when no decision price applies to the row.
         *
         * @param decisionPriceMicroCredits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisionPriceMicroCredits(Long decisionPriceMicroCredits) {
            this.decisionPriceMicroCredits = JsonField.ofNullable(decisionPriceMicroCredits);
            return this;
        }

        /**
         * Decision surfaces the serving declares (<code>systemone</code>, <code>chat-logprobs
         * </code>, <code>score</code>); a decision flavor carries its active target's. Empty for a
         * model that declares none — a generation model still answers decisions through <code>
         * chat-logprobs</code> without declaring it. <code>serde(default)</code> so a gateway that
         * predates decision models parses as "none declared".
         *
         * @param decisionSurfaces the value
         * @return this builder
         */
        public Builder decisionSurfaces(List<DecisionSurface> decisionSurfaces) {
            this.decisionSurfaces = Utils.mutableList(decisionSurfaces);
            return this;
        }

        /**
         * Adds an item to {@code decision_surfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDecisionSurfacesItem(DecisionSurface item) {
            if (this.decisionSurfaces == null) {
                this.decisionSurfaces = new ArrayList<>();
            }
            this.decisionSurfaces.add(item);
            return this;
        }

        /**
         * The effort that runs when a request names none, one of <code>reasoning_efforts</code>; a
         * flavor carries its active target's. <code>null</code> when the model declares no default.
         * <code>serde(default)</code> for a gateway that predates the field.
         *
         * @param defaultReasoningEffort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultReasoningEffort(String defaultReasoningEffort) {
            this.defaultReasoningEffort = JsonField.ofNullable(defaultReasoningEffort);
            return this;
        }

        /**
         * Endpoint URL
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * GPU count — one container's limit, so a per-pod figure. Multiply by <code>replicas</code>
         * for what the model occupies cluster-wide.
         *
         * @param gpu the value
         * @return this builder
         */
        public Builder gpu(Integer gpu) {
            this.gpu = gpu;
            return this;
        }

        /**
         * <code>"model"</code> for a raw shared model, <code>"flavor"</code> for a platform-owned
         * <code>ModelFlavor</code> binding (ADR-0032). Existing entries carry <code>kind:
         * "model"</code> and <code>None</code> for the fields below, so this stays
         * backward-compatible for callers that don't know about flavors yet.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Output limit the serving reports to clients (a flavor carries its active target's);
         * <code>null</code> when unknown. <code>serde(default)</code> for a gateway that predates
         * the field.
         *
         * @param maxOutputTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxOutputTokens(Integer maxOutputTokens) {
            this.maxOutputTokens = JsonField.ofNullable(maxOutputTokens);
            return this;
        }

        /**
         * Autoscaler ceiling (<code>spec.scaling.maxReplicas</code>, or a classic
         * InferenceService's <code>predictor.maxReplicas</code>); <code>null</code> when the pod
         * count is fixed.
         *
         * @param maxReplicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxReplicas(Integer maxReplicas) {
            this.maxReplicas = JsonField.ofNullable(maxReplicas);
            return this;
        }

        /**
         * Memory resources
         *
         * @param memory the value
         * @return this builder
         */
        public Builder memory(String memory) {
            this.memory = memory;
            return this;
        }

        /**
         * Model type (generation, embedding, ocr)
         *
         * @param modelType the value
         * @return this builder
         */
        public Builder modelType(String modelType) {
            this.modelType = modelType;
            return this;
        }

        /**
         * InferenceService name (or external-model name), or a flavor's public routing name when
         * <code>kind == "flavor"</code>
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Current phase (Ready, Provisioning, Failed) — or a flavor's phase (Bound, Degraded,
         * Unbound) when <code>kind == "flavor"</code>
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(ModelProtocol protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * Quantization label of the served weights (<code>FP8</code>, <code>AWQ</code>, <code>
         * Q4_K_M</code>…); a flavor carries its active target's. <code>null</code> when unknown.
         * <code>serde(default)</code> for a gateway that predates the field.
         *
         * @param quantization the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quantization(String quantization) {
            this.quantization = JsonField.ofNullable(quantization);
            return this;
        }

        /**
         * Reasoning efforts the serving declares (a flavor carries its active target's); empty = no
         * effort menu. <code>serde(default)</code> for a gateway that predates the field.
         *
         * @param reasoningEfforts the value
         * @return this builder
         */
        public Builder reasoningEfforts(List<String> reasoningEfforts) {
            this.reasoningEfforts = Utils.mutableList(reasoningEfforts);
            return this;
        }

        /**
         * Adds an item to {@code reasoning_efforts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReasoningEffortsItem(String item) {
            if (this.reasoningEfforts == null) {
                this.reasoningEfforts = new ArrayList<>();
            }
            this.reasoningEfforts.add(item);
            return this;
        }

        /**
         * The {@code reasoning_kind} property.
         *
         * @param reasoningKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reasoningKind(ReasoningKind reasoningKind) {
            this.reasoningKind = JsonField.ofNullable(reasoningKind);
            return this;
        }

        /**
         * Pods behind the serving: <code>1</code> for the ordinary single-pod serving, <code>0
         * </code> for one scaled to zero, the autoscaler's floor when <code>max_replicas</code> is
         * set. <code>null</code> when there is no serving to measure — an externally-hosted model,
         * or a <code>kind: "flavor"</code> row, which names a binding rather than a deployment.
         *
         * @param replicas the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicas(Integer replicas) {
            this.replicas = JsonField.ofNullable(replicas);
            return this;
        }

        /**
         * Inference engine (<code>vllm</code>, <code>sglang</code>, <code>tgi</code>, …), <code>
         * external</code> for a model hosted off-cluster, or <code>unknown</code> when the
         * serving's spec names none.
         *
         * @param runtime the value
         * @return this builder
         */
        public Builder runtime(String runtime) {
            this.runtime = runtime;
            return this;
        }

        /**
         * Whether the platform can actually serve traffic to this model.
         *
         * <p>The default is <code>true</code>, NOT <code>serde</code>'s default for a <code>bool
         * </code>. This struct also parses the gateway's catalog JSON, and during a rollout the
         * gateway may still be a build that predates the field: defaulting to <code>false</code>
         * there would mark every model unservable at once and empty every picker in the console.
         * "Assume usable unless told otherwise" is the only safe direction for a compatibility
         * default.
         *
         * <p>This is a read-only response DTO, not a CRD spec — the platform rule against
         * persisting a default into a <code>spec</code> does not apply: nothing here is ever
         * written back to Kubernetes.
         *
         * @param servable the value
         * @return this builder
         */
        public Builder servable(Boolean servable) {
            this.servable = servable;
            return this;
        }

        /**
         * Served model name (the OpenAI <code>model</code> id)
         *
         * @param servedModelName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder servedModelName(String servedModelName) {
            this.servedModelName = JsonField.ofNullable(servedModelName);
            return this;
        }

        /**
         * Whether the model advertises tool calling; a flavor carries its active target's.
         *
         * @param toolCalling the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toolCalling(Boolean toolCalling) {
            this.toolCalling = JsonField.ofNullable(toolCalling);
            return this;
        }

        /**
         * Price of one second of transcribed audio in micro-credits, as the gateway bills it: the
         * serving's own price, else the gateway default. <code>null</code> on every row that is not
         * a transcription model, and on a transcription row of a gateway that predates the field.
         * <code>0</code> is a price: it means the model is free, not that none applies.
         *
         * @param transcriptionPriceMicroCreditsPerSecond the value, null to send an explicit {@code
         *     null}
         * @return this builder
         */
        public Builder transcriptionPriceMicroCreditsPerSecond(
                Long transcriptionPriceMicroCreditsPerSecond) {
            this.transcriptionPriceMicroCreditsPerSecond =
                    JsonField.ofNullable(transcriptionPriceMicroCreditsPerSecond);
            return this;
        }

        /**
         * Free-text detail for an administrator, when the platform has something specific to add
         * beyond the code. <code>null</code> unless the gateway filled it in.
         *
         * @param unservableDetail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unservableDetail(String unservableDetail) {
            this.unservableDetail = JsonField.ofNullable(unservableDetail);
            return this;
        }

        /**
         * Stable machine code for why not (<code>unsupported_protocol</code> / <code>
         * unknown_protocol</code>), <code>null</code> when <code>servable</code>. The console
         * translates the code; the operator branches on it.
         *
         * @param unservableReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unservableReason(String unservableReason) {
            this.unservableReason = JsonField.ofNullable(unservableReason);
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
         * The {@code SharedModelResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SharedModelResponse build() {
            Utils.checkRequired(cpu, "cpu");
            Utils.checkRequired(gpu, "gpu");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(memory, "memory");
            Utils.checkRequired(modelType, "model_type");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(runtime, "runtime");
            return new SharedModelResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SharedModelResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SharedModelResponse fromJson(String json) {
        return Utils.parse(json, SharedModelResponse.class);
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
