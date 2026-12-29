// this file is @generated
use super::{mcp_offered_server::McpOfferedServer, mcp_server_summary::McpServerSummary};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServersView {
    pub offered: Vec<McpOfferedServer>,

    pub servers: Vec<McpServerSummary>,

    pub write_tools_allowed: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServersView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        offered: Vec<McpOfferedServer>,
        servers: Vec<McpServerSummary>,
        write_tools_allowed: bool,
    ) -> Self {
        Self {
            offered,
            servers,
            write_tools_allowed,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServersView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("offered")?;
        let field_1 = fields.required("servers")?;
        let field_2 = fields.required("write_tools_allowed")?;
        let rest = fields.rest()?;
        Ok(Self {
            offered: field_0,
            servers: field_1,
            write_tools_allowed: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServersView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("offered", &self.offered)?;
        out.put("servers", &self.servers)?;
        out.put("write_tools_allowed", &self.write_tools_allowed)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServersView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServersView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
