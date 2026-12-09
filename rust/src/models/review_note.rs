// this file is @generated
use super::note_source::NoteSource;

/// What only the AI or a person can say: never a badge.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReviewNote {
    /// Item keys it is about.
    pub about: Vec<String>,

    pub id: String,

    pub source: NoteSource,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReviewNote {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        about: Vec<String>,
        id: impl Into<String>,
        source: impl Into<NoteSource>,
        text: impl Into<String>,
    ) -> Self {
        Self {
            about,
            id: id.into(),
            source: source.into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReviewNote {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("about")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("source")?;
        let field_3 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            about: field_0,
            id: field_1,
            source: field_2,
            text: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReviewNote {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("about", &self.about)?;
        out.put("id", &self.id)?;
        out.put("source", &self.source)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReviewNote {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReviewNote {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
