// this file is @generated

/// One `(digest, image_ref)` pair, the minimal image identity a workload row
/// lists.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImageRef {
    pub digest: String,

    pub image_ref: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(digest: impl Into<String>, image_ref: impl Into<String>) -> Self {
        Self {
            digest: digest.into(),
            image_ref: image_ref.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImageRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("digest")?;
        let field_1 = fields.required("image_ref")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            image_ref: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImageRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("digest", &self.digest)?;
        out.put("image_ref", &self.image_ref)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImageRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImageRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
