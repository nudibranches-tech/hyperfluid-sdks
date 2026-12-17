// this file is @generated

/// One on-demand DAG refresh. `requested_at` is the stamp of the request this
/// verdict answers.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DagsRefreshResponse {
    /// When the run ended (RFC 3339); absent while it runs.
    pub completed_at: Option<String>,

    /// What the run did, or why it failed (a trimmed tail of the error output).
    pub message: Option<String>,

    /// `Running` | `Succeeded` | `Failed`.
    pub phase: String,

    pub requested_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DagsRefreshResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>, requested_at: impl Into<String>) -> Self {
        Self {
            completed_at: None,
            message: None,
            phase: phase.into(),
            requested_at: requested_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DagsRefreshResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("completed_at")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("phase")?;
        let field_3 = fields.required("requested_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed_at: field_0,
            message: field_1,
            phase: field_2,
            requested_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DagsRefreshResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        out.put("requested_at", &self.requested_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DagsRefreshResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DagsRefreshResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
