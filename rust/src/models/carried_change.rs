// this file is @generated
use super::change_kind::ChangeKind;

/// A Change a release carries, as its page lists it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CarriedChange {
    pub author_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub kind: ChangeKind,

    pub number: i32,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CarriedChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        author_id: uuid::Uuid,
        id: uuid::Uuid,
        kind: impl Into<ChangeKind>,
        number: i32,
        title: impl Into<String>,
    ) -> Self {
        Self {
            author_id,
            id,
            kind: kind.into(),
            number,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CarriedChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("author_id")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("number")?;
        let field_4 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            author_id: field_0,
            id: field_1,
            kind: field_2,
            number: field_3,
            title: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CarriedChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("author_id", &self.author_id)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("number", &self.number)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CarriedChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CarriedChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
