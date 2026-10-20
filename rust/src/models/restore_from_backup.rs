// this file is @generated
use serde::{Deserialize, Serialize};

/// Optional restore descriptor: bootstrap the new database from an existing
/// backup, or from a source database's continuous archive, instead of
/// initializing it empty.
///
/// Exactly one source must be named, because the two answer different
/// questions:
/// - `backup_id` — restore that one backup, as it was taken.
/// - `source_instance_id` — restore that database's continuous archive. This is
///   the route a `target_time` needs: CNPG selects the base backup itself from
///   the target, so naming one alongside would be naming a backup CNPG may not
///   use.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct RestoreFromBackup {
    /// ID of the `ManagedPostgreSQLBackup` to restore. Must be `Completed` and
    /// live in the same harbor as the new database. Mutually exclusive with
    /// `source_instance_id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_id: Option<uuid::Uuid>,

    /// Stop immediately *before* `target_time` rather than at it. Only
    /// meaningful with `target_time`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub exclusive: Option<bool>,

    /// ID of the database whose continuous archive to restore from. Must live
    /// in the same harbor as the new database. Mutually exclusive with
    /// `backup_id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub source_instance_id: Option<uuid::Uuid>,

    /// Point in time to recover to. Requires `source_instance_id`, and must
    /// fall inside the source's recovery window
    /// (`first_recoverability_point` .. now). When absent, recovery replays to
    /// the latest archived WAL.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_time: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RestoreFromBackup {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            backup_id: None,
            exclusive: None,
            source_instance_id: None,
            target_time: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backup_id`.
    #[must_use]
    pub fn backup_id(mut self, backup_id: impl Into<uuid::Uuid>) -> Self {
        self.backup_id = Some(backup_id.into());
        self
    }

    /// Sets `exclusive`.
    #[must_use]
    pub fn exclusive(mut self, exclusive: impl Into<bool>) -> Self {
        self.exclusive = Some(exclusive.into());
        self
    }

    /// Sets `source_instance_id`.
    #[must_use]
    pub fn source_instance_id(mut self, source_instance_id: impl Into<uuid::Uuid>) -> Self {
        self.source_instance_id = Some(source_instance_id.into());
        self
    }

    /// Sets `target_time`.
    #[must_use]
    pub fn target_time(mut self, target_time: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.target_time = Some(target_time.into());
        self
    }
}
