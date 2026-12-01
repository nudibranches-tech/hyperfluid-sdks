// this file is @generated
use super::{
    compute_dock_crd_partition::ComputeDockCrdPartition,
    effective_volume_backend::EffectiveVolumeBackend,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ComputeDockCrdSpecResponse {
    pub accounting_enabled: bool,

    pub auto_suspend_enabled: bool,

    pub auto_suspend_idle_minutes: Option<i32>,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    pub enabled: bool,

    pub engine: String,

    pub home_size: String,

    pub home_storage_class: Option<String>,

    pub login_enabled: bool,

    pub login_replicas: i32,

    pub partitions: Vec<ComputeDockCrdPartition>,

    pub rest_api_enabled: bool,

    pub rest_api_replicas: i32,

    pub version: Option<String>,

    /// Whether the shared `/home` is backed up (`spec.volumeBackup`).
    pub volume_backup_enabled: bool,

    /// The backup target (its name) the `/home` points go to, `null` for the platform's.
    pub volume_backup_target: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        accounting_enabled: bool,
        auto_suspend_enabled: bool,
        enabled: bool,
        engine: impl Into<String>,
        home_size: impl Into<String>,
        login_enabled: bool,
        login_replicas: i32,
        partitions: Vec<ComputeDockCrdPartition>,
        rest_api_enabled: bool,
        rest_api_replicas: i32,
        volume_backup_enabled: bool,
    ) -> Self {
        Self {
            accounting_enabled,
            auto_suspend_enabled,
            auto_suspend_idle_minutes: None,
            effective_volume_backend: None,
            enabled,
            engine: engine.into(),
            home_size: home_size.into(),
            home_storage_class: None,
            login_enabled,
            login_replicas,
            partitions,
            rest_api_enabled,
            rest_api_replicas,
            version: None,
            volume_backup_enabled,
            volume_backup_target: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ComputeDockCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("accounting_enabled")?;
        let field_1 = fields.required("auto_suspend_enabled")?;
        let field_2 = fields.optional("auto_suspend_idle_minutes")?;
        let field_3 = fields.optional("effective_volume_backend")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.required("engine")?;
        let field_6 = fields.required("home_size")?;
        let field_7 = fields.optional("home_storage_class")?;
        let field_8 = fields.required("login_enabled")?;
        let field_9 = fields.required("login_replicas")?;
        let field_10 = fields.required("partitions")?;
        let field_11 = fields.required("rest_api_enabled")?;
        let field_12 = fields.required("rest_api_replicas")?;
        let field_13 = fields.optional("version")?;
        let field_14 = fields.required("volume_backup_enabled")?;
        let field_15 = fields.optional("volume_backup_target")?;
        let rest = fields.rest()?;
        Ok(Self {
            accounting_enabled: field_0,
            auto_suspend_enabled: field_1,
            auto_suspend_idle_minutes: field_2,
            effective_volume_backend: field_3,
            enabled: field_4,
            engine: field_5,
            home_size: field_6,
            home_storage_class: field_7,
            login_enabled: field_8,
            login_replicas: field_9,
            partitions: field_10,
            rest_api_enabled: field_11,
            rest_api_replicas: field_12,
            version: field_13,
            volume_backup_enabled: field_14,
            volume_backup_target: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ComputeDockCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("accounting_enabled", &self.accounting_enabled)?;
        out.put("auto_suspend_enabled", &self.auto_suspend_enabled)?;
        crate::models::codec::put_some(
            out,
            "auto_suspend_idle_minutes",
            &self.auto_suspend_idle_minutes,
        )?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        out.put("enabled", &self.enabled)?;
        out.put("engine", &self.engine)?;
        out.put("home_size", &self.home_size)?;
        crate::models::codec::put_some(out, "home_storage_class", &self.home_storage_class)?;
        out.put("login_enabled", &self.login_enabled)?;
        out.put("login_replicas", &self.login_replicas)?;
        out.put("partitions", &self.partitions)?;
        out.put("rest_api_enabled", &self.rest_api_enabled)?;
        out.put("rest_api_replicas", &self.rest_api_replicas)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        out.put("volume_backup_enabled", &self.volume_backup_enabled)?;
        crate::models::codec::put_some(out, "volume_backup_target", &self.volume_backup_target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ComputeDockCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ComputeDockCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
