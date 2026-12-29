// this file is @generated
use super::{mcp_call_counts::McpCallCounts, mcp_caller::McpCaller};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpCallerUsage {
    pub caller: McpCaller,

    pub counts: McpCallCounts,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpCallerUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(caller: McpCaller, counts: McpCallCounts) -> Self {
        Self {
            caller,
            counts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpCallerUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("caller")?;
        let field_1 = fields.required("counts")?;
        let rest = fields.rest()?;
        Ok(Self {
            caller: field_0,
            counts: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpCallerUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("caller", &self.caller)?;
        out.put("counts", &self.counts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpCallerUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpCallerUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
