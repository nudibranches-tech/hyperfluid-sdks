// this file is @generated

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
#[derive(Clone, Debug, Default, PartialEq)]
pub struct RestoreFromBackup {
    /// ID of the `ManagedPostgreSQLBackup` to restore. Must be `Completed` and
    /// live in the same harbor as the new database. Mutually exclusive with
    /// `source_instance_id`.
    pub backup_id: Option<Option<uuid::Uuid>>,

    /// Stop immediately *before* `target_time` rather than at it. Only
    /// meaningful with `target_time`.
    pub exclusive: Option<Option<bool>>,

    /// ID of the database whose continuous archive to restore from. Must live
    /// in the same harbor as the new database. Mutually exclusive with
    /// `backup_id`.
    pub source_instance_id: Option<Option<uuid::Uuid>>,

    /// Point in time to recover to. Requires `source_instance_id`, and must
    /// fall inside the source's recovery window
    /// (`first_recoverability_point` .. now). When absent, recovery replays to
    /// the latest archived WAL.
    pub target_time: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
        self.backup_id = Some(Some(backup_id.into()));
        self
    }

    /// Sends `backup_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_id(mut self) -> Self {
        self.backup_id = Some(None);
        self
    }

    /// Sets `exclusive`.
    #[must_use]
    pub fn exclusive(mut self, exclusive: impl Into<bool>) -> Self {
        self.exclusive = Some(Some(exclusive.into()));
        self
    }

    /// Sends `exclusive` as `null`, clearing it.
    #[must_use]
    pub fn clear_exclusive(mut self) -> Self {
        self.exclusive = Some(None);
        self
    }

    /// Sets `source_instance_id`.
    #[must_use]
    pub fn source_instance_id(mut self, source_instance_id: impl Into<uuid::Uuid>) -> Self {
        self.source_instance_id = Some(Some(source_instance_id.into()));
        self
    }

    /// Sends `source_instance_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_source_instance_id(mut self) -> Self {
        self.source_instance_id = Some(None);
        self
    }

    /// Sets `target_time`.
    #[must_use]
    pub fn target_time(mut self, target_time: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.target_time = Some(Some(target_time.into()));
        self
    }

    /// Sends `target_time` as `null`, clearing it.
    #[must_use]
    pub fn clear_target_time(mut self) -> Self {
        self.target_time = Some(None);
        self
    }
}

impl crate::models::codec::Decode for RestoreFromBackup {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("backup_id")?;
        let field_1 = fields.nullable("exclusive")?;
        let field_2 = fields.nullable("source_instance_id")?;
        let field_3 = fields.nullable("target_time")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_id: field_0,
            exclusive: field_1,
            source_instance_id: field_2,
            target_time: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RestoreFromBackup {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_id", &self.backup_id)?;
        crate::models::codec::put_some(out, "exclusive", &self.exclusive)?;
        crate::models::codec::put_some(out, "source_instance_id", &self.source_instance_id)?;
        crate::models::codec::put_some(out, "target_time", &self.target_time)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RestoreFromBackup {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RestoreFromBackup {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
