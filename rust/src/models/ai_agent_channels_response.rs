// this file is @generated
use super::{
    ai_agent_channel_limits_dto::AiAgentChannelLimitsDto,
    ai_agent_discord_channel_view::AiAgentDiscordChannelView,
    ai_agent_matrix_channel_view::AiAgentMatrixChannelView,
    ai_agent_slack_channel_view::AiAgentSlackChannelView,
};

/// Every chat channel of an agent, what every channel route returns.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentChannelsResponse {
    /// The chat channels may drive general `hfctl` (set through `PATCH` on the agent).
    pub allow_platform_tools: bool,

    pub channel_limits: Option<AiAgentChannelLimitsDto>,

    pub discord: AiAgentDiscordChannelView,

    pub matrix: AiAgentMatrixChannelView,

    pub slack: AiAgentSlackChannelView,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentChannelsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allow_platform_tools: bool,
        discord: AiAgentDiscordChannelView,
        matrix: AiAgentMatrixChannelView,
        slack: AiAgentSlackChannelView,
    ) -> Self {
        Self {
            allow_platform_tools,
            channel_limits: None,
            discord,
            matrix,
            slack,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentChannelsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow_platform_tools")?;
        let field_1 = fields.optional("channel_limits")?;
        let field_2 = fields.required("discord")?;
        let field_3 = fields.required("matrix")?;
        let field_4 = fields.required("slack")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_platform_tools: field_0,
            channel_limits: field_1,
            discord: field_2,
            matrix: field_3,
            slack: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentChannelsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow_platform_tools", &self.allow_platform_tools)?;
        crate::models::codec::put_some(out, "channel_limits", &self.channel_limits)?;
        out.put("discord", &self.discord)?;
        out.put("matrix", &self.matrix)?;
        out.put("slack", &self.slack)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentChannelsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentChannelsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
