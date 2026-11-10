// this file is @generated
use super::image_source_error::ImageSourceError;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestGitCredentialResponse {
    pub error: Option<ImageSourceError>,

    pub ok: bool,

    /// Repositories the token can read.
    pub repository_count: Option<i64>,

    /// More repositories exist than were counted.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestGitCredentialResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool, truncated: bool) -> Self {
        Self {
            error: None,
            ok,
            repository_count: None,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestGitCredentialResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("error")?;
        let field_1 = fields.required("ok")?;
        let field_2 = fields.optional("repository_count")?;
        let field_3 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            ok: field_1,
            repository_count: field_2,
            truncated: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestGitCredentialResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("ok", &self.ok)?;
        crate::models::codec::put_some(out, "repository_count", &self.repository_count)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestGitCredentialResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestGitCredentialResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
