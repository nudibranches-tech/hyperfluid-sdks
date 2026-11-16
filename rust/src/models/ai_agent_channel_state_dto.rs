// this file is @generated
use super::ai_agent_channel_phase_dto::AiAgentChannelPhaseDto;

/// One channel's state: `configured` is the block present AND its interface
/// listed; the rest is `status.channels.<channel>` as the operator stored it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentChannelStateDto {
    pub configured: bool,

    /// Matrix only: the device the bot lives on.
    pub device_id: Option<String>,

    /// The bot's identity on the network (MXID, `<bot user>@<team>`…), once known.
    pub identity: Option<String>,

    pub last_event_at: Option<chrono::DateTime<chrono::Utc>>,

    pub message: Option<String>,

    pub phase: Option<AiAgentChannelPhaseDto>,

    /// The state below answers the agent's current spec: the operator has
    /// reconciled it, and the channel gateway runs the configuration rendered for
    /// it (or the operator decided this channel's state itself, e.g. refused it).
    /// Until then `phase` may describe the configuration from before the last
    /// write. Wait for this, then read `phase`.
    pub settled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentChannelStateDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(configured: bool, settled: bool) -> Self {
        Self {
            configured,
            device_id: None,
            identity: None,
            last_event_at: None,
            message: None,
            phase: None,
            settled,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentChannelStateDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("configured")?;
        let field_1 = fields.optional("device_id")?;
        let field_2 = fields.optional("identity")?;
        let field_3 = fields.optional("last_event_at")?;
        let field_4 = fields.optional("message")?;
        let field_5 = fields.optional("phase")?;
        let field_6 = fields.required("settled")?;
        let rest = fields.rest()?;
        Ok(Self {
            configured: field_0,
            device_id: field_1,
            identity: field_2,
            last_event_at: field_3,
            message: field_4,
            phase: field_5,
            settled: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentChannelStateDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("configured", &self.configured)?;
        crate::models::codec::put_some(out, "device_id", &self.device_id)?;
        crate::models::codec::put_some(out, "identity", &self.identity)?;
        crate::models::codec::put_some(out, "last_event_at", &self.last_event_at)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("settled", &self.settled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentChannelStateDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentChannelStateDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
