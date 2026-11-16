// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct SetBindingsBody {
    /// Channels that receive this signal. Empty = every enabled channel. An
    /// alert rule that names its own channels ignores these.
    pub channel_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetBindingsBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(channel_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            channel_ids,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetBindingsBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("channel_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            channel_ids: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetBindingsBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("channel_ids", &self.channel_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetBindingsBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetBindingsBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
