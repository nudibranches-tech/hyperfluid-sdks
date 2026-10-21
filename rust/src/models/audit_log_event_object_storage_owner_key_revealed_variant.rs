// this file is @generated
use serde::{Deserialize, Serialize};

use super::object_storage_owner_key_revealed_log::ObjectStorageOwnerKeyRevealedLog;

/// A console-mediated read returned the raw value of a Ceph RGW
/// tenant-owner key (a Secret-Manager entry named under
/// `services/ceph/<binding>/owner/` or tagged `ceph-harbor-owner-user`, by
/// `harbor_binding_reconciler.rs`'s `publish_owner_credentials_to_console`).
/// The only observability left once that credential leaves Secret Manager —
/// see `handlers::secrets::read_secret_value`. Recorded through the acked
/// emitter: a reveal that cannot be recorded is refused.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    pub data: ObjectStorageOwnerKeyRevealedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
