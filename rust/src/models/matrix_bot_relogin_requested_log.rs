// this file is @generated

/// Audit payload for a Matrix re-login request on an organization's alert bot
/// (ADR-0069). The actor is the enclosing request's `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MatrixBotReloginRequestedLog {
    /// The bot's display name.
    pub bot: String,

    pub bot_id: uuid::Uuid,

    /// The secrets the notifier is given again: the bot's password and its
    /// recovery key.
    pub secret_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixBotReloginRequestedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bot: impl Into<String>, bot_id: uuid::Uuid, secret_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            bot: bot.into(),
            bot_id,
            secret_ids,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatrixBotReloginRequestedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bot")?;
        let field_1 = fields.required("bot_id")?;
        let field_2 = fields.required("secret_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            bot: field_0,
            bot_id: field_1,
            secret_ids: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixBotReloginRequestedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bot", &self.bot)?;
        out.put("bot_id", &self.bot_id)?;
        out.put("secret_ids", &self.secret_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixBotReloginRequestedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixBotReloginRequestedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
