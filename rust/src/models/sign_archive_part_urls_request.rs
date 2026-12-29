// this file is @generated

/// Parts of the caller's open multipart transit upload to sign again.
#[derive(Clone, Debug, PartialEq)]
pub struct SignArchivePartUrlsRequest {
    /// At most 100, each one a part prepare named.
    pub part_numbers: Vec<i32>,

    /// The multipart upload prepare started.
    pub upload_id: String,

    /// The reservation prepare returned.
    pub upload_operation_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignArchivePartUrlsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        part_numbers: Vec<i32>,
        upload_id: impl Into<String>,
        upload_operation_id: uuid::Uuid,
    ) -> Self {
        Self {
            part_numbers,
            upload_id: upload_id.into(),
            upload_operation_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignArchivePartUrlsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("part_numbers")?;
        let field_1 = fields.required("upload_id")?;
        let field_2 = fields.required("upload_operation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            part_numbers: field_0,
            upload_id: field_1,
            upload_operation_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignArchivePartUrlsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("part_numbers", &self.part_numbers)?;
        out.put("upload_id", &self.upload_id)?;
        out.put("upload_operation_id", &self.upload_operation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignArchivePartUrlsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignArchivePartUrlsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
