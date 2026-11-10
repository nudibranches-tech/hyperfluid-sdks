// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SignalBindingsDto {
    pub channel_ids: Vec<uuid::Uuid>,

    pub signal: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignalBindingsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(channel_ids: Vec<uuid::Uuid>, signal: impl Into<String>) -> Self {
        Self {
            channel_ids,
            signal: signal.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignalBindingsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("channel_ids")?;
        let field_1 = fields.required("signal")?;
        let rest = fields.rest()?;
        Ok(Self {
            channel_ids: field_0,
            signal: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignalBindingsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("channel_ids", &self.channel_ids)?;
        out.put("signal", &self.signal)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignalBindingsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignalBindingsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
