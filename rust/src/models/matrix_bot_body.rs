// this file is @generated
use super::matrix_bot_preset::MatrixBotPreset;

#[derive(Clone, Debug, PartialEq)]
pub struct MatrixBotBody {
    /// Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
    pub allow_unencrypted_rooms: Option<bool>,

    /// Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from
    /// the MXID.
    pub homeserver_url: Option<Option<String>>,

    pub name: String,

    /// Plaintext secret holding the bot account's password.
    pub password_secret_id: uuid::Uuid,

    pub preset: MatrixBotPreset,

    /// Plaintext secret holding the recovery key the account showed at setup.
    pub recovery_key_secret_id: uuid::Uuid,

    /// The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`.
    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixBotBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        password_secret_id: uuid::Uuid,
        preset: impl Into<MatrixBotPreset>,
        recovery_key_secret_id: uuid::Uuid,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            allow_unencrypted_rooms: None,
            homeserver_url: None,
            name: name.into(),
            password_secret_id,
            preset: preset.into(),
            recovery_key_secret_id,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_unencrypted_rooms`.
    #[must_use]
    pub fn allow_unencrypted_rooms(mut self, allow_unencrypted_rooms: impl Into<bool>) -> Self {
        self.allow_unencrypted_rooms = Some(allow_unencrypted_rooms.into());
        self
    }

    /// Sets `homeserver_url`.
    #[must_use]
    pub fn homeserver_url(mut self, homeserver_url: impl Into<String>) -> Self {
        self.homeserver_url = Some(Some(homeserver_url.into()));
        self
    }

    /// Sends `homeserver_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_homeserver_url(mut self) -> Self {
        self.homeserver_url = Some(None);
        self
    }
}

impl crate::models::codec::Decode for MatrixBotBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allow_unencrypted_rooms")?;
        let field_1 = fields.nullable("homeserver_url")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("password_secret_id")?;
        let field_4 = fields.required("preset")?;
        let field_5 = fields.required("recovery_key_secret_id")?;
        let field_6 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_unencrypted_rooms: field_0,
            homeserver_url: field_1,
            name: field_2,
            password_secret_id: field_3,
            preset: field_4,
            recovery_key_secret_id: field_5,
            user_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixBotBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "allow_unencrypted_rooms",
            &self.allow_unencrypted_rooms,
        )?;
        crate::models::codec::put_some(out, "homeserver_url", &self.homeserver_url)?;
        out.put("name", &self.name)?;
        out.put("password_secret_id", &self.password_secret_id)?;
        out.put("preset", &self.preset)?;
        out.put("recovery_key_secret_id", &self.recovery_key_secret_id)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixBotBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixBotBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
