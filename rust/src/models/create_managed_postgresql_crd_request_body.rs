// this file is @generated
use super::{
    backup_placement::BackupPlacement, backup_policy::BackupPolicy,
    configuration_model::ConfigurationModel, engine::Engine, node_tier::NodeTier,
    pitr_request::PitrRequest, restore_from_backup::RestoreFromBackup,
    workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateManagedPostgresqlCrdRequestBody {
    pub backup_placement: Option<Option<BackupPlacement>>,

    pub backup_policy: Option<Option<BackupPolicy>>,

    /// BackupTarget to use for on-demand and scheduled backups. Required when
    /// `backup_policy` is `automated`. Optional for `manual`, where it enables
    /// on-demand backups (target only, no schedule).
    pub backup_target_id: Option<Option<uuid::Uuid>>,

    pub configuration: Option<ConfigurationModel>,

    /// Name of the application database to create inside the PostgreSQL cluster.
    /// Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
    pub database_name: String,

    /// Optional description for this database instance
    pub description: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub engine: Option<Option<Engine>>,

    /// When true, the instance gets an external endpoint, published in its status.
    /// Defaults to false — clusters are private (in-cluster only)
    /// unless explicitly opted in.
    pub expose_to_internet: Option<bool>,

    /// Extensions to enable from the platform catalog, by name. Each must be
    /// offered for the database's `engine`, which follows them when absent
    /// (PostGIS extensions need the `postgis` engine). Absent or empty enables none.
    pub extensions: Option<Vec<String>>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    pub node_tier: Option<NodeTier>,

    pub pitr: Option<Option<PitrRequest>>,

    /// The placement group to run in, `shared-pool` included: id
    /// from `GET .../placement-groups?product=ManagedPostgreSQL`. Absent takes
    /// the defaults, resolved by the platform when the database is created and
    /// never written into it. The instances and the connection pooler run
    /// there; import and backup jobs run where the scheduler puts them. A
    /// group that does not exist or that the organization may not use is
    /// refused with 422 `PLACEMENT_GROUP_NOT_USABLE`; a data volume that would
    /// land on storage not serving the group with 422 `STORAGE_NOT_SERVING`.
    pub placement_group: Option<Option<String>>,

    /// Lets principals holding `managed_postgresql:port_forward` on
    /// this database open `hfctl port-forward` tunnels to its PostgreSQL port.
    /// Absent is off, and the field stays absent in the resource: it is never
    /// defaulted. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
    /// platform administrator keeps the `managed_postgresql_port_forward`
    /// security rule off.
    pub port_forward: Option<Option<bool>>,

    pub restore: Option<Option<RestoreFromBackup>>,

    /// Storage capacity in GB (1-30)
    pub storage_capacity: Option<i32>,

    /// User-defined tags
    pub tags: Option<Vec<String>>,

    /// PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life.
    pub version: Option<String>,

    /// Volume backend (a `VolumeBackend` id, from `GET
    /// /organizations/{id}/volume-backends?product=ManagedPostgreSQL`) to place the database volume
    /// on, WAL included. Absent, the platform applies the default of the environment, else of the
    /// organization, else its own. A restore does not take the source's backend. `403` when the
    /// backend is not granted to the environment, `422` when it is not ready.
    pub volume_backend: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(database_name: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            backup_placement: None,
            backup_policy: None,
            backup_target_id: None,
            configuration: None,
            database_name: database_name.into(),
            description: None,
            egress: None,
            engine: None,
            expose_to_internet: None,
            extensions: None,
            name: name.into(),
            node_tier: None,
            pitr: None,
            placement_group: None,
            port_forward: None,
            restore: None,
            storage_capacity: None,
            tags: None,
            version: None,
            volume_backend: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backup_placement`.
    #[must_use]
    pub fn backup_placement(mut self, backup_placement: impl Into<BackupPlacement>) -> Self {
        self.backup_placement = Some(Some(backup_placement.into()));
        self
    }

    /// Sends `backup_placement` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_placement(mut self) -> Self {
        self.backup_placement = Some(None);
        self
    }

    /// Sets `backup_policy`.
    #[must_use]
    pub fn backup_policy(mut self, backup_policy: impl Into<BackupPolicy>) -> Self {
        self.backup_policy = Some(Some(backup_policy.into()));
        self
    }

    /// Sends `backup_policy` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_policy(mut self) -> Self {
        self.backup_policy = Some(None);
        self
    }

    /// Sets `backup_target_id`.
    #[must_use]
    pub fn backup_target_id(mut self, backup_target_id: impl Into<uuid::Uuid>) -> Self {
        self.backup_target_id = Some(Some(backup_target_id.into()));
        self
    }

    /// Sends `backup_target_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_target_id(mut self) -> Self {
        self.backup_target_id = Some(None);
        self
    }

    /// Sets `configuration`.
    #[must_use]
    pub fn configuration(mut self, configuration: impl Into<ConfigurationModel>) -> Self {
        self.configuration = Some(configuration.into());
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

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `engine`.
    #[must_use]
    pub fn engine(mut self, engine: impl Into<Engine>) -> Self {
        self.engine = Some(Some(engine.into()));
        self
    }

    /// Sends `engine` as `null`, clearing it.
    #[must_use]
    pub fn clear_engine(mut self) -> Self {
        self.engine = Some(None);
        self
    }

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(expose_to_internet.into());
        self
    }

    /// Sets `extensions`.
    #[must_use]
    pub fn extensions(mut self, extensions: impl Into<Vec<String>>) -> Self {
        self.extensions = Some(extensions.into());
        self
    }

    /// Sets `node_tier`.
    #[must_use]
    pub fn node_tier(mut self, node_tier: impl Into<NodeTier>) -> Self {
        self.node_tier = Some(node_tier.into());
        self
    }

    /// Sets `pitr`.
    #[must_use]
    pub fn pitr(mut self, pitr: impl Into<PitrRequest>) -> Self {
        self.pitr = Some(Some(pitr.into()));
        self
    }

    /// Sends `pitr` as `null`, clearing it.
    #[must_use]
    pub fn clear_pitr(mut self) -> Self {
        self.pitr = Some(None);
        self
    }

    /// Sets `placement_group`.
    #[must_use]
    pub fn placement_group(mut self, placement_group: impl Into<String>) -> Self {
        self.placement_group = Some(Some(placement_group.into()));
        self
    }

    /// Sends `placement_group` as `null`, clearing it.
    #[must_use]
    pub fn clear_placement_group(mut self) -> Self {
        self.placement_group = Some(None);
        self
    }

    /// Sets `port_forward`.
    #[must_use]
    pub fn port_forward(mut self, port_forward: impl Into<bool>) -> Self {
        self.port_forward = Some(Some(port_forward.into()));
        self
    }

    /// Sends `port_forward` as `null`, clearing it.
    #[must_use]
    pub fn clear_port_forward(mut self) -> Self {
        self.port_forward = Some(None);
        self
    }

    /// Sets `restore`.
    #[must_use]
    pub fn restore(mut self, restore: impl Into<RestoreFromBackup>) -> Self {
        self.restore = Some(Some(restore.into()));
        self
    }

    /// Sends `restore` as `null`, clearing it.
    #[must_use]
    pub fn clear_restore(mut self) -> Self {
        self.restore = Some(None);
        self
    }

    /// Sets `storage_capacity`.
    #[must_use]
    pub fn storage_capacity(mut self, storage_capacity: impl Into<i32>) -> Self {
        self.storage_capacity = Some(storage_capacity.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(version.into());
        self
    }

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(Some(volume_backend.into()));
        self
    }

    /// Sends `volume_backend` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backend(mut self) -> Self {
        self.volume_backend = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateManagedPostgresqlCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("backup_placement")?;
        let field_1 = fields.nullable("backup_policy")?;
        let field_2 = fields.nullable("backup_target_id")?;
        let field_3 = fields.optional("configuration")?;
        let field_4 = fields.required("database_name")?;
        let field_5 = fields.nullable("description")?;
        let field_6 = fields.nullable("egress")?;
        let field_7 = fields.nullable("engine")?;
        let field_8 = fields.optional("expose_to_internet")?;
        let field_9 = fields.optional("extensions")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.optional("node_tier")?;
        let field_12 = fields.nullable("pitr")?;
        let field_13 = fields.nullable("placement_group")?;
        let field_14 = fields.nullable("port_forward")?;
        let field_15 = fields.nullable("restore")?;
        let field_16 = fields.optional("storage_capacity")?;
        let field_17 = fields.optional("tags")?;
        let field_18 = fields.optional("version")?;
        let field_19 = fields.nullable("volume_backend")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_placement: field_0,
            backup_policy: field_1,
            backup_target_id: field_2,
            configuration: field_3,
            database_name: field_4,
            description: field_5,
            egress: field_6,
            engine: field_7,
            expose_to_internet: field_8,
            extensions: field_9,
            name: field_10,
            node_tier: field_11,
            pitr: field_12,
            placement_group: field_13,
            port_forward: field_14,
            restore: field_15,
            storage_capacity: field_16,
            tags: field_17,
            version: field_18,
            volume_backend: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateManagedPostgresqlCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_placement", &self.backup_placement)?;
        crate::models::codec::put_some(out, "backup_policy", &self.backup_policy)?;
        crate::models::codec::put_some(out, "backup_target_id", &self.backup_target_id)?;
        crate::models::codec::put_some(out, "configuration", &self.configuration)?;
        out.put("database_name", &self.database_name)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "engine", &self.engine)?;
        crate::models::codec::put_some(out, "expose_to_internet", &self.expose_to_internet)?;
        crate::models::codec::put_some(out, "extensions", &self.extensions)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "node_tier", &self.node_tier)?;
        crate::models::codec::put_some(out, "pitr", &self.pitr)?;
        crate::models::codec::put_some(out, "placement_group", &self.placement_group)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "restore", &self.restore)?;
        crate::models::codec::put_some(out, "storage_capacity", &self.storage_capacity)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateManagedPostgresqlCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateManagedPostgresqlCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
