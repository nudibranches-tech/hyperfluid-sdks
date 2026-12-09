// this file is @generated
use super::{
    activity_change::ActivityChange, environment_kind::EnvironmentKind, event_agent::EventAgent,
    release_ref::ReleaseRef,
};

/// One row of the Activity.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ActivityEvent {
    /// Absent when nothing recorded who.
    pub actor_id: Option<uuid::Uuid>,

    /// `human`, `ai`, `forge` or `system`.
    pub actor_kind: String,

    pub agent: Option<EventAgent>,

    pub at: chrono::DateTime<chrono::Utc>,

    /// The Changes the release carries, on a release's row: a Change's filter shows how it went
    /// live.
    pub carried: Vec<uuid::Uuid>,

    pub change: Option<ActivityChange>,

    /// What the kind needs to be put into words (a Change's event data as recorded).
    pub data: std::collections::HashMap<String, serde_json::Value>,

    pub environment: Option<EnvironmentKind>,

    pub from_release: Option<ReleaseRef>,

    /// A Change's event kind (`created`, `approved`, `applied`…), or one of the release's:
    /// `release_cut`, `release_built`, `release_failed`, `pinned`, `returned`, `checks_run`,
    /// `signed_off`.
    pub kind: String,

    /// The person an AI or a system step acted for.
    pub on_behalf_of: Option<uuid::Uuid>,

    pub release: Option<ReleaseRef>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActivityEvent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: impl Into<String>,
        at: chrono::DateTime<chrono::Utc>,
        carried: Vec<uuid::Uuid>,
        data: std::collections::HashMap<String, serde_json::Value>,
        kind: impl Into<String>,
    ) -> Self {
        Self {
            actor_id: None,
            actor_kind: actor_kind.into(),
            agent: None,
            at,
            carried,
            change: None,
            data,
            environment: None,
            from_release: None,
            kind: kind.into(),
            on_behalf_of: None,
            release: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ActivityEvent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actor_id")?;
        let field_1 = fields.required("actor_kind")?;
        let field_2 = fields.optional("agent")?;
        let field_3 = fields.required("at")?;
        let field_4 = fields.required("carried")?;
        let field_5 = fields.optional("change")?;
        let field_6 = fields.required("data")?;
        let field_7 = fields.optional("environment")?;
        let field_8 = fields.optional("from_release")?;
        let field_9 = fields.required("kind")?;
        let field_10 = fields.optional("on_behalf_of")?;
        let field_11 = fields.optional("release")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_id: field_0,
            actor_kind: field_1,
            agent: field_2,
            at: field_3,
            carried: field_4,
            change: field_5,
            data: field_6,
            environment: field_7,
            from_release: field_8,
            kind: field_9,
            on_behalf_of: field_10,
            release: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ActivityEvent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actor_id", &self.actor_id)?;
        out.put("actor_kind", &self.actor_kind)?;
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        out.put("at", &self.at)?;
        out.put("carried", &self.carried)?;
        crate::models::codec::put_some(out, "change", &self.change)?;
        out.put("data", &self.data)?;
        crate::models::codec::put_some(out, "environment", &self.environment)?;
        crate::models::codec::put_some(out, "from_release", &self.from_release)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "on_behalf_of", &self.on_behalf_of)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ActivityEvent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ActivityEvent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
