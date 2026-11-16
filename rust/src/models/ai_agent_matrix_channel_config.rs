// this file is @generated
use super::{
    matrix_auto_join_dto::MatrixAutoJoinDto, matrix_preset_dto::MatrixPresetDto,
    matrix_unencrypted_rooms_dto::MatrixUnencryptedRoomsDto,
};

/// The Matrix / Tchap channel. The same document is sent to set the channel and
/// returned when it is read, so a client can round-trip it. An unset option is the
/// gateway's default and is never stored; an empty list does not restrict.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AiAgentMatrixChannelConfig {
    /// Lets a Tchap bot hand decrypted messages to a model outside the cluster.
    pub allow_external_inference: Option<bool>,

    /// Room ids (`!opaque:server.name`) the bot answers in.
    pub allowed_rooms: Option<Vec<String>>,

    /// MXID globs (`*`, `?`) of the people the bot answers.
    pub allowed_users: Option<Vec<String>>,

    pub auto_join: Option<MatrixAutoJoinDto>,

    /// Answer direct messages; needs a non-empty `allowed_users`. Absent: `true`
    /// with an `allowed_users`, else off.
    pub direct_messages: Option<bool>,

    /// Extra MAS hosts, for the gateway's `.well-known` check.
    pub extra_auth_hosts: Option<Vec<String>>,

    /// Client-server API base URL, `https://`. Required with `generic`; refused with
    /// `tchap`, whose homeserver is `https://matrix.<server name>` of the MXID, a
    /// server under `tchap.gouv.fr`.
    pub homeserver_url: Option<String>,

    /// Id of a `plaintext` Passe Partout secret of this organization holding the
    /// bot's password. Required. Used only while the bot has no device.
    pub password_secret_id: Option<uuid::Uuid>,

    pub preset: Option<MatrixPresetDto>,

    /// Id of a `plaintext` secret holding the recovery key Tchap web showed at
    /// account setup. Required. Used only while the bot has no device.
    pub recovery_key_secret_id: Option<uuid::Uuid>,

    pub unencrypted_rooms: Option<MatrixUnencryptedRoomsDto>,

    /// The bot's MXID (`@localpart:server.name`). Required.
    pub user_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMatrixChannelConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allow_external_inference: None,
            allowed_rooms: None,
            allowed_users: None,
            auto_join: None,
            direct_messages: None,
            extra_auth_hosts: None,
            homeserver_url: None,
            password_secret_id: None,
            preset: None,
            recovery_key_secret_id: None,
            unencrypted_rooms: None,
            user_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_external_inference`.
    #[must_use]
    pub fn allow_external_inference(mut self, allow_external_inference: impl Into<bool>) -> Self {
        self.allow_external_inference = Some(allow_external_inference.into());
        self
    }

    /// Sets `allowed_rooms`.
    #[must_use]
    pub fn allowed_rooms(mut self, allowed_rooms: impl Into<Vec<String>>) -> Self {
        self.allowed_rooms = Some(allowed_rooms.into());
        self
    }

    /// Sets `allowed_users`.
    #[must_use]
    pub fn allowed_users(mut self, allowed_users: impl Into<Vec<String>>) -> Self {
        self.allowed_users = Some(allowed_users.into());
        self
    }

    /// Sets `auto_join`.
    #[must_use]
    pub fn auto_join(mut self, auto_join: impl Into<MatrixAutoJoinDto>) -> Self {
        self.auto_join = Some(auto_join.into());
        self
    }

    /// Sets `direct_messages`.
    #[must_use]
    pub fn direct_messages(mut self, direct_messages: impl Into<bool>) -> Self {
        self.direct_messages = Some(direct_messages.into());
        self
    }

    /// Sets `extra_auth_hosts`.
    #[must_use]
    pub fn extra_auth_hosts(mut self, extra_auth_hosts: impl Into<Vec<String>>) -> Self {
        self.extra_auth_hosts = Some(extra_auth_hosts.into());
        self
    }

    /// Sets `homeserver_url`.
    #[must_use]
    pub fn homeserver_url(mut self, homeserver_url: impl Into<String>) -> Self {
        self.homeserver_url = Some(homeserver_url.into());
        self
    }

    /// Sets `password_secret_id`.
    #[must_use]
    pub fn password_secret_id(mut self, password_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.password_secret_id = Some(password_secret_id.into());
        self
    }

    /// Sets `preset`.
    #[must_use]
    pub fn preset(mut self, preset: impl Into<MatrixPresetDto>) -> Self {
        self.preset = Some(preset.into());
        self
    }

    /// Sets `recovery_key_secret_id`.
    #[must_use]
    pub fn recovery_key_secret_id(mut self, recovery_key_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.recovery_key_secret_id = Some(recovery_key_secret_id.into());
        self
    }

    /// Sets `unencrypted_rooms`.
    #[must_use]
    pub fn unencrypted_rooms(
        mut self,
        unencrypted_rooms: impl Into<MatrixUnencryptedRoomsDto>,
    ) -> Self {
        self.unencrypted_rooms = Some(unencrypted_rooms.into());
        self
    }

    /// Sets `user_id`.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<String>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentMatrixChannelConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allow_external_inference")?;
        let field_1 = fields.optional("allowed_rooms")?;
        let field_2 = fields.optional("allowed_users")?;
        let field_3 = fields.optional("auto_join")?;
        let field_4 = fields.optional("direct_messages")?;
        let field_5 = fields.optional("extra_auth_hosts")?;
        let field_6 = fields.optional("homeserver_url")?;
        let field_7 = fields.optional("password_secret_id")?;
        let field_8 = fields.optional("preset")?;
        let field_9 = fields.optional("recovery_key_secret_id")?;
        let field_10 = fields.optional("unencrypted_rooms")?;
        let field_11 = fields.optional("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_external_inference: field_0,
            allowed_rooms: field_1,
            allowed_users: field_2,
            auto_join: field_3,
            direct_messages: field_4,
            extra_auth_hosts: field_5,
            homeserver_url: field_6,
            password_secret_id: field_7,
            preset: field_8,
            recovery_key_secret_id: field_9,
            unencrypted_rooms: field_10,
            user_id: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMatrixChannelConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "allow_external_inference",
            &self.allow_external_inference,
        )?;
        crate::models::codec::put_some(out, "allowed_rooms", &self.allowed_rooms)?;
        crate::models::codec::put_some(out, "allowed_users", &self.allowed_users)?;
        crate::models::codec::put_some(out, "auto_join", &self.auto_join)?;
        crate::models::codec::put_some(out, "direct_messages", &self.direct_messages)?;
        crate::models::codec::put_some(out, "extra_auth_hosts", &self.extra_auth_hosts)?;
        crate::models::codec::put_some(out, "homeserver_url", &self.homeserver_url)?;
        crate::models::codec::put_some(out, "password_secret_id", &self.password_secret_id)?;
        crate::models::codec::put_some(out, "preset", &self.preset)?;
        crate::models::codec::put_some(
            out,
            "recovery_key_secret_id",
            &self.recovery_key_secret_id,
        )?;
        crate::models::codec::put_some(out, "unencrypted_rooms", &self.unencrypted_rooms)?;
        crate::models::codec::put_some(out, "user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMatrixChannelConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMatrixChannelConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
