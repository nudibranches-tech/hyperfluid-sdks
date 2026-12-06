// this file is @generated

/// What the last test sent through a channel came to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChannelTestDto {
    pub at: chrono::DateTime<chrono::Utc>,

    /// At least one target accepted the message.
    pub delivered: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelTestDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: chrono::DateTime<chrono::Utc>, delivered: bool) -> Self {
        Self {
            at,
            delivered,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChannelTestDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.required("delivered")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            delivered: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelTestDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        out.put("delivered", &self.delivered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelTestDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelTestDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
