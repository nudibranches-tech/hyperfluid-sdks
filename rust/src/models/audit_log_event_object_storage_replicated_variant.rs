// this file is @generated
use super::object_storage_replicated_log::ObjectStorageReplicatedLog;

/// The Replication Manager read one bucket and copied it to the platform
/// backup target (ADR-0047 D6). Its identity reads every tenant's data, so
/// each run is recorded per bucket, reported by the operator once the run
/// ends; s0 records the reads themselves.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventObjectStorageReplicatedVariant {
    pub data: ObjectStorageReplicatedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventObjectStorageReplicatedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ObjectStorageReplicatedLog) -> Self {
        Self {
            data,
            r#type: "object_storage_replicated".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventObjectStorageReplicatedVariant {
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

impl crate::models::codec::Encode for AuditLogEventObjectStorageReplicatedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventObjectStorageReplicatedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventObjectStorageReplicatedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
