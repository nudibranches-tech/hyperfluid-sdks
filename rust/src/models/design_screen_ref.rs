// this file is @generated

/// A Screen as a row of Change › Design names it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignScreenRef {
    pub feature: Option<String>,

    pub id: String,

    pub key: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignScreenRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, key: impl Into<String>, title: impl Into<String>) -> Self {
        Self {
            feature: None,
            id: id.into(),
            key: key.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignScreenRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("feature")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            feature: field_0,
            id: field_1,
            key: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignScreenRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "feature", &self.feature)?;
        out.put("id", &self.id)?;
        out.put("key", &self.key)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignScreenRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignScreenRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
