// this file is @generated
use super::{
    ai_agent_channel_state_dto::AiAgentChannelStateDto,
    ai_agent_discord_channel_config::AiAgentDiscordChannelConfig,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentDiscordChannelView {
    pub config: Option<AiAgentDiscordChannelConfig>,

    pub state: AiAgentChannelStateDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentDiscordChannelView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: AiAgentChannelStateDto) -> Self {
        Self {
            config: None,
            state,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentDiscordChannelView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            state: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentDiscordChannelView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentDiscordChannelView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentDiscordChannelView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
