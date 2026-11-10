// this file is @generated
use super::{policy_preset::PolicyPreset, tool_permission::ToolPermission};

/// The current standing permission policy of a workstation's opencode agent,
/// read from `~/.config/opencode/opencode.json` via opencode's own config API.
#[derive(Clone, Debug, PartialEq)]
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
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionPolicyView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allow_all: bool,
        preset: impl Into<PolicyPreset>,
        tools: Vec<ToolPermission>,
    ) -> Self {
        Self {
            allow_all,
            preset: preset.into(),
            tools,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PermissionPolicyView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow_all")?;
        let field_1 = fields.required("preset")?;
        let field_2 = fields.required("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_all: field_0,
            preset: field_1,
            tools: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PermissionPolicyView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow_all", &self.allow_all)?;
        out.put("preset", &self.preset)?;
        out.put("tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PermissionPolicyView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PermissionPolicyView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
