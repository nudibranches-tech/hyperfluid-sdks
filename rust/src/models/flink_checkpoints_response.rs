// this file is @generated
use super::{
    flink_checkpoint_counts_dto::FlinkCheckpointCountsDto, flink_checkpoint_dto::FlinkCheckpointDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkCheckpointsResponse {
    pub counts: FlinkCheckpointCountsDto,

    /// Flink's own history, most recent first, at most 50 entries.
    pub history: Vec<FlinkCheckpointDto>,

    pub latest_completed: Option<FlinkCheckpointDto>,

    pub latest_failed: Option<FlinkCheckpointDto>,

    pub latest_savepoint: Option<FlinkCheckpointDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkCheckpointsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(counts: FlinkCheckpointCountsDto, history: Vec<FlinkCheckpointDto>) -> Self {
        Self {
            counts,
            history,
            latest_completed: None,
            latest_failed: None,
            latest_savepoint: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkCheckpointsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.required("history")?;
        let field_2 = fields.optional("latest_completed")?;
        let field_3 = fields.optional("latest_failed")?;
        let field_4 = fields.optional("latest_savepoint")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            history: field_1,
            latest_completed: field_2,
            latest_failed: field_3,
            latest_savepoint: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkCheckpointsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        out.put("history", &self.history)?;
        crate::models::codec::put_some(out, "latest_completed", &self.latest_completed)?;
        crate::models::codec::put_some(out, "latest_failed", &self.latest_failed)?;
        crate::models::codec::put_some(out, "latest_savepoint", &self.latest_savepoint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkCheckpointsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkCheckpointsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
