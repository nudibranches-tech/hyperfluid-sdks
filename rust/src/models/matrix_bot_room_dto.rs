// this file is @generated
use super::matrix_bot_room_state::MatrixBotRoomState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MatrixBotRoomDto {
    pub room_id: String,

    pub state: MatrixBotRoomState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MatrixBotRoomDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(room_id: impl Into<String>, state: impl Into<MatrixBotRoomState>) -> Self {
        Self {
            room_id: room_id.into(),
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MatrixBotRoomDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("room_id")?;
        let field_1 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            room_id: field_0,
            state: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MatrixBotRoomDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("room_id", &self.room_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MatrixBotRoomDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MatrixBotRoomDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
