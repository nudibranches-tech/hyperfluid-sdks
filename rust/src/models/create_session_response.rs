// this file is @generated
use super::session_workspace::SessionWorkspace;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateSessionResponse {
    pub catalog_id: String,

    /// Opencode session id (forwarded verbatim from the upstream response).
    /// Named `id` so the frontend's `AgentSession` shape lines up with both
    /// this create response and the normalized session list.
    pub id: String,

    pub workspace: Option<SessionWorkspace>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSessionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_id: impl Into<String>, id: impl Into<String>) -> Self {
        Self {
            catalog_id: catalog_id.into(),
            id: id.into(),
            workspace: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateSessionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_id")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("workspace")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_id: field_0,
            id: field_1,
            workspace: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSessionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_id", &self.catalog_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "workspace", &self.workspace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSessionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSessionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
