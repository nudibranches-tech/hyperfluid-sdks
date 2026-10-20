// this file is @generated
use serde::{Deserialize, Serialize};

use super::{model_runtime::ModelRuntime, model_type::ModelType};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateModelServingRequest {
    /// Human-readable display name
    pub display_name: String,

    /// GPU count
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gpu: Option<i32>,

    /// Maximum model context length (optional, for generation models)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_model_len: Option<i32>,

    /// Memory request (e.g. "8Gi")
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory: Option<String>,

    /// Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")
    pub model_id: String,

    pub model_type: ModelType,

    pub runtime: ModelRuntime,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateModelServingRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        display_name: impl Into<String>,
        model_id: impl Into<String>,
        model_type: ModelType,
        runtime: ModelRuntime,
    ) -> Self {
        Self {
            display_name: display_name.into(),
            gpu: None,
            max_model_len: None,
            memory: None,
            model_id: model_id.into(),
            model_type,
            runtime,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `gpu`.
    #[must_use]
    pub fn gpu(mut self, gpu: impl Into<i32>) -> Self {
        self.gpu = Some(gpu.into());
        self
    }

    /// Sets `max_model_len`.
    #[must_use]
    pub fn max_model_len(mut self, max_model_len: impl Into<i32>) -> Self {
        self.max_model_len = Some(max_model_len.into());
        self
    }

    /// Sets `memory`.
    #[must_use]
    pub fn memory(mut self, memory: impl Into<String>) -> Self {
        self.memory = Some(memory.into());
        self
    }
}
