// this file is @generated
use super::atlas_save_entry::AtlasSaveEntry;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasProcedureRevision {
    pub actor_id: Option<uuid::Uuid>,

    pub content: AtlasSaveEntry,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub revision: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasProcedureRevision {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content: AtlasSaveEntry,
        created_at: chrono::DateTime<chrono::Utc>,
        revision: i64,
    ) -> Self {
        Self {
            actor_id: None,
            content,
            created_at,
            revision,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasProcedureRevision {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actor_id")?;
        let field_1 = fields.required("content")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_id: field_0,
            content: field_1,
            created_at: field_2,
            revision: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasProcedureRevision {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actor_id", &self.actor_id)?;
        out.put("content", &self.content)?;
        out.put("created_at", &self.created_at)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasProcedureRevision {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasProcedureRevision {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
