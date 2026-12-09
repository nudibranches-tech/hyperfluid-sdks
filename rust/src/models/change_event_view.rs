// this file is @generated
use super::event_agent::EventAgent;

/// One step in the activity of a Change. `kind` is the event's word (`created`, `edited`,
/// `run_finished`, `built`, `submitted`, `approved`, `apply_queued`, `applied`, `released`,
/// `pinned`, `signed_off`, `shipped`, `closed`…); the console puts it into words with `data`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChangeEventView {
    pub actor_id: Option<uuid::Uuid>,

    /// `human`, `ai`, `forge` or `system`.
    pub actor_kind: String,

    pub agent: Option<EventAgent>,

    pub at: chrono::DateTime<chrono::Utc>,

    pub data: std::collections::HashMap<String, serde_json::Value>,

    pub kind: String,

    /// The person an AI or a system step acted for.
    pub on_behalf_of: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangeEventView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: impl Into<String>,
        at: chrono::DateTime<chrono::Utc>,
        data: std::collections::HashMap<String, serde_json::Value>,
        kind: impl Into<String>,
    ) -> Self {
        Self {
            actor_id: None,
            actor_kind: actor_kind.into(),
            agent: None,
            at,
            data,
            kind: kind.into(),
            on_behalf_of: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChangeEventView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actor_id")?;
        let field_1 = fields.required("actor_kind")?;
        let field_2 = fields.optional("agent")?;
        let field_3 = fields.required("at")?;
        let field_4 = fields.required("data")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.optional("on_behalf_of")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_id: field_0,
            actor_kind: field_1,
            agent: field_2,
            at: field_3,
            data: field_4,
            kind: field_5,
            on_behalf_of: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChangeEventView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actor_id", &self.actor_id)?;
        out.put("actor_kind", &self.actor_kind)?;
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        out.put("at", &self.at)?;
        out.put("data", &self.data)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "on_behalf_of", &self.on_behalf_of)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChangeEventView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChangeEventView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
