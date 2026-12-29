// this file is @generated
use super::{mcp_credential_mode::McpCredentialMode, mcp_credential_state::McpCredentialState};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpServerCredentialView {
    /// Address the stored credential is sent to, for a public server.
    pub entered_for: Option<String>,

    pub mode: McpCredentialMode,

    /// Address one entered now would be sent to.
    pub origin: Option<String>,

    pub state: McpCredentialState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpServerCredentialView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: impl Into<McpCredentialMode>, state: impl Into<McpCredentialState>) -> Self {
        Self {
            entered_for: None,
            mode: mode.into(),
            origin: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpServerCredentialView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("entered_for")?;
        let field_1 = fields.required("mode")?;
        let field_2 = fields.optional("origin")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            entered_for: field_0,
            mode: field_1,
            origin: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpServerCredentialView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "entered_for", &self.entered_for)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "origin", &self.origin)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpServerCredentialView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpServerCredentialView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
