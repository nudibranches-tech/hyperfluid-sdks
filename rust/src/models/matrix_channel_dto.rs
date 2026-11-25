// this file is @generated

/// The bot and room of a Matrix channel.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MatrixChannelDto {
    pub bot_id: uuid::Uuid,

    /// The bot's display name, `None` for a bot that no longer exists.
    pub bot_name: Option<String>,

    /// The room id the alerts are posted to.
    pub room_id: String,

    /// The alias the room was named by, when it was, for display.
    pub room_label: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixChannelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bot_id: uuid::Uuid, room_id: impl Into<String>) -> Self {
        Self {
            bot_id,
            bot_name: None,
            room_id: room_id.into(),
            room_label: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatrixChannelDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bot_id")?;
        let field_1 = fields.optional("bot_name")?;
        let field_2 = fields.required("room_id")?;
        let field_3 = fields.optional("room_label")?;
        let rest = fields.rest()?;
        Ok(Self {
            bot_id: field_0,
            bot_name: field_1,
            room_id: field_2,
            room_label: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixChannelDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bot_id", &self.bot_id)?;
        crate::models::codec::put_some(out, "bot_name", &self.bot_name)?;
        out.put("room_id", &self.room_id)?;
        crate::models::codec::put_some(out, "room_label", &self.room_label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixChannelDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixChannelDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
