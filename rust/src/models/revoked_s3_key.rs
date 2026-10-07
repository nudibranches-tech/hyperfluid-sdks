// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RevokedS3Key {
    /// Keys the published floor cuts along with this one -- every key for the
    /// same principal at a lower epoch. The floor is a minimum, so it cannot
    /// spare them, and reporting them is the only way the caller learns.
    pub also_revoked: Vec<String>,

    pub effective_within_seconds: i32,

    pub id: uuid::Uuid,

    pub revoked_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RevokedS3Key {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        also_revoked: Vec<String>,
        effective_within_seconds: i32,
        id: uuid::Uuid,
        revoked_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            also_revoked,
            effective_within_seconds,
            id,
            revoked_at,
            extra: serde_json::Map::new(),
        }
    }
}
