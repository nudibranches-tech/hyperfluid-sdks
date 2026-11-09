// this file is @generated
use super::multipart_part_url::MultipartPartUrl;

/// `PUT` each `part_size` slice to its part URL, then call
/// complete-multipart with the returned ETags (or abort-multipart).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportUploadMultipartVariant {
    pub part_size: i64,

    pub part_urls: Vec<MultipartPartUrl>,

    pub upload_id: String,

    pub upload_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportUploadMultipartVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        part_size: i64,
        part_urls: Vec<MultipartPartUrl>,
        upload_id: impl Into<String>,
    ) -> Self {
        Self {
            part_size,
            part_urls,
            upload_id: upload_id.into(),
            upload_type: "multipart".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportUploadMultipartVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("part_size")?;
        let field_1 = fields.required("part_urls")?;
        let field_2 = fields.required("upload_id")?;
        let field_3 = fields.required("upload_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            part_size: field_0,
            part_urls: field_1,
            upload_id: field_2,
            upload_type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportUploadMultipartVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("part_size", &self.part_size)?;
        out.put("part_urls", &self.part_urls)?;
        out.put("upload_id", &self.upload_id)?;
        out.put("upload_type", &self.upload_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportUploadMultipartVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportUploadMultipartVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
