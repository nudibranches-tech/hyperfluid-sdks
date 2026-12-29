// this file is @generated
use super::kafka_data_plane_audit_log::KafkaDataPlaneAuditLog;

/// A change or a read made through the console's Kafka data plane: records read or
/// produced, an offset reset, a consumer group deleted, a schema registered, a topic
/// adopted. Ids, names and counts only: never a key, a value, a header or a schema text.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventKafkaDataPlaneVariant {
    pub data: KafkaDataPlaneAuditLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventKafkaDataPlaneVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: KafkaDataPlaneAuditLog) -> Self {
        Self {
            data,
            r#type: "kafka_data_plane".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventKafkaDataPlaneVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogEventKafkaDataPlaneVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventKafkaDataPlaneVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventKafkaDataPlaneVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
