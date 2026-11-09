// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MultipartPartUrl {
    pub part_number: i32,

    pub upload_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MultipartPartUrl {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(part_number: i32, upload_url: impl Into<String>) -> Self {
        Self {
            part_number,
            upload_url: upload_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MultipartPartUrl {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("part_number")?;
        let field_1 = fields.required("upload_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            part_number: field_0,
            upload_url: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MultipartPartUrl {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("part_number", &self.part_number)?;
        out.put("upload_url", &self.upload_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MultipartPartUrl {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MultipartPartUrl {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
