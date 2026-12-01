// this file is @generated

/// The finding a new session is handed (`…/red-team/runs/{run_id}/findings/{finding_id}`).
#[derive(Clone, Debug, PartialEq)]
pub struct CodeHandoffInput {
    /// The record (`RedTeamFindingResponse.id`), not its identity.
    pub finding_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeHandoffInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(finding_id: uuid::Uuid, run_id: uuid::Uuid) -> Self {
        Self {
            finding_id,
            run_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeHandoffInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("finding_id")?;
        let field_1 = fields.required("run_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            finding_id: field_0,
            run_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeHandoffInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("finding_id", &self.finding_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeHandoffInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeHandoffInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
