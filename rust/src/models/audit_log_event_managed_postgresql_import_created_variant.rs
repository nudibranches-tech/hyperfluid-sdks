// this file is @generated
use serde::{Deserialize, Serialize};

use super::managed_postgresql_import_created_log::ManagedPostgresqlImportCreatedLog;

/// A principal started loading a staged dump into a managed PostgreSQL
/// instance. Recorded because the import replays arbitrary SQL as the
/// chosen database role, which is a write no other trail attributes to a
/// person.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventManagedPostgresqlImportCreatedVariant {
    pub data: ManagedPostgresqlImportCreatedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventManagedPostgresqlImportCreatedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ManagedPostgresqlImportCreatedLog) -> Self {
        Self {
            data,
            r#type: "managed_postgresql_import_created".into(),
            extra: serde_json::Map::new(),
        }
    }
}
