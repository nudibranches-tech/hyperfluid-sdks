// this file is @generated
use super::{
    earlier_recovery_window::EarlierRecoveryWindow, resource_origin::ResourceOrigin,
    workload_placement_view::WorkloadPlacementView,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlResponse {
    /// How long this database may go without shipping a WAL segment, in
    /// seconds — its worst-case recovery point objective while idle.
    ///
    /// This is the value the running cluster is configured with, not the one
    /// its spec asks for, so it bounds a point-in-time restore picker on a fact
    /// rather than on an assumption. `0` means no forced segment switch, so
    /// nothing bounds the lag on an idle database; `null` means the platform
    /// has nothing to say — the database archives nowhere, or the operator has
    /// not reported on it yet.
    pub archive_interval_seconds: Option<i32>,

    pub backup_policy: String,

    pub backup_schedule: Option<String>,

    pub backup_schedule_suspend: bool,

    pub backup_schedule_target: Option<String>,

    pub conditions: Option<serde_json::Value>,

    pub configuration: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub current_primary: Option<String>,

    pub database_name: String,

    pub description: Option<String>,

    /// Archives this database wrote before it moved to another backup target,
    /// each restorable to a point inside its span until `expires_at`.
    pub earlier_recovery_windows: Option<Vec<EarlierRecoveryWindow>>,

    pub engine: String,

    pub external_endpoint: Option<String>,

    /// What barman says can actually be restored. All three are `null` on a
    /// database that archives nowhere; `first_recoverability_point` and
    /// `last_successful_backup_time` are both `null` on one that archives WAL
    /// and has never had a base backup — which is not restorable, however
    /// healthy its archiver looks. Right after a move to another target, the
    /// last backup is the earlier archive's until the new one has its own.
    pub first_recoverability_point: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub instances: i32,

    pub last_failed_backup_time: Option<chrono::DateTime<chrono::Utc>>,

    pub last_successful_backup_time: Option<chrono::DateTime<chrono::Utc>>,

    pub name: String,

    pub node_tier: String,

    pub organization_id: uuid::Uuid,

    pub phase: Option<String>,

    pub placement: Option<WorkloadPlacementView>,

    pub read_endpoint: Option<String>,

    pub ready_instances: i32,

    pub slug: String,

    pub source: Option<ResourceOrigin>,

    pub storage_size: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub version: String,

    pub write_endpoint: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backup_policy: impl Into<String>,
        backup_schedule_suspend: bool,
        configuration: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        database_name: impl Into<String>,
        engine: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        instances: i32,
        name: impl Into<String>,
        node_tier: impl Into<String>,
        organization_id: uuid::Uuid,
        ready_instances: i32,
        slug: impl Into<String>,
        storage_size: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            archive_interval_seconds: None,
            backup_policy: backup_policy.into(),
            backup_schedule: None,
            backup_schedule_suspend,
            backup_schedule_target: None,
            conditions: None,
            configuration: configuration.into(),
            created_at,
            current_primary: None,
            database_name: database_name.into(),
            description: None,
            earlier_recovery_windows: None,
            engine: engine.into(),
            external_endpoint: None,
            first_recoverability_point: None,
            harbor_id,
            id,
            instances,
            last_failed_backup_time: None,
            last_successful_backup_time: None,
            name: name.into(),
            node_tier: node_tier.into(),
            organization_id,
            phase: None,
            placement: None,
            read_endpoint: None,
            ready_instances,
            slug: slug.into(),
            source: None,
            storage_size: storage_size.into(),
            tags,
            updated_at,
            version: version.into(),
            write_endpoint: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("archive_interval_seconds")?;
        let field_1 = fields.required("backup_policy")?;
        let field_2 = fields.optional("backup_schedule")?;
        let field_3 = fields.required("backup_schedule_suspend")?;
        let field_4 = fields.optional("backup_schedule_target")?;
        let field_5 = fields.optional("conditions")?;
        let field_6 = fields.required("configuration")?;
        let field_7 = fields.required("created_at")?;
        let field_8 = fields.optional("current_primary")?;
        let field_9 = fields.required("database_name")?;
        let field_10 = fields.optional("description")?;
        let field_11 = fields.optional("earlier_recovery_windows")?;
        let field_12 = fields.required("engine")?;
        let field_13 = fields.optional("external_endpoint")?;
        let field_14 = fields.optional("first_recoverability_point")?;
        let field_15 = fields.required("harbor_id")?;
        let field_16 = fields.required("id")?;
        let field_17 = fields.required("instances")?;
        let field_18 = fields.optional("last_failed_backup_time")?;
        let field_19 = fields.optional("last_successful_backup_time")?;
        let field_20 = fields.required("name")?;
        let field_21 = fields.required("node_tier")?;
        let field_22 = fields.required("organization_id")?;
        let field_23 = fields.optional("phase")?;
        let field_24 = fields.optional("placement")?;
        let field_25 = fields.optional("read_endpoint")?;
        let field_26 = fields.required("ready_instances")?;
        let field_27 = fields.required("slug")?;
        let field_28 = fields.optional("source")?;
        let field_29 = fields.required("storage_size")?;
        let field_30 = fields.required("tags")?;
        let field_31 = fields.required("updated_at")?;
        let field_32 = fields.required("version")?;
        let field_33 = fields.optional("write_endpoint")?;
        let rest = fields.rest()?;
        Ok(Self {
            archive_interval_seconds: field_0,
            backup_policy: field_1,
            backup_schedule: field_2,
            backup_schedule_suspend: field_3,
            backup_schedule_target: field_4,
            conditions: field_5,
            configuration: field_6,
            created_at: field_7,
            current_primary: field_8,
            database_name: field_9,
            description: field_10,
            earlier_recovery_windows: field_11,
            engine: field_12,
            external_endpoint: field_13,
            first_recoverability_point: field_14,
            harbor_id: field_15,
            id: field_16,
            instances: field_17,
            last_failed_backup_time: field_18,
            last_successful_backup_time: field_19,
            name: field_20,
            node_tier: field_21,
            organization_id: field_22,
            phase: field_23,
            placement: field_24,
            read_endpoint: field_25,
            ready_instances: field_26,
            slug: field_27,
            source: field_28,
            storage_size: field_29,
            tags: field_30,
            updated_at: field_31,
            version: field_32,
            write_endpoint: field_33,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "archive_interval_seconds",
            &self.archive_interval_seconds,
        )?;
        out.put("backup_policy", &self.backup_policy)?;
        crate::models::codec::put_some(out, "backup_schedule", &self.backup_schedule)?;
        out.put("backup_schedule_suspend", &self.backup_schedule_suspend)?;
        crate::models::codec::put_some(
            out,
            "backup_schedule_target",
            &self.backup_schedule_target,
        )?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("configuration", &self.configuration)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "current_primary", &self.current_primary)?;
        out.put("database_name", &self.database_name)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(
            out,
            "earlier_recovery_windows",
            &self.earlier_recovery_windows,
        )?;
        out.put("engine", &self.engine)?;
        crate::models::codec::put_some(out, "external_endpoint", &self.external_endpoint)?;
        crate::models::codec::put_some(
            out,
            "first_recoverability_point",
            &self.first_recoverability_point,
        )?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("instances", &self.instances)?;
        crate::models::codec::put_some(
            out,
            "last_failed_backup_time",
            &self.last_failed_backup_time,
        )?;
        crate::models::codec::put_some(
            out,
            "last_successful_backup_time",
            &self.last_successful_backup_time,
        )?;
        out.put("name", &self.name)?;
        out.put("node_tier", &self.node_tier)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        crate::models::codec::put_some(out, "read_endpoint", &self.read_endpoint)?;
        out.put("ready_instances", &self.ready_instances)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        out.put("storage_size", &self.storage_size)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("version", &self.version)?;
        crate::models::codec::put_some(out, "write_endpoint", &self.write_endpoint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
