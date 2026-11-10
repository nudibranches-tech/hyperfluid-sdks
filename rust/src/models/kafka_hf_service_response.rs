// this file is @generated
use super::effective_volume_backend::EffectiveVolumeBackend;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfServiceResponse {
    pub bootstrap_servers: Option<String>,

    pub broker_replicas: i32,

    pub cpu_limit: Option<String>,

    pub cpu_request: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: String,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    pub external_bootstrap_servers: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub internal_bootstrap_servers: Option<String>,

    pub keycloak_client_id: Option<String>,

    pub memory_limit: Option<String>,

    pub memory_request: Option<String>,

    pub min_insync_replicas: i32,

    pub name: String,

    pub opa_uri: Option<String>,

    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub replication_factor: i32,

    pub schema_registry_enabled: bool,

    pub schema_registry_url: Option<String>,

    pub slug: String,

    pub status: String,

    pub storage_size_gb: i32,

    pub token_issuer_endpoint: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfServiceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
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
            bootstrap_servers: None,
            broker_replicas,
            cpu_limit: None,
            cpu_request: None,
            created_at,
            description: description.into(),
            effective_volume_backend: None,
            external_bootstrap_servers: None,
            harbor_id,
            id,
            internal_bootstrap_servers: None,
            keycloak_client_id: None,
            memory_limit: None,
            memory_request: None,
            min_insync_replicas,
            name: name.into(),
            opa_uri: None,
            refreshed_at: None,
            replication_factor,
            schema_registry_enabled,
            schema_registry_url: None,
            slug: slug.into(),
            status: status.into(),
            storage_size_gb,
            token_issuer_endpoint: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfServiceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bootstrap_servers")?;
        let field_1 = fields.required("broker_replicas")?;
        let field_2 = fields.optional("cpu_limit")?;
        let field_3 = fields.optional("cpu_request")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.required("description")?;
        let field_6 = fields.optional("effective_volume_backend")?;
        let field_7 = fields.optional("external_bootstrap_servers")?;
        let field_8 = fields.required("harbor_id")?;
        let field_9 = fields.required("id")?;
        let field_10 = fields.optional("internal_bootstrap_servers")?;
        let field_11 = fields.optional("keycloak_client_id")?;
        let field_12 = fields.optional("memory_limit")?;
        let field_13 = fields.optional("memory_request")?;
        let field_14 = fields.required("min_insync_replicas")?;
        let field_15 = fields.required("name")?;
        let field_16 = fields.optional("opa_uri")?;
        let field_17 = fields.optional("refreshed_at")?;
        let field_18 = fields.required("replication_factor")?;
        let field_19 = fields.required("schema_registry_enabled")?;
        let field_20 = fields.optional("schema_registry_url")?;
        let field_21 = fields.required("slug")?;
        let field_22 = fields.required("status")?;
        let field_23 = fields.required("storage_size_gb")?;
        let field_24 = fields.optional("token_issuer_endpoint")?;
        let field_25 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            bootstrap_servers: field_0,
            broker_replicas: field_1,
            cpu_limit: field_2,
            cpu_request: field_3,
            created_at: field_4,
            description: field_5,
            effective_volume_backend: field_6,
            external_bootstrap_servers: field_7,
            harbor_id: field_8,
            id: field_9,
            internal_bootstrap_servers: field_10,
            keycloak_client_id: field_11,
            memory_limit: field_12,
            memory_request: field_13,
            min_insync_replicas: field_14,
            name: field_15,
            opa_uri: field_16,
            refreshed_at: field_17,
            replication_factor: field_18,
            schema_registry_enabled: field_19,
            schema_registry_url: field_20,
            slug: field_21,
            status: field_22,
            storage_size_gb: field_23,
            token_issuer_endpoint: field_24,
            updated_at: field_25,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfServiceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bootstrap_servers", &self.bootstrap_servers)?;
        out.put("broker_replicas", &self.broker_replicas)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        out.put("created_at", &self.created_at)?;
        out.put("description", &self.description)?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        crate::models::codec::put_some(
            out,
            "external_bootstrap_servers",
            &self.external_bootstrap_servers,
        )?;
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
        crate::models::codec::put_some(out, "opa_uri", &self.opa_uri)?;
        crate::models::codec::put_some(out, "refreshed_at", &self.refreshed_at)?;
        out.put("replication_factor", &self.replication_factor)?;
        out.put("schema_registry_enabled", &self.schema_registry_enabled)?;
        crate::models::codec::put_some(out, "schema_registry_url", &self.schema_registry_url)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        out.put("storage_size_gb", &self.storage_size_gb)?;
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
