// this file is @generated
use super::object_storage_owner_key_revealed_log::ObjectStorageOwnerKeyRevealedLog;

/// A console-mediated read returned the raw value of a Ceph RGW
/// tenant-owner key (a Secret-Manager entry named under
/// `services/ceph/<binding>/owner/` or tagged `ceph-harbor-owner-user`, by
/// `harbor_binding_reconciler.rs`'s `publish_owner_credentials_to_console`).
/// The only observability left once that credential leaves Secret Manager —
/// see `handlers::secrets::read_secret_value`. Recorded through the acked
/// emitter: a reveal that cannot be recorded is refused.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    pub data: ObjectStorageOwnerKeyRevealedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ObjectStorageOwnerKeyRevealedLog) -> Self {
        Self {
            data,
            r#type: "object_storage_owner_key_revealed".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventObjectStorageOwnerKeyRevealedVariant {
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

impl crate::models::codec::Encode for AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
