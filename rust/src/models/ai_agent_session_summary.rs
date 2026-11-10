// this file is @generated

/// One chat conversation in the list.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentSessionSummary {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// Always `web` on this endpoint — carried through from the agent rather than
    /// stripped, so a client can assert it.
    pub interface: String,

    pub last_activity_at: chrono::DateTime<chrono::Utc>,

    /// The opening question, or the mail subject for a thread. Absent for a
    /// conversation that has not been titled yet.
    pub title: Option<String>,

    /// Messages stored, counting both sides.
    pub turns: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        interface: impl Into<String>,
        last_activity_at: chrono::DateTime<chrono::Utc>,
        turns: i64,
    ) -> Self {
        Self {
            created_at,
            id,
            interface: interface.into(),
            last_activity_at,
            title: None,
            turns,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentSessionSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("interface")?;
        let field_3 = fields.required("last_activity_at")?;
        let field_4 = fields.optional("title")?;
        let field_5 = fields.required("turns")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            id: field_1,
            interface: field_2,
            last_activity_at: field_3,
            title: field_4,
            turns: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentSessionSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("id", &self.id)?;
        out.put("interface", &self.interface)?;
        out.put("last_activity_at", &self.last_activity_at)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        out.put("turns", &self.turns)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentSessionSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentSessionSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
