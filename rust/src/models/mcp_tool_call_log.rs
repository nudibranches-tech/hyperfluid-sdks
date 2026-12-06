// this file is @generated
use super::mcp_tool_call_outcome::McpToolCallOutcome;

/// An agent called a tool on the organization's MCP server.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpToolCallLog {
    /// The signed-in user's Keycloak subject.
    pub actor: uuid::Uuid,

    /// The tool's arguments, redacted.
    pub arguments: std::collections::HashMap<String, serde_json::Value>,

    /// The agent's OAuth client (`hf-mcp`, `hf-mcp-hosted`).
    pub client: String,

    /// A short reason when the outcome is not `succeeded`.
    pub detail: Option<String>,

    pub duration_ms: i64,

    pub organization_id: uuid::Uuid,

    pub outcome: McpToolCallOutcome,

    pub request_id: String,

    /// `<organization id>/<tool>`.
    pub resource_id: String,

    /// The HTTP status the operation answered with, when it was reached.
    pub status: Option<i32>,

    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpToolCallLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: uuid::Uuid,
        arguments: std::collections::HashMap<String, serde_json::Value>,
        client: impl Into<String>,
        duration_ms: i64,
        organization_id: uuid::Uuid,
        outcome: impl Into<McpToolCallOutcome>,
        request_id: impl Into<String>,
        resource_id: impl Into<String>,
        tool: impl Into<String>,
    ) -> Self {
        Self {
            actor,
            arguments,
            client: client.into(),
            detail: None,
            duration_ms,
            organization_id,
            outcome: outcome.into(),
            request_id: request_id.into(),
            resource_id: resource_id.into(),
            status: None,
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpToolCallLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("arguments")?;
        let field_2 = fields.required("client")?;
        let field_3 = fields.optional("detail")?;
        let field_4 = fields.required("duration_ms")?;
        let field_5 = fields.required("organization_id")?;
        let field_6 = fields.required("outcome")?;
        let field_7 = fields.required("request_id")?;
        let field_8 = fields.required("resource_id")?;
        let field_9 = fields.optional("status")?;
        let field_10 = fields.required("tool")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            arguments: field_1,
            client: field_2,
            detail: field_3,
            duration_ms: field_4,
            organization_id: field_5,
            outcome: field_6,
            request_id: field_7,
            resource_id: field_8,
            status: field_9,
            tool: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpToolCallLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("arguments", &self.arguments)?;
        out.put("client", &self.client)?;
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("duration_ms", &self.duration_ms)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("outcome", &self.outcome)?;
        out.put("request_id", &self.request_id)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        out.put("tool", &self.tool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpToolCallLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpToolCallLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
