// this file is @generated
use super::{
    mcp_server_action::McpServerAction, mcp_server_change_outcome::McpServerChangeOutcome,
};

/// Audit payload for a change of one of the organization's tool servers. Never a credential: only
/// that one was set, and for which address.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerChangedLog {
    pub action: McpServerAction,

    pub attempt_id: uuid::Uuid,

    /// The catalog entry the server uses.
    pub catalog_entry: String,

    /// What changed, field by field.
    pub details: Option<std::collections::HashMap<String, String>>,

    pub outcome: McpServerChangeOutcome,

    /// The server's name, named `resource_id` so the audit-log API's
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<McpServerAction>,
        attempt_id: uuid::Uuid,
        catalog_entry: impl Into<String>,
        outcome: impl Into<McpServerChangeOutcome>,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            attempt_id,
            catalog_entry: catalog_entry.into(),
            details: None,
            outcome: outcome.into(),
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("attempt_id")?;
        let field_2 = fields.required("catalog_entry")?;
        let field_3 = fields.optional("details")?;
        let field_4 = fields.required("outcome")?;
        let field_5 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            attempt_id: field_1,
            catalog_entry: field_2,
            details: field_3,
            outcome: field_4,
            resource_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("attempt_id", &self.attempt_id)?;
        out.put("catalog_entry", &self.catalog_entry)?;
        crate::models::codec::put_some(out, "details", &self.details)?;
        out.put("outcome", &self.outcome)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
