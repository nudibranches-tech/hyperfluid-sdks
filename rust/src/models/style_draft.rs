// this file is @generated
use super::{style_logo_view::StyleLogoView, style_values::StyleValues};

/// The draft: what the editors are working on.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleDraft {
    pub logo: Option<StyleLogoView>,

    pub revision: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub updated_by: uuid::Uuid,

    pub values: StyleValues,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleDraft {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        revision: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
        updated_by: uuid::Uuid,
        values: StyleValues,
    ) -> Self {
        Self {
            logo: None,
            revision,
            updated_at,
            updated_by,
            values,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleDraft {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("logo")?;
        let field_1 = fields.required("revision")?;
        let field_2 = fields.required("updated_at")?;
        let field_3 = fields.required("updated_by")?;
        let field_4 = fields.required("values")?;
        let rest = fields.rest()?;
        Ok(Self {
            logo: field_0,
            revision: field_1,
            updated_at: field_2,
            updated_by: field_3,
            values: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleDraft {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "logo", &self.logo)?;
        out.put("revision", &self.revision)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("updated_by", &self.updated_by)?;
        out.put("values", &self.values)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleDraft {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleDraft {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
