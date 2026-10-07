// this file is @generated
use serde::{Deserialize, Serialize};

use super::{policy_preset::PolicyPreset, tool_permission::ToolPermission};

/// The current standing permission policy of a workstation's opencode agent,
/// read from `~/.config/opencode/opencode.json` via opencode's own config API.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PermissionPolicyView {
    /// True when the global policy is the bare string `"allow"` — every tool
    /// runs without a prompt. When true, `tools` is empty.
    pub allow_all: bool,

    pub preset: PolicyPreset,

    /// Per-tool actions for the known tool set, sorted by tool name. Empty when
    /// `allow_all` is true.
    pub tools: Vec<ToolPermission>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionPolicyView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allow_all: bool, preset: PolicyPreset, tools: Vec<ToolPermission>) -> Self {
        Self {
            allow_all,
            preset,
            tools,
            extra: serde_json::Map::new(),
        }
    }
}
