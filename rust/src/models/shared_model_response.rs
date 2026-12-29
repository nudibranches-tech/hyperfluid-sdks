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
    /// through `chat-logprobs` without declaring it.
    pub decision_surfaces: Option<Vec<DecisionSurface>>,

    /// The effort that runs when a request names none, one of
    /// `reasoning_efforts`; a flavor carries its active target's. `null` when
    /// the model declares no default.
    pub default_reasoning_effort: Option<String>,

    /// Endpoint URL
    pub endpoint: Option<String>,

    /// GPU count — one container's limit, so a per-pod figure. Multiply by
    /// `replicas` for what the model occupies cluster-wide.
    pub gpu: i32,

    /// Input modalities the serving accepts (`text`, `image`, `audio`,
    /// `video`); a flavor carries its active target's. Empty = text only.
    pub input_modalities: Option<Vec<String>>,

    /// `"model"` for a raw shared model, `"flavor"` for a platform-owned
    /// `ModelFlavor` binding. Existing entries carry `kind:
    /// "model"` and absent for the fields below, so this stays
    /// backward-compatible for callers that don't know about flavors yet.
    pub kind: String,

    /// Output limit the serving reports to clients (a flavor carries its
    /// active target's); `null` when unknown.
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
    /// flavor carries its active target's. `null` when unknown.
    pub quantization: Option<String>,

    /// Reasoning efforts the serving declares (a flavor carries its active
    /// target's); empty = no effort menu.
    pub reasoning_efforts: Option<Vec<String>>,

    pub reasoning_kind: Option<ReasoningKind>,

    /// Pods behind the serving: `1` for the ordinary single-pod serving, `0`
    /// for one scaled to zero, the autoscaler's floor when `max_replicas` is
    /// set. `null` when there is no serving to measure — an externally-hosted
    /// model, or a `kind: "flavor"` row, which names a binding rather than a
    /// deployment.
    pub replicas: Option<i32>,

    /// Inference engine (`vllm`, `sglang`, `tgi`, …), `external` for a model
    /// hosted off-cluster, `declared` for a model only declared inference
    /// backends serve (federation on), `flavor` for a flavor row, or `unknown`
    /// when the serving's spec names none.
    pub runtime: String,

    /// Whether the platform can actually serve traffic to this model.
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
    /// code; the platform branches on it.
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
            input_modalities: None,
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
        let field_8 = fields.optional("input_modalities")?;
        let field_9 = fields.required("kind")?;
        let field_10 = fields.optional("max_output_tokens")?;
        let field_11 = fields.optional("max_replicas")?;
        let field_12 = fields.required("memory")?;
        let field_13 = fields.required("model_type")?;
        let field_14 = fields.required("name")?;
        let field_15 = fields.required("phase")?;
        let field_16 = fields.optional("protocol")?;
        let field_17 = fields.optional("quantization")?;
        let field_18 = fields.optional("reasoning_efforts")?;
        let field_19 = fields.optional("reasoning_kind")?;
        let field_20 = fields.optional("replicas")?;
        let field_21 = fields.required("runtime")?;
        let field_22 = fields.optional("servable")?;
        let field_23 = fields.optional("served_model_name")?;
        let field_24 = fields.optional("tool_calling")?;
        let field_25 = fields.optional("transcription_price_micro_credits_per_second")?;
        let field_26 = fields.optional("unservable_detail")?;
        let field_27 = fields.optional("unservable_reason")?;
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
            input_modalities: field_8,
            kind: field_9,
            max_output_tokens: field_10,
            max_replicas: field_11,
            memory: field_12,
            model_type: field_13,
            name: field_14,
            phase: field_15,
            protocol: field_16,
            quantization: field_17,
            reasoning_efforts: field_18,
            reasoning_kind: field_19,
            replicas: field_20,
            runtime: field_21,
            servable: field_22,
            served_model_name: field_23,
            tool_calling: field_24,
            transcription_price_micro_credits_per_second: field_25,
            unservable_detail: field_26,
            unservable_reason: field_27,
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
        crate::models::codec::put_some(out, "input_modalities", &self.input_modalities)?;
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
