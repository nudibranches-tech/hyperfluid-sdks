// this file is @generated
use super::{
    kafka_client_quotas_dto::KafkaClientQuotasDto, kafka_client_role_dto::KafkaClientRoleDto,
    kafka_hf_phase::KafkaHfPhase, kafka_registry_access_dto::KafkaRegistryAccessDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfClientResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub kafka_service_id: uuid::Uuid,

    pub keycloak_client_id: Option<String>,

    pub message: Option<String>,

    pub name: String,

    pub phase: KafkaHfPhase,

    pub principal: Option<String>,

    pub quotas: Option<KafkaClientQuotasDto>,

    pub registry_access: Option<KafkaRegistryAccessDto>,

    pub role: KafkaClientRoleDto,

    /// Whether `reveal` would show a secret now: the client is ready and its current secret
    /// version was not shown yet.
    pub secret_revealable: bool,

    /// Raised each time the platform creates a new secret for the client.
    pub secret_version: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfClientResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        name: impl Into<String>,
        phase: impl Into<KafkaHfPhase>,
        role: impl Into<KafkaClientRoleDto>,
        secret_revealable: bool,
        secret_version: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            id,
            kafka_service_id,
            keycloak_client_id: None,
            message: None,
            name: name.into(),
            phase: phase.into(),
            principal: None,
            quotas: None,
            registry_access: None,
            role: role.into(),
            secret_revealable,
            secret_version,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfClientResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kafka_service_id")?;
        let field_4 = fields.optional("keycloak_client_id")?;
        let field_5 = fields.optional("message")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("phase")?;
        let field_8 = fields.optional("principal")?;
        let field_9 = fields.optional("quotas")?;
        let field_10 = fields.optional("registry_access")?;
        let field_11 = fields.required("role")?;
        let field_12 = fields.required("secret_revealable")?;
        let field_13 = fields.required("secret_version")?;
        let field_14 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            description: field_1,
            id: field_2,
            kafka_service_id: field_3,
            keycloak_client_id: field_4,
            message: field_5,
            name: field_6,
            phase: field_7,
            principal: field_8,
            quotas: field_9,
            registry_access: field_10,
            role: field_11,
            secret_revealable: field_12,
            secret_version: field_13,
            updated_at: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfClientResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("kafka_service_id", &self.kafka_service_id)?;
        crate::models::codec::put_some(out, "keycloak_client_id", &self.keycloak_client_id)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "principal", &self.principal)?;
        crate::models::codec::put_some(out, "quotas", &self.quotas)?;
        crate::models::codec::put_some(out, "registry_access", &self.registry_access)?;
        out.put("role", &self.role)?;
        out.put("secret_revealable", &self.secret_revealable)?;
        out.put("secret_version", &self.secret_version)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaHfClientResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaHfClientResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
