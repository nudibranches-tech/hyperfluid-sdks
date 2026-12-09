// this file is @generated

/// A model the organization's AI gateway offers this product.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OfferedModelView {
    pub id: String,

    pub platform_hosted: bool,

    /// `chat`, `embeddings`, `ocr`, `vision`.
    pub purposes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OfferedModelView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, platform_hosted: bool, purposes: Vec<String>) -> Self {
        Self {
            id: id.into(),
            platform_hosted,
            purposes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OfferedModelView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("platform_hosted")?;
        let field_2 = fields.required("purposes")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            platform_hosted: field_1,
            purposes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OfferedModelView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("platform_hosted", &self.platform_hosted)?;
        out.put("purposes", &self.purposes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OfferedModelView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OfferedModelView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
