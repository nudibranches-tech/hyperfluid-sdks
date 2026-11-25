// this file is @generated

/// The bot and room a Matrix channel write names. `room` is a room id (`!…`) or an alias
/// (`#…`): an alias is resolved through the bot, and only the id is stored.
#[derive(Clone, Debug, PartialEq)]
pub struct MatrixChannelBody {
    pub bot_id: uuid::Uuid,

    pub room: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixChannelBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bot_id: uuid::Uuid, room: impl Into<String>) -> Self {
        Self {
            bot_id,
            room: room.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatrixChannelBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bot_id")?;
        let field_1 = fields.required("room")?;
        let rest = fields.rest()?;
        Ok(Self {
            bot_id: field_0,
            room: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixChannelBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bot_id", &self.bot_id)?;
        out.put("room", &self.room)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixChannelBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixChannelBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
