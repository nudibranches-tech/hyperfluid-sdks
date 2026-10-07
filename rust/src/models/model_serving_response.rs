// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    model_config::ModelConfig, model_resources::ModelResources, model_runtime::ModelRuntime,
    model_serving_phase::ModelServingPhase, model_type::ModelType,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelServingResponse {
    pub config: ModelConfig,

    /// Human-readable display name
    pub display_name: String,

    /// `false` when the workload has been stopped (#3712) — still listed,
    /// still deletable, holding no GPU.
    pub enabled: bool,

    /// OpenAI-compatible endpoint
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// The human sentence behind [`Self::phase`]. For an unschedulable pod
    /// this is the SCHEDULER's own message, carried verbatim so the console
    /// can show it without kubectl (#3711).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Model identifier
    pub model_id: String,

    pub model_type: ModelType,

    /// CRD resource name
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<ModelServingPhase>,

    /// Ready replicas
    pub ready_replicas: i32,

    /// Machine-readable reason behind [`Self::phase`] — `Unschedulable`,
    /// `GpuBudgetExceeded`, `NotEntitled`… `None` while nothing is wrong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    pub resources: ModelResources,

    pub runtime: ModelRuntime,

    /// Total desired replicas
    pub total_replicas: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelServingResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: ModelConfig,
        display_name: impl Into<String>,
        enabled: bool,
        model_id: impl Into<String>,
        model_type: ModelType,
        name: impl Into<String>,
        ready_replicas: i32,
        resources: ModelResources,
        runtime: ModelRuntime,
        total_replicas: i32,
    ) -> Self {
        Self {
            config,
            display_name: display_name.into(),
            enabled,
            endpoint: None,
            message: None,
            model_id: model_id.into(),
            model_type,
            name: name.into(),
            phase: None,
            ready_replicas,
            reason: None,
            resources,
            runtime,
            total_replicas,
            extra: serde_json::Map::new(),
        }
    }
}
