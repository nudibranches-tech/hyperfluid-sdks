// this file is @generated
use super::{
    effective_volume_backend::EffectiveVolumeBackend,
    volume_backup_coverage_response::VolumeBackupCoverageResponse,
};

/// One persistent volume of a container app with its current fill.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppVolumeUsageDto {
    pub backup: Option<VolumeBackupCoverageResponse>,

    /// The filesystem's capacity in bytes — a little under `size`, the
    /// filesystem keeps its own overhead. `null` without a recent sample.
    pub capacity_bytes: Option<i64>,

    /// The `PersistentVolumeClaim` backing it (`<app>-<name>`).
    pub claim_name: String,

    /// The class the volume is actually on: the class the operator recorded
    /// for it (`status.volumes`), else the cluster default's name when the
    /// volume took it, else `storage_class`. `null` when none is known.
    pub effective_storage_class: Option<String>,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    /// Absolute mount path inside the container.
    pub mount_path: String,

    /// `spec.persistence[*].name` — the volume's logical name within the app.
    pub name: String,

    /// Requested size, the K8s quantity the app was created with (e.g. `10Gi`).
    pub size: String,

    /// StorageClass the claim was provisioned from; `null` when the cluster
    /// default applies.
    pub storage_class: Option<String>,

    /// `used / capacity` in percent; `null` when either side is unknown.
    pub usage_percent: Option<f64>,

    /// Bytes in use on the volume's filesystem. `null` without a recent
    /// sample — the kubelet only reports a volume while a pod has it mounted.
    pub used_bytes: Option<i64>,

    /// The `VolumeBackend` `effective_storage_class` belongs to, when the
    /// platform's volume catalogue links it. `null` when the class is not
    /// linked to a backend.
    pub volume_backend: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppVolumeUsageDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        claim_name: impl Into<String>,
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            backup: None,
            capacity_bytes: None,
            claim_name: claim_name.into(),
            effective_storage_class: None,
            effective_volume_backend: None,
            mount_path: mount_path.into(),
            name: name.into(),
            size: size.into(),
            storage_class: None,
            usage_percent: None,
            used_bytes: None,
            volume_backend: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppVolumeUsageDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backup")?;
        let field_1 = fields.optional("capacity_bytes")?;
        let field_2 = fields.required("claim_name")?;
        let field_3 = fields.optional("effective_storage_class")?;
        let field_4 = fields.optional("effective_volume_backend")?;
        let field_5 = fields.required("mount_path")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("size")?;
        let field_8 = fields.optional("storage_class")?;
        let field_9 = fields.optional("usage_percent")?;
        let field_10 = fields.optional("used_bytes")?;
        let field_11 = fields.optional("volume_backend")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup: field_0,
            capacity_bytes: field_1,
            claim_name: field_2,
            effective_storage_class: field_3,
            effective_volume_backend: field_4,
            mount_path: field_5,
            name: field_6,
            size: field_7,
            storage_class: field_8,
            usage_percent: field_9,
            used_bytes: field_10,
            volume_backend: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppVolumeUsageDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup", &self.backup)?;
        crate::models::codec::put_some(out, "capacity_bytes", &self.capacity_bytes)?;
        out.put("claim_name", &self.claim_name)?;
        crate::models::codec::put_some(
            out,
            "effective_storage_class",
            &self.effective_storage_class,
        )?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        out.put("mount_path", &self.mount_path)?;
        out.put("name", &self.name)?;
        out.put("size", &self.size)?;
        crate::models::codec::put_some(out, "storage_class", &self.storage_class)?;
        crate::models::codec::put_some(out, "usage_percent", &self.usage_percent)?;
        crate::models::codec::put_some(out, "used_bytes", &self.used_bytes)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppVolumeUsageDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppVolumeUsageDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
