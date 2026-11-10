// this file is @generated

/// Information about a completed part, used when finalizing multipart upload
#[derive(Clone, Debug, PartialEq)]
pub struct CompletedPartInfo {
    /// ETag returned by S3 after uploading the part
    pub e_tag: String,

    /// Part number (1-indexed as per S3 API)
    pub part_number: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CompletedPartInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(e_tag: impl Into<String>, part_number: i32) -> Self {
        Self {
            e_tag: e_tag.into(),
            part_number,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CompletedPartInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("e_tag")?;
        let field_1 = fields.required("part_number")?;
        let rest = fields.rest()?;
        Ok(Self {
            e_tag: field_0,
            part_number: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CompletedPartInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("e_tag", &self.e_tag)?;
        out.put("part_number", &self.part_number)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CompletedPartInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CompletedPartInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
