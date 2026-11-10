// this file is @generated
use super::atlas_localized_text::AtlasLocalizedText;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasPersona {
    pub id: String,

    pub label: AtlasLocalizedText,

    pub summary: AtlasLocalizedText,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasPersona {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        label: AtlasLocalizedText,
        summary: AtlasLocalizedText,
    ) -> Self {
        Self {
            id: id.into(),
            label,
            summary,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasPersona {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("label")?;
        let field_2 = fields.required("summary")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            label: field_1,
            summary: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasPersona {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("label", &self.label)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasPersona {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasPersona {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
