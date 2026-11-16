// this file is @generated

/// The Discord channel: an application bot token, no privileged intent.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AiAgentDiscordChannelConfig {
    /// Channel ids the bot answers in; a thread counts when its parent is listed.
    pub allowed_channels: Option<Vec<String>>,

    /// Guild (server) ids, digits. Required and non-empty: the bot leaves every
    /// other server.
    pub allowed_guilds: Option<Vec<String>>,

    /// User ids the bot answers.
    pub allowed_users: Option<Vec<String>>,

    /// Id of a `plaintext` secret holding the bot token. Required.
    pub bot_token_secret_id: Option<uuid::Uuid>,

    /// Answer direct messages; takes effect only with `allowed_users`. Absent: off.
    pub direct_messages: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentDiscordChannelConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowed_channels: None,
            allowed_guilds: None,
            allowed_users: None,
            bot_token_secret_id: None,
            direct_messages: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_channels`.
    #[must_use]
    pub fn allowed_channels(mut self, allowed_channels: impl Into<Vec<String>>) -> Self {
        self.allowed_channels = Some(allowed_channels.into());
        self
    }

    /// Sets `allowed_guilds`.
    #[must_use]
    pub fn allowed_guilds(mut self, allowed_guilds: impl Into<Vec<String>>) -> Self {
        self.allowed_guilds = Some(allowed_guilds.into());
        self
    }

    /// Sets `allowed_users`.
    #[must_use]
    pub fn allowed_users(mut self, allowed_users: impl Into<Vec<String>>) -> Self {
        self.allowed_users = Some(allowed_users.into());
        self
    }

    /// Sets `bot_token_secret_id`.
    #[must_use]
    pub fn bot_token_secret_id(mut self, bot_token_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.bot_token_secret_id = Some(bot_token_secret_id.into());
        self
    }

    /// Sets `direct_messages`.
    #[must_use]
    pub fn direct_messages(mut self, direct_messages: impl Into<bool>) -> Self {
        self.direct_messages = Some(direct_messages.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentDiscordChannelConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowed_channels")?;
        let field_1 = fields.optional("allowed_guilds")?;
        let field_2 = fields.optional("allowed_users")?;
        let field_3 = fields.optional("bot_token_secret_id")?;
        let field_4 = fields.optional("direct_messages")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_channels: field_0,
            allowed_guilds: field_1,
            allowed_users: field_2,
            bot_token_secret_id: field_3,
            direct_messages: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentDiscordChannelConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowed_channels", &self.allowed_channels)?;
        crate::models::codec::put_some(out, "allowed_guilds", &self.allowed_guilds)?;
        crate::models::codec::put_some(out, "allowed_users", &self.allowed_users)?;
        crate::models::codec::put_some(out, "bot_token_secret_id", &self.bot_token_secret_id)?;
        crate::models::codec::put_some(out, "direct_messages", &self.direct_messages)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentDiscordChannelConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentDiscordChannelConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
