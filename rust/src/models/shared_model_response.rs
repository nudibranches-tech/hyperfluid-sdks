// this file is @generated
use super::{
    decision_surface::DecisionSurface, model_protocol::ModelProtocol, reasoning_kind::ReasoningKind,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SharedModelResponse {
    /// Flavor-only: the highest-weight ready target's shared-model name (the
    /// one shown to users as "active").
    pub active_model: Option<String>,

    /// Served context window; a flavor carries its active target's.
    pub context_tokens: Option<i32>,

    /// CPU resources
    pub cpu: String,

    /// Price of one decision in micro-credits, as the gateway bills it: the
    /// serving's own price, else the gateway default for a decision model. A
    /// decision flavor carries its active target's. `null` when no decision
    /// price applies to the row.
    pub decision_price_micro_credits: Option<i64>,

    /// Decision surfaces the serving declares (`systemone`, `chat-logprobs`,
    /// `score`); a decision flavor carries its active target's. Empty for a
    /// model that declares none — a generation model still answers decisions
    /// through `chat-logprobs` without declaring it. `serde(default)` so a
    /// gateway that predates decision models parses as "none declared".
    pub decision_surfaces: Option<Vec<DecisionSurface>>,

    /// The effort that runs when a request names none, one of
    /// `reasoning_efforts`; a flavor carries its active target's. `null` when
    /// the model declares no default. `serde(default)` for a gateway that
    /// predates the field.
    pub default_reasoning_effort: Option<String>,

    /// Endpoint URL
    pub endpoint: Option<String>,

    /// GPU count — one container's limit, so a per-pod figure. Multiply by
    /// `replicas` for what the model occupies cluster-wide.
    pub gpu: i32,

    /// `"model"` for a raw shared model, `"flavor"` for a platform-owned
    /// `ModelFlavor` binding (ADR-0032). Existing entries carry `kind:
    /// "model"` and `None` for the fields below, so this stays
    /// backward-compatible for callers that don't know about flavors yet.
    pub kind: String,

    /// Output limit the serving reports to clients (a flavor carries its
    /// active target's); `null` when unknown. `serde(default)` for a gateway
    /// that predates the field.
    pub max_output_tokens: Option<i32>,

    /// Autoscaler ceiling (`spec.scaling.maxReplicas`, or a classic
    /// InferenceService's `predictor.maxReplicas`); `null` when the pod count
    /// is fixed.
    pub max_replicas: Option<i32>,

    /// Memory resources
    pub memory: String,

    /// Model type (generation, embedding, ocr)
    pub model_type: String,

    /// InferenceService name (or external-model name), or a flavor's public
    /// routing name when `kind == "flavor"`
    pub name: String,

    /// Current phase (Ready, Provisioning, Failed) — or a flavor's phase
    /// (Bound, Degraded, Unbound) when `kind == "flavor"`
    pub phase: String,

    pub protocol: Option<ModelProtocol>,

    /// Quantization label of the served weights (`FP8`, `AWQ`, `Q4_K_M`…); a
    /// flavor carries its active target's. `null` when unknown. `serde(default)`
    /// for a gateway that predates the field.
    pub quantization: Option<String>,

    /// Reasoning efforts the serving declares (a flavor carries its active
    /// target's); empty = no effort menu. `serde(default)` for a gateway that
    /// predates the field.
    pub reasoning_efforts: Option<Vec<String>>,

    pub reasoning_kind: Option<ReasoningKind>,

    /// Pods behind the serving: `1` for the ordinary single-pod serving, `0`
    /// for one scaled to zero, the autoscaler's floor when `max_replicas` is
    /// set. `null` when there is no serving to measure — an externally-hosted
    /// model, or a `kind: "flavor"` row, which names a binding rather than a
    /// deployment.
    pub replicas: Option<i32>,

    /// Inference engine (`vllm`, `sglang`, `tgi`, …), `external` for a model
    /// hosted off-cluster, or `unknown` when the serving's spec names none.
    pub runtime: String,

    /// Whether the platform can actually serve traffic to this model.
    ///
    /// The default is `true`, NOT `serde`'s default for a `bool`. This struct
    /// also parses the gateway's catalog JSON, and during a rollout the
    /// gateway may still be a build that predates the field: defaulting to
    /// `false` there would mark every model unservable at once and empty every
    /// picker in the console. "Assume usable unless told otherwise" is the
    /// only safe direction for a compatibility default.
    ///
    /// This is a read-only response DTO, not a CRD spec — the platform rule
    /// against persisting a default into a `spec` does not apply: nothing here
    /// is ever written back to Kubernetes.
    pub servable: Option<bool>,

    /// Served model name (the OpenAI `model` id)
    pub served_model_name: Option<String>,

    /// Whether the model advertises tool calling; a flavor carries its active
    /// target's.
    pub tool_calling: Option<bool>,

    /// Price of one second of transcribed audio in micro-credits, as the
    /// gateway bills it: the serving's own price, else the gateway default.
    /// `null` on every row that is not a transcription model, and on a
    /// transcription row of a gateway that predates the field. `0` is a price:
    /// it means the model is free, not that none applies.
    pub transcription_price_micro_credits_per_second: Option<i64>,

    /// Free-text detail for an administrator, when the platform has something
    /// specific to add beyond the code. `null` unless the gateway filled it in.
    pub unservable_detail: Option<String>,

    /// Stable machine code for why not (`unsupported_protocol` /
    /// `unknown_protocol`), `null` when `servable`. The console translates the
    /// code; the operator branches on it.
    pub unservable_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SharedModelResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        gpu: i32,
        kind: impl Into<String>,
        memory: impl Into<String>,
        model_type: impl Into<String>,
        name: impl Into<String>,
        phase: impl Into<String>,
        runtime: impl Into<String>,
    ) -> Self {
        Self {
            active_model: None,
            context_tokens: None,
            cpu: cpu.into(),
            decision_price_micro_credits: None,
            decision_surfaces: None,
            default_reasoning_effort: None,
            endpoint: None,
            gpu,
            kind: kind.into(),
            max_output_tokens: None,
            max_replicas: None,
            memory: memory.into(),
            model_type: model_type.into(),
            name: name.into(),
            phase: phase.into(),
            protocol: None,
            quantization: None,
            reasoning_efforts: None,
            reasoning_kind: None,
            replicas: None,
            runtime: runtime.into(),
            servable: None,
            served_model_name: None,
            tool_calling: None,
            transcription_price_micro_credits_per_second: None,
            unservable_detail: None,
            unservable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SharedModelResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("active_model")?;
        let field_1 = fields.optional("context_tokens")?;
        let field_2 = fields.required("cpu")?;
        let field_3 = fields.optional("decision_price_micro_credits")?;
        let field_4 = fields.optional("decision_surfaces")?;
        let field_5 = fields.optional("default_reasoning_effort")?;
        let field_6 = fields.optional("endpoint")?;
        let field_7 = fields.required("gpu")?;
        let field_8 = fields.required("kind")?;
        let field_9 = fields.optional("max_output_tokens")?;
        let field_10 = fields.optional("max_replicas")?;
        let field_11 = fields.required("memory")?;
        let field_12 = fields.required("model_type")?;
        let field_13 = fields.required("name")?;
        let field_14 = fields.required("phase")?;
        let field_15 = fields.optional("protocol")?;
        let field_16 = fields.optional("quantization")?;
        let field_17 = fields.optional("reasoning_efforts")?;
        let field_18 = fields.optional("reasoning_kind")?;
        let field_19 = fields.optional("replicas")?;
        let field_20 = fields.required("runtime")?;
        let field_21 = fields.optional("servable")?;
        let field_22 = fields.optional("served_model_name")?;
        let field_23 = fields.optional("tool_calling")?;
        let field_24 = fields.optional("transcription_price_micro_credits_per_second")?;
        let field_25 = fields.optional("unservable_detail")?;
        let field_26 = fields.optional("unservable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_model: field_0,
            context_tokens: field_1,
            cpu: field_2,
            decision_price_micro_credits: field_3,
            decision_surfaces: field_4,
            default_reasoning_effort: field_5,
            endpoint: field_6,
            gpu: field_7,
            kind: field_8,
            max_output_tokens: field_9,
            max_replicas: field_10,
            memory: field_11,
            model_type: field_12,
            name: field_13,
            phase: field_14,
            protocol: field_15,
            quantization: field_16,
            reasoning_efforts: field_17,
            reasoning_kind: field_18,
            replicas: field_19,
            runtime: field_20,
            servable: field_21,
            served_model_name: field_22,
            tool_calling: field_23,
            transcription_price_micro_credits_per_second: field_24,
            unservable_detail: field_25,
            unservable_reason: field_26,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SharedModelResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "active_model", &self.active_model)?;
        crate::models::codec::put_some(out, "context_tokens", &self.context_tokens)?;
        out.put("cpu", &self.cpu)?;
        crate::models::codec::put_some(
            out,
            "decision_price_micro_credits",
            &self.decision_price_micro_credits,
        )?;
        crate::models::codec::put_some(out, "decision_surfaces", &self.decision_surfaces)?;
        crate::models::codec::put_some(
            out,
            "default_reasoning_effort",
            &self.default_reasoning_effort,
        )?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        out.put("gpu", &self.gpu)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "max_output_tokens", &self.max_output_tokens)?;
        crate::models::codec::put_some(out, "max_replicas", &self.max_replicas)?;
        out.put("memory", &self.memory)?;
        out.put("model_type", &self.model_type)?;
        out.put("name", &self.name)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "protocol", &self.protocol)?;
        crate::models::codec::put_some(out, "quantization", &self.quantization)?;
        crate::models::codec::put_some(out, "reasoning_efforts", &self.reasoning_efforts)?;
        crate::models::codec::put_some(out, "reasoning_kind", &self.reasoning_kind)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        out.put("runtime", &self.runtime)?;
        crate::models::codec::put_some(out, "servable", &self.servable)?;
        crate::models::codec::put_some(out, "served_model_name", &self.served_model_name)?;
        crate::models::codec::put_some(out, "tool_calling", &self.tool_calling)?;
        crate::models::codec::put_some(
            out,
            "transcription_price_micro_credits_per_second",
            &self.transcription_price_micro_credits_per_second,
        )?;
        crate::models::codec::put_some(out, "unservable_detail", &self.unservable_detail)?;
        crate::models::codec::put_some(out, "unservable_reason", &self.unservable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SharedModelResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SharedModelResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
