// this file is @generated
use super::{kafka_grant_dto::KafkaGrantDto, kafka_hf_phase::KafkaHfPhase};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfAccessResponse {
    /// Absent for a system access.
    pub client_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub full_access: bool,

    pub grants: Vec<KafkaGrantDto>,

    pub id: uuid::Uuid,

    pub kafka_service_id: uuid::Uuid,

    /// `stream_connector` or `kafka_replication` for an access the platform manages (a user
    /// can neither edit nor delete it).
    pub managed_by: Option<String>,

    pub message: Option<String>,

    pub name: String,

    pub phase: KafkaHfPhase,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfAccessResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        full_access: bool,
        grants: Vec<KafkaGrantDto>,
        id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        name: impl Into<String>,
        phase: impl Into<KafkaHfPhase>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            client_id: None,
            created_at,
            full_access,
            grants,
            id,
            kafka_service_id,
            managed_by: None,
            message: None,
            name: name.into(),
            phase: phase.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfAccessResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("client_id")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("full_access")?;
        let field_3 = fields.required("grants")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("kafka_service_id")?;
        let field_6 = fields.optional("managed_by")?;
        let field_7 = fields.optional("message")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.required("phase")?;
        let field_10 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            created_at: field_1,
            full_access: field_2,
            grants: field_3,
            id: field_4,
            kafka_service_id: field_5,
            managed_by: field_6,
            message: field_7,
            name: field_8,
            phase: field_9,
            updated_at: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfAccessResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_id", &self.client_id)?;
        out.put("created_at", &self.created_at)?;
        out.put("full_access", &self.full_access)?;
        out.put("grants", &self.grants)?;
        out.put("id", &self.id)?;
        out.put("kafka_service_id", &self.kafka_service_id)?;
        crate::models::codec::put_some(out, "managed_by", &self.managed_by)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("phase", &self.phase)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaHfAccessResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaHfAccessResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
