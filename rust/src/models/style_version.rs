// this file is @generated
use super::{
    contrast_report::ContrastReport, style_logo_view::StyleLogoView, style_values::StyleValues,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleVersion {
    pub note: Option<String>,

    pub published_at: chrono::DateTime<chrono::Utc>,

    pub published_by: uuid::Uuid,

    pub published_by_name: String,

    pub theme_sha256: String,

    pub version: i32,

    pub contrast: ContrastReport,

    pub logo: Option<StyleLogoView>,

    pub ui_version: String,

    pub values: StyleValues,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleVersion {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        published_at: chrono::DateTime<chrono::Utc>,
        published_by: uuid::Uuid,
        published_by_name: impl Into<String>,
        theme_sha256: impl Into<String>,
        version: i32,
        contrast: ContrastReport,
        ui_version: impl Into<String>,
        values: StyleValues,
    ) -> Self {
        Self {
            note: None,
            published_at,
            published_by,
            published_by_name: published_by_name.into(),
            theme_sha256: theme_sha256.into(),
            version,
            contrast,
            logo: None,
            ui_version: ui_version.into(),
            values,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleVersion {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("note")?;
        let field_1 = fields.required("published_at")?;
        let field_2 = fields.required("published_by")?;
        let field_3 = fields.required("published_by_name")?;
        let field_4 = fields.required("theme_sha256")?;
        let field_5 = fields.required("version")?;
        let field_6 = fields.required("contrast")?;
        let field_7 = fields.optional("logo")?;
        let field_8 = fields.required("ui_version")?;
        let field_9 = fields.required("values")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            published_at: field_1,
            published_by: field_2,
            published_by_name: field_3,
            theme_sha256: field_4,
            version: field_5,
            contrast: field_6,
            logo: field_7,
            ui_version: field_8,
            values: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleVersion {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "note", &self.note)?;
        out.put("published_at", &self.published_at)?;
        out.put("published_by", &self.published_by)?;
        out.put("published_by_name", &self.published_by_name)?;
        out.put("theme_sha256", &self.theme_sha256)?;
        out.put("version", &self.version)?;
        out.put("contrast", &self.contrast)?;
        crate::models::codec::put_some(out, "logo", &self.logo)?;
        out.put("ui_version", &self.ui_version)?;
        out.put("values", &self.values)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleVersion {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleVersion {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
