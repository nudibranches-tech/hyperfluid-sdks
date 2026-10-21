// this file is @generated
use serde::{Deserialize, Serialize};

use super::sql_copilot_repair_context::SqlCopilotRepairContext;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SqlCopilotRequest {
    /// Data Dock whose schema grounds the generation.
    pub data_dock_id: uuid::Uuid,

    /// Model override; defaults to the platform's generation model.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// The user's natural-language ask ("insert a daily rollup of order
    /// totals into a new table"). May be empty when `repair` drives the
    /// request.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prompt: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub repair: Option<SqlCopilotRepairContext>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SqlCopilotRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid) -> Self {
        Self {
            data_dock_id,
            model: None,
            prompt: None,
            repair: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }

    /// Sets `prompt`.
    #[must_use]
    pub fn prompt(mut self, prompt: impl Into<String>) -> Self {
        self.prompt = Some(prompt.into());
        self
    }

    /// Sets `repair`.
    #[must_use]
    pub fn repair(mut self, repair: impl Into<SqlCopilotRepairContext>) -> Self {
        self.repair = Some(repair.into());
        self
    }
}
