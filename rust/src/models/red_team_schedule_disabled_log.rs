// this file is @generated

/// Audit payload for a Red Team schedule the console disabled. The actor is
/// the schedule's owner, the principal who lost the permission.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamScheduleDisabledLog {
    pub harbor_id: uuid::Uuid,

    /// The closed reason recorded on the schedule (`owner_lost_permission`).
    pub reason: String,

    pub repository_id: uuid::Uuid,

    pub schedule_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamScheduleDisabledLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        reason: impl Into<String>,
        repository_id: uuid::Uuid,
        schedule_id: uuid::Uuid,
    ) -> Self {
        Self {
            harbor_id,
            reason: reason.into(),
            repository_id,
            schedule_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamScheduleDisabledLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.required("reason")?;
        let field_2 = fields.required("repository_id")?;
        let field_3 = fields.required("schedule_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            reason: field_1,
            repository_id: field_2,
            schedule_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamScheduleDisabledLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        out.put("reason", &self.reason)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("schedule_id", &self.schedule_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamScheduleDisabledLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamScheduleDisabledLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
