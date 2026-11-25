// this file is @generated
use super::{matrix_bot_phase::MatrixBotPhase, matrix_bot_room_dto::MatrixBotRoomDto};

/// What the operator reports about the bot's notifier, read live from its custom resource.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MatrixBotStatusDto {
    /// The Matrix device the bot lives on, once its first login completed.
    pub device_id: Option<String>,

    pub last_event_at: Option<chrono::DateTime<chrono::Utc>>,

    /// What the phase is about; names the action when a re-login is needed.
    pub message: Option<String>,

    pub phase: MatrixBotPhase,

    /// A re-login request is being served.
    pub relogin_pending: bool,

    /// The session ended: `POST …/relogin` makes the bot log in again.
    pub relogin_required: bool,

    /// The rooms the bot's channels name, and where the bot stands in each.
    pub rooms: Vec<MatrixBotRoomDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixBotStatusDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        phase: impl Into<MatrixBotPhase>,
        relogin_pending: bool,
        relogin_required: bool,
        rooms: Vec<MatrixBotRoomDto>,
    ) -> Self {
        Self {
            device_id: None,
            last_event_at: None,
            message: None,
            phase: phase.into(),
            relogin_pending,
            relogin_required,
            rooms,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatrixBotStatusDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("device_id")?;
        let field_1 = fields.optional("last_event_at")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.required("phase")?;
        let field_4 = fields.required("relogin_pending")?;
        let field_5 = fields.required("relogin_required")?;
        let field_6 = fields.required("rooms")?;
        let rest = fields.rest()?;
        Ok(Self {
            device_id: field_0,
            last_event_at: field_1,
            message: field_2,
            phase: field_3,
            relogin_pending: field_4,
            relogin_required: field_5,
            rooms: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixBotStatusDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "device_id", &self.device_id)?;
        crate::models::codec::put_some(out, "last_event_at", &self.last_event_at)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        out.put("relogin_pending", &self.relogin_pending)?;
        out.put("relogin_required", &self.relogin_required)?;
        out.put("rooms", &self.rooms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixBotStatusDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixBotStatusDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
