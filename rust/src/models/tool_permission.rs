// this file is @generated
use super::permission_action::PermissionAction;

/// One tool's standing permission. `tool` is an opencode tool key (e.g. `bash`,
/// `edit`, `read`).
#[derive(Clone, Debug, PartialEq)]
pub struct ToolPermission {
    pub action: PermissionAction,

    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ToolPermission {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<PermissionAction>, tool: impl Into<String>) -> Self {
        Self {
            action: action.into(),
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ToolPermission {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("tool")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            tool: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ToolPermission {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("tool", &self.tool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ToolPermission {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ToolPermission {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
