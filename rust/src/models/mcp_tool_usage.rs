// this file is @generated
use super::mcp_call_counts::McpCallCounts;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpToolUsage {
    pub counts: McpCallCounts,

    pub server: Option<String>,

    /// Absent for the calls refused before the tool was found among the approved ones.
    pub tool: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpToolUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(counts: McpCallCounts) -> Self {
        Self {
            counts,
            server: None,
            tool: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpToolUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.optional("server")?;
        let field_2 = fields.optional("tool")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            server: field_1,
            tool: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpToolUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        crate::models::codec::put_some(out, "server", &self.server)?;
        crate::models::codec::put_some(out, "tool", &self.tool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpToolUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpToolUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
