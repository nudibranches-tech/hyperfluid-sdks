// this file is @generated

/// Change only when a pipeline runs: the edit every pipeline accepts.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdatePipelineScheduleRequest {
    /// Cron expression or `"one_off"`, of the same kind as the current one.
    pub schedule: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineScheduleRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schedule: impl Into<String>) -> Self {
        Self {
            schedule: schedule.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdatePipelineScheduleRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("schedule")?;
        let rest = fields.rest()?;
        Ok(Self {
            schedule: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineScheduleRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("schedule", &self.schedule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineScheduleRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineScheduleRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
