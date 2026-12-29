// this file is @generated
use super::kafka_payload_encoding::KafkaPayloadEncoding;

/// A key, a value or a header value, decoded.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaPayload {
    pub encoding: KafkaPayloadEncoding,

    /// For `json`, `avro`, `protobuf` and `json_schema`.
    pub json: Option<std::collections::HashMap<String, serde_json::Value>>,

    /// The registry schema id of a registry-framed payload.
    pub schema_id: Option<i32>,

    /// The size of the raw payload.
    pub size_bytes: i32,

    /// For `utf8`, and the base64 text for `base64`.
    pub text: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaPayload {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(encoding: impl Into<KafkaPayloadEncoding>, size_bytes: i32) -> Self {
        Self {
            encoding: encoding.into(),
            json: None,
            schema_id: None,
            size_bytes,
            text: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaPayload {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("encoding")?;
        let field_1 = fields.optional("json")?;
        let field_2 = fields.optional("schema_id")?;
        let field_3 = fields.required("size_bytes")?;
        let field_4 = fields.optional("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            encoding: field_0,
            json: field_1,
            schema_id: field_2,
            size_bytes: field_3,
            text: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaPayload {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("encoding", &self.encoding)?;
        crate::models::codec::put_some(out, "json", &self.json)?;
        crate::models::codec::put_some(out, "schema_id", &self.schema_id)?;
        out.put("size_bytes", &self.size_bytes)?;
        crate::models::codec::put_some(out, "text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaPayload {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaPayload {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
