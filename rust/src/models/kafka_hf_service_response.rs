// this file is @generated
use super::{
    effective_volume_backend::EffectiveVolumeBackend,
    kafka_authorization_mode_dto::KafkaAuthorizationModeDto,
    kafka_external_access_mode_dto::KafkaExternalAccessModeDto,
    kafka_external_listener_dto::KafkaExternalListenerDto,
    kafka_node_pool_migration_response::KafkaNodePoolMigrationResponse,
    kafka_size_preset_dto::KafkaSizePresetDto, workload_egress::WorkloadEgress,
    workload_egress_status::WorkloadEgressStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfServiceResponse {
    pub authorization: KafkaAuthorizationModeDto,

    pub bootstrap_servers: Option<String>,

    /// The broker count the platform resolves for the cluster (the request's value, else the
    /// `size` preset's, else the legacy one).
    pub broker_replicas: i32,

    /// The cluster has not refreshed its access rules for over 2 minutes; past 15 minutes it denies
    /// everything. Filled on the detail `GET` only; `false` on lists.
    pub bundle_stale: Option<bool>,

    /// Whether the cluster CA certificate is published (`GET .../cluster-ca` answers 200).
    /// Filled on the detail `GET` only; `false` on lists.
    pub cluster_ca_available: Option<bool>,

    pub consumer_lag_metrics: Option<bool>,

    pub cpu_limit: Option<String>,

    pub cpu_request: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub cruise_control: Option<bool>,

    pub description: String,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    pub egress: Option<WorkloadEgress>,

    pub egress_status: Option<WorkloadEgressStatus>,

    /// The sizing fields the cluster sets explicitly, on top of `size` (or without one): any of
    /// `broker_replicas`, `storage_size_gb`, `replication_factor`, `min_insync_replicas`,
    /// `cpu_request`, `cpu_limit`, `memory_request`, `memory_limit`. An override wins over the
    /// preset, so a cluster with `size` and a non-empty list is not the preset's size: the
    /// console shows it as custom. Choosing a preset clears them.
    pub explicit_sizing: Option<Vec<String>>,

    pub external_access_mode: Option<KafkaExternalAccessModeDto>,

    pub external_bootstrap_servers: Option<String>,

    pub external_listener: Option<KafkaExternalListenerDto>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub internal_bootstrap_servers: Option<String>,

    pub keycloak_client_id: Option<String>,

    pub memory_limit: Option<String>,

    pub memory_request: Option<String>,

    /// Resolved like `broker_replicas`.
    pub min_insync_replicas: i32,

    pub name: String,

    /// Whether the brokers still run on the legacy `brokers` node pool. Filled on the detail
    /// `GET` only; `false` on lists.
    pub node_pool_legacy: Option<bool>,

    pub node_pool_migration: Option<KafkaNodePoolMigrationResponse>,

    pub opa_uri: Option<String>,

    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Resolved like `broker_replicas`.
    pub replication_factor: i32,

    /// Resolved like `broker_replicas` (absent: on).
    pub schema_registry_enabled: bool,

    pub schema_registry_url: Option<String>,

    pub size: Option<KafkaSizePresetDto>,

    pub slug: String,

    pub status: String,

    /// Resolved like `broker_replicas`.
    pub storage_size_gb: i32,

    pub tiered_storage: Option<bool>,

    pub token_issuer_endpoint: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfServiceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        authorization: impl Into<KafkaAuthorizationModeDto>,
        broker_replicas: i32,
        created_at: chrono::DateTime<chrono::Utc>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        min_insync_replicas: i32,
        name: impl Into<String>,
        replication_factor: i32,
        schema_registry_enabled: bool,
        slug: impl Into<String>,
        status: impl Into<String>,
        storage_size_gb: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            authorization: authorization.into(),
            bootstrap_servers: None,
            broker_replicas,
            bundle_stale: None,
            cluster_ca_available: None,
            consumer_lag_metrics: None,
            cpu_limit: None,
            cpu_request: None,
            created_at,
            cruise_control: None,
            description: description.into(),
            effective_volume_backend: None,
            egress: None,
            egress_status: None,
            explicit_sizing: None,
            external_access_mode: None,
            external_bootstrap_servers: None,
            external_listener: None,
            harbor_id,
            id,
            internal_bootstrap_servers: None,
            keycloak_client_id: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas,
            name: name.into(),
            node_pool_legacy: None,
            node_pool_migration: None,
            opa_uri: None,
            refreshed_at: None,
            replication_factor,
            schema_registry_enabled,
            schema_registry_url: None,
            size: None,
            slug: slug.into(),
            status: status.into(),
            storage_size_gb,
            tiered_storage: None,
            token_issuer_endpoint: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfServiceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("authorization")?;
        let field_1 = fields.optional("bootstrap_servers")?;
        let field_2 = fields.required("broker_replicas")?;
        let field_3 = fields.optional("bundle_stale")?;
        let field_4 = fields.optional("cluster_ca_available")?;
        let field_5 = fields.optional("consumer_lag_metrics")?;
        let field_6 = fields.optional("cpu_limit")?;
        let field_7 = fields.optional("cpu_request")?;
        let field_8 = fields.required("created_at")?;
        let field_9 = fields.optional("cruise_control")?;
        let field_10 = fields.required("description")?;
        let field_11 = fields.optional("effective_volume_backend")?;
        let field_12 = fields.optional("egress")?;
        let field_13 = fields.optional("egress_status")?;
        let field_14 = fields.optional("explicit_sizing")?;
        let field_15 = fields.optional("external_access_mode")?;
        let field_16 = fields.optional("external_bootstrap_servers")?;
        let field_17 = fields.optional("external_listener")?;
        let field_18 = fields.required("harbor_id")?;
        let field_19 = fields.required("id")?;
        let field_20 = fields.optional("internal_bootstrap_servers")?;
        let field_21 = fields.optional("keycloak_client_id")?;
        let field_22 = fields.optional("memory_limit")?;
        let field_23 = fields.optional("memory_request")?;
        let field_24 = fields.required("min_insync_replicas")?;
        let field_25 = fields.required("name")?;
        let field_26 = fields.optional("node_pool_legacy")?;
        let field_27 = fields.optional("node_pool_migration")?;
        let field_28 = fields.optional("opa_uri")?;
        let field_29 = fields.optional("refreshed_at")?;
        let field_30 = fields.required("replication_factor")?;
        let field_31 = fields.required("schema_registry_enabled")?;
        let field_32 = fields.optional("schema_registry_url")?;
        let field_33 = fields.optional("size")?;
        let field_34 = fields.required("slug")?;
        let field_35 = fields.required("status")?;
        let field_36 = fields.required("storage_size_gb")?;
        let field_37 = fields.optional("tiered_storage")?;
        let field_38 = fields.optional("token_issuer_endpoint")?;
        let field_39 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            authorization: field_0,
            bootstrap_servers: field_1,
            broker_replicas: field_2,
            bundle_stale: field_3,
            cluster_ca_available: field_4,
            consumer_lag_metrics: field_5,
            cpu_limit: field_6,
            cpu_request: field_7,
            created_at: field_8,
            cruise_control: field_9,
            description: field_10,
            effective_volume_backend: field_11,
            egress: field_12,
            egress_status: field_13,
            explicit_sizing: field_14,
            external_access_mode: field_15,
            external_bootstrap_servers: field_16,
            external_listener: field_17,
            harbor_id: field_18,
            id: field_19,
            internal_bootstrap_servers: field_20,
            keycloak_client_id: field_21,
            memory_limit: field_22,
            memory_request: field_23,
            min_insync_replicas: field_24,
            name: field_25,
            node_pool_legacy: field_26,
            node_pool_migration: field_27,
            opa_uri: field_28,
            refreshed_at: field_29,
            replication_factor: field_30,
            schema_registry_enabled: field_31,
            schema_registry_url: field_32,
            size: field_33,
            slug: field_34,
            status: field_35,
            storage_size_gb: field_36,
            tiered_storage: field_37,
            token_issuer_endpoint: field_38,
            updated_at: field_39,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfServiceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("authorization", &self.authorization)?;
        crate::models::codec::put_some(out, "bootstrap_servers", &self.bootstrap_servers)?;
        out.put("broker_replicas", &self.broker_replicas)?;
        crate::models::codec::put_some(out, "bundle_stale", &self.bundle_stale)?;
        crate::models::codec::put_some(out, "cluster_ca_available", &self.cluster_ca_available)?;
        crate::models::codec::put_some(out, "consumer_lag_metrics", &self.consumer_lag_metrics)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "cruise_control", &self.cruise_control)?;
        out.put("description", &self.description)?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "egress_status", &self.egress_status)?;
        crate::models::codec::put_some(out, "explicit_sizing", &self.explicit_sizing)?;
        crate::models::codec::put_some(out, "external_access_mode", &self.external_access_mode)?;
        crate::models::codec::put_some(
            out,
            "external_bootstrap_servers",
            &self.external_bootstrap_servers,
        )?;
        crate::models::codec::put_some(out, "external_listener", &self.external_listener)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(
            out,
            "internal_bootstrap_servers",
            &self.internal_bootstrap_servers,
        )?;
        crate::models::codec::put_some(out, "keycloak_client_id", &self.keycloak_client_id)?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        out.put("min_insync_replicas", &self.min_insync_replicas)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "node_pool_legacy", &self.node_pool_legacy)?;
        crate::models::codec::put_some(out, "node_pool_migration", &self.node_pool_migration)?;
        crate::models::codec::put_some(out, "opa_uri", &self.opa_uri)?;
        crate::models::codec::put_some(out, "refreshed_at", &self.refreshed_at)?;
        out.put("replication_factor", &self.replication_factor)?;
        out.put("schema_registry_enabled", &self.schema_registry_enabled)?;
        crate::models::codec::put_some(out, "schema_registry_url", &self.schema_registry_url)?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        out.put("storage_size_gb", &self.storage_size_gb)?;
        crate::models::codec::put_some(out, "tiered_storage", &self.tiered_storage)?;
        crate::models::codec::put_some(out, "token_issuer_endpoint", &self.token_issuer_endpoint)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaHfServiceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaHfServiceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
