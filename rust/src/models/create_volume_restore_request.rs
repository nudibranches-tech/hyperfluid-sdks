// this file is @generated
use super::{
    volume_backup_source_kind::VolumeBackupSourceKind, volume_restore_mode::VolumeRestoreMode,
};

/// `POST /volume-restores`.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateVolumeRestoreRequest {
    /// The platform forge only, `InPlace`: its database comes back to the point's time with the
    /// volume. The forge is stopped by the restore and started again after it.
    pub align_database: Option<bool>,

    /// The restore point to bring back.
    pub backup_name: String,

    pub consumer_kind: VolumeBackupSourceKind,

    /// The app or workstation. `InPlace`: the app the point was taken from.
    pub consumer_name: String,

    pub mode: VolumeRestoreMode,

    /// `InPlace` only: `false` skips the point taken before the volume is replaced. Omitted,
    /// it is taken.
    pub safety_backup: Option<Option<bool>>,

    /// An app's `NewClaim`: the name of the new persistence entry, whose volume is
    /// `<app>-<volume_name>`. Ignored otherwise.
    pub volume_name: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVolumeRestoreRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backup_name: impl Into<String>,
        consumer_kind: impl Into<VolumeBackupSourceKind>,
        consumer_name: impl Into<String>,
        mode: impl Into<VolumeRestoreMode>,
    ) -> Self {
        Self {
            align_database: None,
            backup_name: backup_name.into(),
            consumer_kind: consumer_kind.into(),
            consumer_name: consumer_name.into(),
            mode: mode.into(),
            safety_backup: None,
            volume_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `align_database`.
    #[must_use]
    pub fn align_database(mut self, align_database: impl Into<bool>) -> Self {
        self.align_database = Some(align_database.into());
        self
    }

    /// Sets `safety_backup`.
    #[must_use]
    pub fn safety_backup(mut self, safety_backup: impl Into<bool>) -> Self {
        self.safety_backup = Some(Some(safety_backup.into()));
        self
    }

    /// Sends `safety_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_safety_backup(mut self) -> Self {
        self.safety_backup = Some(None);
        self
    }

    /// Sets `volume_name`.
    #[must_use]
    pub fn volume_name(mut self, volume_name: impl Into<String>) -> Self {
        self.volume_name = Some(Some(volume_name.into()));
        self
    }

    /// Sends `volume_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_name(mut self) -> Self {
        self.volume_name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateVolumeRestoreRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("align_database")?;
        let field_1 = fields.required("backup_name")?;
        let field_2 = fields.required("consumer_kind")?;
        let field_3 = fields.required("consumer_name")?;
        let field_4 = fields.required("mode")?;
        let field_5 = fields.nullable("safety_backup")?;
        let field_6 = fields.nullable("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            align_database: field_0,
            backup_name: field_1,
            consumer_kind: field_2,
            consumer_name: field_3,
            mode: field_4,
            safety_backup: field_5,
            volume_name: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateVolumeRestoreRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "align_database", &self.align_database)?;
        out.put("backup_name", &self.backup_name)?;
        out.put("consumer_kind", &self.consumer_kind)?;
        out.put("consumer_name", &self.consumer_name)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "safety_backup", &self.safety_backup)?;
        crate::models::codec::put_some(out, "volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateVolumeRestoreRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateVolumeRestoreRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
