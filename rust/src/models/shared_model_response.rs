// this file is @generated
use serde::{Deserialize, Serialize};

use super::model_protocol::ModelProtocol;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SharedModelResponse {
    /// Flavor-only: the highest-weight ready target's shared-model name (the
    /// one shown to users as "active").
    #[serde(skip_serializing_if = "Option::is_none")]
    pub active_model: Option<String>,

    /// Flavor-only: the active target's served context window.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub context_tokens: Option<i32>,

    /// CPU resources
    pub cpu: String,

    /// Endpoint URL
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// GPU count — one container's limit, so a per-pod figure. Multiply by
    /// `replicas` for what the model occupies cluster-wide.
    pub gpu: i32,

    /// `"model"` for a raw shared model, `"flavor"` for a platform-owned
    /// `ModelFlavor` binding (ADR-0032). Existing entries carry `kind:
    /// "model"` and `None` for the fields below, so this stays
    /// backward-compatible for callers that don't know about flavors yet.
    pub kind: String,

    /// Autoscaler ceiling (`spec.scaling.maxReplicas`, or a classic
    /// InferenceService's `predictor.maxReplicas`); `null` when the pod count
    /// is fixed.
    #[serde(skip_serializing_if = "Option::is_none")]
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

    #[serde(skip_serializing_if = "Option::is_none")]
    pub protocol: Option<ModelProtocol>,

    /// Pods behind the serving: `1` for the ordinary single-pod serving, `0`
    /// for one scaled to zero, the autoscaler's floor when `max_replicas` is
    /// set. `null` when there is no serving to measure — an externally-hosted
    /// model, or a `kind: "flavor"` row, which names a binding rather than a
    /// deployment.
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub servable: Option<bool>,

    /// Served model name (the OpenAI `model` id)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub served_model_name: Option<String>,

    /// Flavor-only: whether the active target advertises tool calling.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tool_calling: Option<bool>,

    /// Free-text detail for an administrator, when the platform has something
    /// specific to add beyond the code. `null` unless the gateway filled it in.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub unservable_detail: Option<String>,

    /// Stable machine code for why not (`unsupported_protocol` /
    /// `unknown_protocol`), `null` when `servable`. The console translates the
    /// code; the operator branches on it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub unservable_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            endpoint: None,
            gpu,
            kind: kind.into(),
            max_replicas: None,
            memory: memory.into(),
            model_type: model_type.into(),
            name: name.into(),
            phase: phase.into(),
            protocol: None,
            replicas: None,
            runtime: runtime.into(),
            servable: None,
            served_model_name: None,
            tool_calling: None,
            unservable_detail: None,
            unservable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}
