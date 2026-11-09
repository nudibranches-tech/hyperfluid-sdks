// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchiveDownloadResponse {
    pub expires_in_seconds: i64,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveDownloadResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expires_in_seconds: i64, url: impl Into<String>) -> Self {
        Self {
            expires_in_seconds,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchiveDownloadResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("expires_in_seconds")?;
        let field_1 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            expires_in_seconds: field_0,
            url: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchiveDownloadResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("expires_in_seconds", &self.expires_in_seconds)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchiveDownloadResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchiveDownloadResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
