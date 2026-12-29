// this file is @generated
use super::mcp_certification_state::McpCertificationState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpCertificationView {
    /// Shown to the platform only.
    pub evidence_ref: Option<String>,

    pub name: String,

    pub state: McpCertificationState,

    pub valid_until: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpCertificationView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        state: impl Into<McpCertificationState>,
        valid_until: impl Into<String>,
    ) -> Self {
        Self {
            evidence_ref: None,
            name: name.into(),
            state: state.into(),
            valid_until: valid_until.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpCertificationView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("evidence_ref")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("state")?;
        let field_3 = fields.required("valid_until")?;
        let rest = fields.rest()?;
        Ok(Self {
            evidence_ref: field_0,
            name: field_1,
            state: field_2,
            valid_until: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpCertificationView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "evidence_ref", &self.evidence_ref)?;
        out.put("name", &self.name)?;
        out.put("state", &self.state)?;
        out.put("valid_until", &self.valid_until)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpCertificationView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpCertificationView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
