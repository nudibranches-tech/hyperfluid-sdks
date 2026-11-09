// this file is @generated

/// Summary returned by `PipelineCrdPublisher::refresh_pipeline_credentials`.
/// Lists which backing source supplied creds for each S3 connection that was
/// rewritten: always `s0`, the org's S3 gateway.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RefreshCredentialsSummary {
    pub pipeline_id: uuid::Uuid,

    pub refreshed_at: chrono::DateTime<chrono::Utc>,

    /// Backing source per refreshed S3 connection: `"s0"`. Duplicates are kept
    /// so callers can see one entry per connection that was patched.
    pub sources: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RefreshCredentialsSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        pipeline_id: uuid::Uuid,
        refreshed_at: chrono::DateTime<chrono::Utc>,
        sources: Vec<String>,
    ) -> Self {
        Self {
            pipeline_id,
            refreshed_at,
            sources,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RefreshCredentialsSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pipeline_id")?;
        let field_1 = fields.required("refreshed_at")?;
        let field_2 = fields.required("sources")?;
        let rest = fields.rest()?;
        Ok(Self {
            pipeline_id: field_0,
            refreshed_at: field_1,
            sources: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RefreshCredentialsSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("pipeline_id", &self.pipeline_id)?;
        out.put("refreshed_at", &self.refreshed_at)?;
        out.put("sources", &self.sources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RefreshCredentialsSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RefreshCredentialsSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
