// this file is @generated

/// One entry of a transcript. The event is the typed payload, so the console
/// renders an agent request and a terminal command differently without the
/// server flattening them into strings first.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationTranscriptEntry {
    /// Keycloak subject of the person who did this.
    pub actor: uuid::Uuid,

    pub event: std::collections::HashMap<String, serde_json::Value>,

    pub id: uuid::Uuid,

    pub recorded_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationTranscriptEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: uuid::Uuid,
        event: std::collections::HashMap<String, serde_json::Value>,
        id: uuid::Uuid,
        recorded_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            actor,
            event,
            id,
            recorded_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationTranscriptEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("event")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("recorded_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            event: field_1,
            id: field_2,
            recorded_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationTranscriptEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("event", &self.event)?;
        out.put("id", &self.id)?;
        out.put("recorded_at", &self.recorded_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationTranscriptEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationTranscriptEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
