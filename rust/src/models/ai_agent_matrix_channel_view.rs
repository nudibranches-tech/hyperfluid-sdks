// this file is @generated
use super::{
    ai_agent_channel_state_dto::AiAgentChannelStateDto,
    ai_agent_matrix_channel_config::AiAgentMatrixChannelConfig,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentMatrixChannelView {
    pub config: Option<AiAgentMatrixChannelConfig>,

    /// A re-login was requested and the bot has not reconnected since.
    pub relogin_pending: bool,

    /// The bot's session ended after its first device and logging in again needs
    /// a request: `POST …/channels/matrix/relogin`.
    pub relogin_required: bool,

    pub state: AiAgentChannelStateDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMatrixChannelView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        relogin_pending: bool,
        relogin_required: bool,
        state: AiAgentChannelStateDto,
    ) -> Self {
        Self {
            config: None,
            relogin_pending,
            relogin_required,
            state,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentMatrixChannelView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.required("relogin_pending")?;
        let field_2 = fields.required("relogin_required")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            relogin_pending: field_1,
            relogin_required: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMatrixChannelView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        out.put("relogin_pending", &self.relogin_pending)?;
        out.put("relogin_required", &self.relogin_required)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMatrixChannelView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMatrixChannelView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
