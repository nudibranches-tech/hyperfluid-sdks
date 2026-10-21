// this file is @generated
use serde::{Deserialize, Serialize};

use super::{policy_preset::PolicyPreset, tool_permission::ToolPermission};

/// Update the standing permission policy. Either pass a `preset` (applied as a
/// whole, `tools` ignored) or an explicit per-tool `tools` list. `Custom` is not
/// a valid input preset — send `tools` instead.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdatePermissionPolicyRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub preset: Option<PolicyPreset>,

    /// Explicit per-tool policy. Used when `preset` is absent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tools: Option<Vec<ToolPermission>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePermissionPolicyRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            preset: None,
            tools: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `preset`.
    #[must_use]
    pub fn preset(mut self, preset: impl Into<PolicyPreset>) -> Self {
        self.preset = Some(preset.into());
        self
    }

    /// Sets `tools`.
    #[must_use]
    pub fn tools(mut self, tools: impl Into<Vec<ToolPermission>>) -> Self {
        self.tools = Some(tools.into());
        self
    }
}
