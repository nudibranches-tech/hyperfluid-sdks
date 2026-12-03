// this file is @generated

/// One size option as an anonymous visitor sees it: no plan information.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PublicSignupSizeOption {
    pub description: String,

    /// Stored on the request as `requested_size`; shown uppercased as a badge.
    pub key: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PublicSignupSizeOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        key: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            description: description.into(),
            key: key.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PublicSignupSizeOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            key: field_1,
            title: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PublicSignupSizeOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("key", &self.key)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PublicSignupSizeOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PublicSignupSizeOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
