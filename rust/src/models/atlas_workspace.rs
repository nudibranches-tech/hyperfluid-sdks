// this file is @generated
use super::atlas_entry::AtlasEntry;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasWorkspace {
    /// Database user id, distinct from the authentication provider's subject.
    pub caller_id: uuid::Uuid,

    pub can_publish: bool,

    pub entries: Vec<AtlasEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasWorkspace {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(caller_id: uuid::Uuid, can_publish: bool, entries: Vec<AtlasEntry>) -> Self {
        Self {
            caller_id,
            can_publish,
            entries,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasWorkspace {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("caller_id")?;
        let field_1 = fields.required("can_publish")?;
        let field_2 = fields.required("entries")?;
        let rest = fields.rest()?;
        Ok(Self {
            caller_id: field_0,
            can_publish: field_1,
            entries: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasWorkspace {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("caller_id", &self.caller_id)?;
        out.put("can_publish", &self.can_publish)?;
        out.put("entries", &self.entries)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasWorkspace {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasWorkspace {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
