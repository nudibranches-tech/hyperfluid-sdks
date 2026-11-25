// this file is @generated
use super::{matrix_bot_preset::MatrixBotPreset, matrix_bot_status_dto::MatrixBotStatusDto};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MatrixBotDto {
    pub allow_unencrypted_rooms: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Generic preset only.
    pub homeserver_url: Option<String>,

    pub id: uuid::Uuid,

    pub name: String,

    pub password_secret_id: uuid::Uuid,

    pub preset: MatrixBotPreset,

    pub recovery_key_secret_id: uuid::Uuid,

    pub status: MatrixBotStatusDto,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// The bot's MXID.
    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixBotDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allow_unencrypted_rooms: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        password_secret_id: uuid::Uuid,
        preset: impl Into<MatrixBotPreset>,
        recovery_key_secret_id: uuid::Uuid,
        status: MatrixBotStatusDto,
        updated_at: chrono::DateTime<chrono::Utc>,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            allow_unencrypted_rooms,
            created_at,
            homeserver_url: None,
            id,
            name: name.into(),
            password_secret_id,
            preset: preset.into(),
            recovery_key_secret_id,
            status,
            updated_at,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatrixBotDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow_unencrypted_rooms")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("homeserver_url")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("password_secret_id")?;
        let field_6 = fields.required("preset")?;
        let field_7 = fields.required("recovery_key_secret_id")?;
        let field_8 = fields.required("status")?;
        let field_9 = fields.required("updated_at")?;
        let field_10 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_unencrypted_rooms: field_0,
            created_at: field_1,
            homeserver_url: field_2,
            id: field_3,
            name: field_4,
            password_secret_id: field_5,
            preset: field_6,
            recovery_key_secret_id: field_7,
            status: field_8,
            updated_at: field_9,
            user_id: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixBotDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow_unencrypted_rooms", &self.allow_unencrypted_rooms)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "homeserver_url", &self.homeserver_url)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("password_secret_id", &self.password_secret_id)?;
        out.put("preset", &self.preset)?;
        out.put("recovery_key_secret_id", &self.recovery_key_secret_id)?;
        out.put("status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixBotDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixBotDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
