// this file is @generated
use super::{mcp_call_reason::McpCallReason, mcp_call_state::McpCallState, mcp_caller::McpCaller};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerCall {
    pub at: chrono::DateTime<chrono::Utc>,

    pub call_id: uuid::Uuid,

    pub caller: McpCaller,

    pub duration_ms: Option<i64>,

    pub reason: Option<McpCallReason>,

    /// Identical refusals this line stands for; 1 otherwise.
    pub repeated: i32,

    pub state: McpCallState,

    /// As the caller wrote it: on a refused call it may name no tool that exists.
    pub tool: Option<String>,

    /// HTTP status of the server's answer.
    pub upstream_status: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerCall {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        call_id: uuid::Uuid,
        caller: McpCaller,
        repeated: i32,
        state: impl Into<McpCallState>,
    ) -> Self {
        Self {
            at,
            call_id,
            caller,
            duration_ms: None,
            reason: None,
            repeated,
            state: state.into(),
            tool: None,
            upstream_status: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerCall {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("call_id")?;
        let field_2 = fields.required("caller")?;
        let field_3 = fields.optional("duration_ms")?;
        let field_4 = fields.optional("reason")?;
        let field_5 = fields.required("repeated")?;
        let field_6 = fields.required("state")?;
        let field_7 = fields.optional("tool")?;
        let field_8 = fields.optional("upstream_status")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            call_id: field_1,
            caller: field_2,
            duration_ms: field_3,
            reason: field_4,
            repeated: field_5,
            state: field_6,
            tool: field_7,
            upstream_status: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerCall {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("call_id", &self.call_id)?;
        out.put("caller", &self.caller)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("repeated", &self.repeated)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "tool", &self.tool)?;
        crate::models::codec::put_some(out, "upstream_status", &self.upstream_status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerCall {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerCall {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
