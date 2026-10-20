// this file is @generated
use serde::{Deserialize, Serialize};

/// Audit payload for a console-mediated reveal of a Ceph RGW tenant-owner
/// key. The actor is the enclosing request's `oauth_id`: the caller for an
/// externally-authenticated read, or a fixed system actor for the internal
/// router (see `handlers::secrets::read_secret_value`'s `SYSTEM_REVEAL_ACTOR`).
///
/// Never carries the secret's value, key id or any other secret material —
/// only what identifies which entry was revealed and, when resolvable, which
/// harbor it belongs to.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObjectStorageOwnerKeyRevealedLog {
    /// Parsed from the secret's `harbor-id=<uuid>` tag
    /// (`harbor_binding_reconciler.rs`'s `owner_secret_id_tag`). `None` when
    /// the tag is absent or unparsable — the reveal is still recorded, just
    /// without a harbor attribution, rather than silently skipped.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    /// Secret-Manager id of the revealed entry.
    pub secret_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectStorageOwnerKeyRevealedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(secret_id: uuid::Uuid) -> Self {
        Self {
            harbor_id: None,
            secret_id,
            extra: serde_json::Map::new(),
        }
    }
}
