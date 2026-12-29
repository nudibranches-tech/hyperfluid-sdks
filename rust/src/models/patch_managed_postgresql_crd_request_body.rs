// this file is @generated
use super::{
    backup_placement::BackupPlacement, backup_policy::BackupPolicy,
    configuration_model::ConfigurationModel, node_tier::NodeTier, pitr_request::PitrRequest,
    placement_edit_dto::PlacementEditDto, workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchManagedPostgresqlCrdRequestBody {
    pub backup_placement: Option<Option<BackupPlacement>>,

    pub backup_policy: Option<Option<BackupPolicy>>,

    /// Attach a backup target (by id) to a database that has none yet, which
    /// enables its backups. Refused with 409 once it archives somewhere: moving
    /// it would strand its backups on the old target. Re-sending the current
    /// target is a no-op. Absent leaves the current target unchanged.
    pub backup_target_id: Option<Option<uuid::Uuid>>,

    pub configuration: Option<Option<ConfigurationModel>>,

    /// Optional description
    pub description: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    /// When false, no external NodePort Service is created and no public endpoint
    /// is published. Flippable after creation.
    pub expose_to_internet: Option<Option<bool>>,

    /// `true` lets the organization's members who hold
    /// `managed_postgresql:sql_read` or `managed_postgresql:sql_write` on this
    /// database sign in to it with their own account; `false` takes the field
    /// off the resource. Either way the instances restart one at a time.
    /// Absent leaves it unchanged. `true` needs PostgreSQL or PostGIS 18 and
    /// the organization's `managed_postgresql_identity_login` security rule;
    /// `false` is always accepted.
    pub identity_login: Option<Option<bool>>,

    pub node_tier: Option<Option<NodeTier>>,

    pub pitr: Option<Option<PitrRequest>>,

    pub placement: Option<Option<PlacementEditDto>>,

    /// `true` lets principals holding
    /// `managed_postgresql:port_forward` on this database open
    /// `hfctl port-forward` tunnels to its PostgreSQL port; `false` turns it
    /// off (written to the resource as `false`). Absent leaves it unchanged.
    /// `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform
    /// administrator keeps the `managed_postgresql_port_forward` security rule
    /// off; `false` is always accepted.
    pub port_forward: Option<Option<bool>>,

    /// Storage capacity in GB (1-30)
    pub storage_capacity: Option<Option<i32>>,

    /// User-defined tags
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchManagedPostgresqlCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            backup_placement: None,
            backup_policy: None,
            backup_target_id: None,
            configuration: None,
            description: None,
            egress: None,
            expose_to_internet: None,
            identity_login: None,
            node_tier: None,
            pitr: None,
            placement: None,
            port_forward: None,
            storage_capacity: None,
            tags: None,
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
        self.configuration = Some(Some(configuration.into()));
        self
    }

    /// Sends `configuration` as `null`, clearing it.
    #[must_use]
    pub fn clear_configuration(mut self) -> Self {
        self.configuration = Some(None);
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

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(Some(expose_to_internet.into()));
        self
    }

    /// Sends `expose_to_internet` as `null`, clearing it.
    #[must_use]
    pub fn clear_expose_to_internet(mut self) -> Self {
        self.expose_to_internet = Some(None);
        self
    }

    /// Sets `identity_login`.
    #[must_use]
    pub fn identity_login(mut self, identity_login: impl Into<bool>) -> Self {
        self.identity_login = Some(Some(identity_login.into()));
        self
    }

    /// Sends `identity_login` as `null`, clearing it.
    #[must_use]
    pub fn clear_identity_login(mut self) -> Self {
        self.identity_login = Some(None);
        self
    }

    /// Sets `node_tier`.
    #[must_use]
    pub fn node_tier(mut self, node_tier: impl Into<NodeTier>) -> Self {
        self.node_tier = Some(Some(node_tier.into()));
        self
    }

    /// Sends `node_tier` as `null`, clearing it.
    #[must_use]
    pub fn clear_node_tier(mut self) -> Self {
        self.node_tier = Some(None);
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

    /// Sets `placement`.
    #[must_use]
    pub fn placement(mut self, placement: impl Into<PlacementEditDto>) -> Self {
        self.placement = Some(Some(placement.into()));
        self
    }

    /// Sends `placement` as `null`, clearing it.
    #[must_use]
    pub fn clear_placement(mut self) -> Self {
        self.placement = Some(None);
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

    /// Sets `storage_capacity`.
    #[must_use]
    pub fn storage_capacity(mut self, storage_capacity: impl Into<i32>) -> Self {
        self.storage_capacity = Some(Some(storage_capacity.into()));
        self
    }

    /// Sends `storage_capacity` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage_capacity(mut self) -> Self {
        self.storage_capacity = Some(None);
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
}

impl crate::models::codec::Decode for PatchManagedPostgresqlCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("backup_placement")?;
        let field_1 = fields.nullable("backup_policy")?;
        let field_2 = fields.nullable("backup_target_id")?;
        let field_3 = fields.nullable("configuration")?;
        let field_4 = fields.nullable("description")?;
        let field_5 = fields.nullable("egress")?;
        let field_6 = fields.nullable("expose_to_internet")?;
        let field_7 = fields.nullable("identity_login")?;
        let field_8 = fields.nullable("node_tier")?;
        let field_9 = fields.nullable("pitr")?;
        let field_10 = fields.nullable("placement")?;
        let field_11 = fields.nullable("port_forward")?;
        let field_12 = fields.nullable("storage_capacity")?;
        let field_13 = fields.nullable("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_placement: field_0,
            backup_policy: field_1,
            backup_target_id: field_2,
            configuration: field_3,
            description: field_4,
            egress: field_5,
            expose_to_internet: field_6,
            identity_login: field_7,
            node_tier: field_8,
            pitr: field_9,
            placement: field_10,
            port_forward: field_11,
            storage_capacity: field_12,
            tags: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchManagedPostgresqlCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_placement", &self.backup_placement)?;
        crate::models::codec::put_some(out, "backup_policy", &self.backup_policy)?;
        crate::models::codec::put_some(out, "backup_target_id", &self.backup_target_id)?;
        crate::models::codec::put_some(out, "configuration", &self.configuration)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "expose_to_internet", &self.expose_to_internet)?;
        crate::models::codec::put_some(out, "identity_login", &self.identity_login)?;
        crate::models::codec::put_some(out, "node_tier", &self.node_tier)?;
        crate::models::codec::put_some(out, "pitr", &self.pitr)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "storage_capacity", &self.storage_capacity)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchManagedPostgresqlCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchManagedPostgresqlCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
