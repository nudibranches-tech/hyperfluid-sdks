// this file is @generated
use super::{run_stage::RunStage, ygg_run_status::YggRunStatus};

/// One change of a run's status or stage, at its time. A run's stage lasts until the next entry
/// (or until the run ended); an entry with no stage is a wait (`queued`) or the end (`succeeded`,
/// `failed`…).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunStageEntry {
    pub at: chrono::DateTime<chrono::Utc>,

    pub stage: Option<RunStage>,

    pub status: YggRunStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunStageEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: chrono::DateTime<chrono::Utc>, status: impl Into<YggRunStatus>) -> Self {
        Self {
            at,
            stage: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunStageEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.optional("stage")?;
        let field_2 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            stage: field_1,
            status: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunStageEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "stage", &self.stage)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunStageEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunStageEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
