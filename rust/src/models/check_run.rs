// this file is @generated
use super::check_result::CheckResult;

/// The results of one run on Preview, bound to the release it ran against.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CheckRun {
    pub content_hash: String,

    pub ran_at: chrono::DateTime<chrono::Utc>,

    pub ran_by: uuid::Uuid,

    pub release_id: uuid::Uuid,

    pub results: Vec<CheckResult>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        content_hash: impl Into<String>,
        ran_at: chrono::DateTime<chrono::Utc>,
        ran_by: uuid::Uuid,
        release_id: uuid::Uuid,
        results: Vec<CheckResult>,
    ) -> Self {
        Self {
            content_hash: content_hash.into(),
            ran_at,
            ran_by,
            release_id,
            results,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CheckRun {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content_hash")?;
        let field_1 = fields.required("ran_at")?;
        let field_2 = fields.required("ran_by")?;
        let field_3 = fields.required("release_id")?;
        let field_4 = fields.required("results")?;
        let rest = fields.rest()?;
        Ok(Self {
            content_hash: field_0,
            ran_at: field_1,
            ran_by: field_2,
            release_id: field_3,
            results: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CheckRun {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content_hash", &self.content_hash)?;
        out.put("ran_at", &self.ran_at)?;
        out.put("ran_by", &self.ran_by)?;
        out.put("release_id", &self.release_id)?;
        out.put("results", &self.results)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CheckRun {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CheckRun {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
