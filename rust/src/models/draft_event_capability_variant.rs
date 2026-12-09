// this file is @generated

/// A capability begins: its section appears.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventCapabilityVariant {
    pub purpose: String,

    pub slug: String,

    pub title: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventCapabilityVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        purpose: impl Into<String>,
        slug: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            purpose: purpose.into(),
            slug: slug.into(),
            title: title.into(),
            r#type: "capability".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventCapabilityVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("purpose")?;
        let field_1 = fields.required("slug")?;
        let field_2 = fields.required("title")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            purpose: field_0,
            slug: field_1,
            title: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventCapabilityVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("purpose", &self.purpose)?;
        out.put("slug", &self.slug)?;
        out.put("title", &self.title)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventCapabilityVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventCapabilityVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
