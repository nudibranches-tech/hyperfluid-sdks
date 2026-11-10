// this file is @generated
use super::{policy_preset::PolicyPreset, tool_permission::ToolPermission};

/// Update the standing permission policy. Either pass a `preset` (applied as a
/// whole, `tools` ignored) or an explicit per-tool `tools` list. `Custom` is not
/// a valid input preset — send `tools` instead.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdatePermissionPolicyRequest {
    pub preset: Option<Option<PolicyPreset>>,

    /// Explicit per-tool policy. Used when `preset` is absent.
    pub tools: Option<Option<Vec<ToolPermission>>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
        self.preset = Some(Some(preset.into()));
        self
    }

    /// Sends `preset` as `null`, clearing it.
    #[must_use]
    pub fn clear_preset(mut self) -> Self {
        self.preset = Some(None);
        self
    }

    /// Sets `tools`.
    #[must_use]
    pub fn tools(mut self, tools: impl Into<Vec<ToolPermission>>) -> Self {
        self.tools = Some(Some(tools.into()));
        self
    }

    /// Sends `tools` as `null`, clearing it.
    #[must_use]
    pub fn clear_tools(mut self) -> Self {
        self.tools = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdatePermissionPolicyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("preset")?;
        let field_1 = fields.nullable("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            preset: field_0,
            tools: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePermissionPolicyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "preset", &self.preset)?;
        crate::models::codec::put_some(out, "tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePermissionPolicyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePermissionPolicyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
