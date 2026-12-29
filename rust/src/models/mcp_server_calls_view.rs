// this file is @generated
use super::{mcp_server_call::McpServerCall, mcp_usage_freshness::McpUsageFreshness};

/// Recent calls of one server, newest first.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerCallsView {
    pub calls: Vec<McpServerCall>,

    /// Calls made after may be missing.
    pub complete_through: chrono::DateTime<chrono::Utc>,

    pub freshness: McpUsageFreshness,

    /// Give it as `cursor` for the next page. Absent on the last one.
    pub next_cursor: Option<String>,

    /// Calls made before are not listed.
    pub since: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerCallsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        calls: Vec<McpServerCall>,
        complete_through: chrono::DateTime<chrono::Utc>,
        freshness: impl Into<McpUsageFreshness>,
        since: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            calls,
            complete_through,
            freshness: freshness.into(),
            next_cursor: None,
            since,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerCallsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("calls")?;
        let field_1 = fields.required("complete_through")?;
        let field_2 = fields.required("freshness")?;
        let field_3 = fields.optional("next_cursor")?;
        let field_4 = fields.required("since")?;
        let rest = fields.rest()?;
        Ok(Self {
            calls: field_0,
            complete_through: field_1,
            freshness: field_2,
            next_cursor: field_3,
            since: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerCallsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("calls", &self.calls)?;
        out.put("complete_through", &self.complete_through)?;
        out.put("freshness", &self.freshness)?;
        crate::models::codec::put_some(out, "next_cursor", &self.next_cursor)?;
        out.put("since", &self.since)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerCallsView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerCallsView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
