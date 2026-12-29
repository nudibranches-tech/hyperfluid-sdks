// this file is @generated
use super::mcp_server_state::McpServerState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerSummary {
    pub display_name: String,

    pub entry: String,

    pub missing_certifications: Vec<String>,

    pub name: String,

    pub publisher: Option<String>,

    /// The platform's word for `state`.
    pub reason: String,

    pub state: McpServerState,

    pub tools_approved: i64,

    pub tools_enabled: i64,

    pub write_tools_enabled: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        display_name: impl Into<String>,
        entry: impl Into<String>,
        missing_certifications: Vec<String>,
        name: impl Into<String>,
        reason: impl Into<String>,
        state: impl Into<McpServerState>,
        tools_approved: i64,
        tools_enabled: i64,
        write_tools_enabled: i64,
    ) -> Self {
        Self {
            display_name: display_name.into(),
            entry: entry.into(),
            missing_certifications,
            name: name.into(),
            publisher: None,
            reason: reason.into(),
            state: state.into(),
            tools_approved,
            tools_enabled,
            write_tools_enabled,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("display_name")?;
        let field_1 = fields.required("entry")?;
        let field_2 = fields.required("missing_certifications")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("publisher")?;
        let field_5 = fields.required("reason")?;
        let field_6 = fields.required("state")?;
        let field_7 = fields.required("tools_approved")?;
        let field_8 = fields.required("tools_enabled")?;
        let field_9 = fields.required("write_tools_enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            display_name: field_0,
            entry: field_1,
            missing_certifications: field_2,
            name: field_3,
            publisher: field_4,
            reason: field_5,
            state: field_6,
            tools_approved: field_7,
            tools_enabled: field_8,
            write_tools_enabled: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("display_name", &self.display_name)?;
        out.put("entry", &self.entry)?;
        out.put("missing_certifications", &self.missing_certifications)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "publisher", &self.publisher)?;
        out.put("reason", &self.reason)?;
        out.put("state", &self.state)?;
        out.put("tools_approved", &self.tools_approved)?;
        out.put("tools_enabled", &self.tools_enabled)?;
        out.put("write_tools_enabled", &self.write_tools_enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
