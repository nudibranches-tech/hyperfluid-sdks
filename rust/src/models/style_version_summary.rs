// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleVersionSummary {
    pub note: Option<String>,

    pub published_at: chrono::DateTime<chrono::Utc>,

    pub published_by: uuid::Uuid,

    pub published_by_name: String,

    pub theme_sha256: String,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleVersionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        published_at: chrono::DateTime<chrono::Utc>,
        published_by: uuid::Uuid,
        published_by_name: impl Into<String>,
        theme_sha256: impl Into<String>,
        version: i32,
    ) -> Self {
        Self {
            note: None,
            published_at,
            published_by,
            published_by_name: published_by_name.into(),
            theme_sha256: theme_sha256.into(),
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleVersionSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("note")?;
        let field_1 = fields.required("published_at")?;
        let field_2 = fields.required("published_by")?;
        let field_3 = fields.required("published_by_name")?;
        let field_4 = fields.required("theme_sha256")?;
        let field_5 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            published_at: field_1,
            published_by: field_2,
            published_by_name: field_3,
            theme_sha256: field_4,
            version: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleVersionSummary {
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
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleVersionSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleVersionSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
