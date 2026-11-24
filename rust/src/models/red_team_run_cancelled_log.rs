// this file is @generated

/// Audit payload for a cancelled Red Team run.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRunCancelledLog {
    pub harbor_id: uuid::Uuid,

    pub repository_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRunCancelledLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(harbor_id: uuid::Uuid, repository_id: uuid::Uuid, run_id: uuid::Uuid) -> Self {
        Self {
            harbor_id,
            repository_id,
            run_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRunCancelledLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.required("repository_id")?;
        let field_2 = fields.required("run_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            repository_id: field_1,
            run_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRunCancelledLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRunCancelledLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRunCancelledLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
