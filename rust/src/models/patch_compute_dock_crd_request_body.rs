// this file is @generated
use super::{
    auto_suspend_input::AutoSuspendInput, partition_input::PartitionInput,
    volume_backup_input::VolumeBackupInput,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchComputeDockCrdRequestBody {
    pub auto_suspend: Option<Option<AutoSuspendInput>>,

    /// Optional description (DB-only, not stored in CRD).
    pub description: Option<Option<String>>,

    /// Suspend (`false`) or resume (`true`) the cluster. `None` leaves it as-is.
    pub enabled: Option<Option<bool>>,

    /// Replace the shared `/home` size (K8s `Quantity`). `None` leaves it as-is.
    pub home_size: Option<Option<String>>,

    /// Replace the partition set (full replace). `None` leaves it as-is; an
    /// empty array is rejected — a dock must keep at least one partition.
    ///
    /// Note: dropping a name does NOT delete its NodeSet — the compute nodes
    /// keep running (and billing) until the operator prunes the now-
    /// unreferenced NodeSet on its own schedule. The response's
    /// `orphaned_partitions` lists every name this call dropped so the caller
    /// never mistakes "removed from spec" for "torn down".
    pub partitions: Option<Option<Vec<PartitionInput>>>,

    /// User-defined tags (DB-only, not stored in CRD).
    pub tags: Option<Option<Vec<String>>>,

    /// Replace the Slinky image tag. `None` leaves it as-is.
    pub version: Option<Option<String>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchComputeDockCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            auto_suspend: None,
            description: None,
            enabled: None,
            home_size: None,
            partitions: None,
            tags: None,
            version: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `auto_suspend`.
    #[must_use]
    pub fn auto_suspend(mut self, auto_suspend: impl Into<AutoSuspendInput>) -> Self {
        self.auto_suspend = Some(Some(auto_suspend.into()));
        self
    }

    /// Sends `auto_suspend` as `null`, clearing it.
    #[must_use]
    pub fn clear_auto_suspend(mut self) -> Self {
        self.auto_suspend = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `home_size`.
    #[must_use]
    pub fn home_size(mut self, home_size: impl Into<String>) -> Self {
        self.home_size = Some(Some(home_size.into()));
        self
    }

    /// Sends `home_size` as `null`, clearing it.
    #[must_use]
    pub fn clear_home_size(mut self) -> Self {
        self.home_size = Some(None);
        self
    }

    /// Sets `partitions`.
    #[must_use]
    pub fn partitions(mut self, partitions: impl Into<Vec<PartitionInput>>) -> Self {
        self.partitions = Some(Some(partitions.into()));
        self
    }

    /// Sends `partitions` as `null`, clearing it.
    #[must_use]
    pub fn clear_partitions(mut self) -> Self {
        self.partitions = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(Some(version.into()));
        self
    }

    /// Sends `version` as `null`, clearing it.
    #[must_use]
    pub fn clear_version(mut self) -> Self {
        self.version = Some(None);
        self
    }

    /// Sets `volume_backup`.
    #[must_use]
    pub fn volume_backup(mut self, volume_backup: impl Into<VolumeBackupInput>) -> Self {
        self.volume_backup = Some(Some(volume_backup.into()));
        self
    }

    /// Sends `volume_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backup(mut self) -> Self {
        self.volume_backup = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchComputeDockCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("auto_suspend")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("enabled")?;
        let field_3 = fields.nullable("home_size")?;
        let field_4 = fields.nullable("partitions")?;
        let field_5 = fields.nullable("tags")?;
        let field_6 = fields.nullable("version")?;
        let field_7 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            auto_suspend: field_0,
            description: field_1,
            enabled: field_2,
            home_size: field_3,
            partitions: field_4,
            tags: field_5,
            version: field_6,
            volume_backup: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchComputeDockCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "auto_suspend", &self.auto_suspend)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "home_size", &self.home_size)?;
        crate::models::codec::put_some(out, "partitions", &self.partitions)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchComputeDockCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchComputeDockCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
