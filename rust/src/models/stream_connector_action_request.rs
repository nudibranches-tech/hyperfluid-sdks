// this file is @generated
use super::stream_connector_action_dto::StreamConnectorActionDto;

#[derive(Clone, Debug, PartialEq)]
pub struct StreamConnectorActionRequest {
    pub action: StreamConnectorActionDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StreamConnectorActionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<StreamConnectorActionDto>) -> Self {
        Self {
            action: action.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StreamConnectorActionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StreamConnectorActionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StreamConnectorActionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StreamConnectorActionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
