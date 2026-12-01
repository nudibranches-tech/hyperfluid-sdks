// this file is @generated
use super::effective_volume_backend::EffectiveVolumeBackend;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlCrdSpecResponse {
    pub backup_retention: Option<String>,

    pub backup_schedule: Option<String>,

    pub cpu_limit: Option<String>,

    pub cpu_request: Option<String>,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    pub enable_superuser_access: bool,

    pub engine: String,

    pub expose_to_internet: bool,

    pub has_backup: bool,

    /// Whether the database archives somewhere: its `spec.backupTarget`, or
    /// the target the platform placed it on. Without one, no backup can run.
    pub has_backup_target: bool,

    pub has_pooler: bool,

    pub instances: i32,

    pub memory_limit: Option<String>,

    pub memory_request: Option<String>,

    /// The placement group the owner chose (ADR-0070 D5), `spec.placementGroup`.
    /// `None`: the database takes the defaults (where it runs is in the
    /// instance's `placement`).
    pub placement_group: Option<String>,

    /// The platform chooses its backup target (`spec.backupPlacement:
    /// platform`), whether or not it has placed it on one yet.
    pub platform_placed: bool,

    /// ADR-0062: `spec.portForward` is on, so principals holding
    /// `managed_postgresql:port_forward` on this database may open
    /// `hfctl port-forward` tunnels to its PostgreSQL port. `false` when the
    /// owner never set it. Absent (an older console) reads as off.
    pub port_forward: Option<bool>,

    /// Whether the effective `managed_postgresql_port_forward` security rule
    /// lets the flag take effect for this organization (it folds in the
    /// platform-wide `port_forward` rule and the availability). Off means
    /// port forwarding is disabled by the platform administrator, whatever
    /// `port_forward` says. Read-only, never accepted as input. An older
    /// console does not send it.
    pub port_forward_allowed: Option<bool>,

    pub storage_class: Option<String>,

    pub storage_size: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enable_superuser_access: bool,
        engine: impl Into<String>,
        expose_to_internet: bool,
        has_backup: bool,
        has_backup_target: bool,
        has_pooler: bool,
        instances: i32,
        platform_placed: bool,
        storage_size: impl Into<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            backup_retention: None,
            backup_schedule: None,
            cpu_limit: None,
            cpu_request: None,
            effective_volume_backend: None,
            enable_superuser_access,
            engine: engine.into(),
            expose_to_internet,
            has_backup,
            has_backup_target,
            has_pooler,
            instances,
            memory_limit: None,
            memory_request: None,
            placement_group: None,
            platform_placed,
            port_forward: None,
            port_forward_allowed: None,
            storage_class: None,
            storage_size: storage_size.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backup_retention")?;
        let field_1 = fields.optional("backup_schedule")?;
        let field_2 = fields.optional("cpu_limit")?;
        let field_3 = fields.optional("cpu_request")?;
        let field_4 = fields.optional("effective_volume_backend")?;
        let field_5 = fields.required("enable_superuser_access")?;
        let field_6 = fields.required("engine")?;
        let field_7 = fields.required("expose_to_internet")?;
        let field_8 = fields.required("has_backup")?;
        let field_9 = fields.required("has_backup_target")?;
        let field_10 = fields.required("has_pooler")?;
        let field_11 = fields.required("instances")?;
        let field_12 = fields.optional("memory_limit")?;
        let field_13 = fields.optional("memory_request")?;
        let field_14 = fields.optional("placement_group")?;
        let field_15 = fields.required("platform_placed")?;
        let field_16 = fields.optional("port_forward")?;
        let field_17 = fields.optional("port_forward_allowed")?;
        let field_18 = fields.optional("storage_class")?;
        let field_19 = fields.required("storage_size")?;
        let field_20 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_retention: field_0,
            backup_schedule: field_1,
            cpu_limit: field_2,
            cpu_request: field_3,
            effective_volume_backend: field_4,
            enable_superuser_access: field_5,
            engine: field_6,
            expose_to_internet: field_7,
            has_backup: field_8,
            has_backup_target: field_9,
            has_pooler: field_10,
            instances: field_11,
            memory_limit: field_12,
            memory_request: field_13,
            placement_group: field_14,
            platform_placed: field_15,
            port_forward: field_16,
            port_forward_allowed: field_17,
            storage_class: field_18,
            storage_size: field_19,
            version: field_20,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_retention", &self.backup_retention)?;
        crate::models::codec::put_some(out, "backup_schedule", &self.backup_schedule)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        out.put("enable_superuser_access", &self.enable_superuser_access)?;
        out.put("engine", &self.engine)?;
        out.put("expose_to_internet", &self.expose_to_internet)?;
        out.put("has_backup", &self.has_backup)?;
        out.put("has_backup_target", &self.has_backup_target)?;
        out.put("has_pooler", &self.has_pooler)?;
        out.put("instances", &self.instances)?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        crate::models::codec::put_some(out, "placement_group", &self.placement_group)?;
        out.put("platform_placed", &self.platform_placed)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "port_forward_allowed", &self.port_forward_allowed)?;
        crate::models::codec::put_some(out, "storage_class", &self.storage_class)?;
        out.put("storage_size", &self.storage_size)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
