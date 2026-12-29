// this file is @generated
use super::{
    stream_connector_state_dto::StreamConnectorStateDto,
    stream_connector_task_response::StreamConnectorTaskResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StreamConnectorResponse {
    pub config: std::collections::HashMap<String, serde_json::Value>,

    /// The Kafka Connect state of the connector (`RUNNING`, `FAILED`...).
    pub connector_state: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: uuid::Uuid,

    /// Whether the connector holds credentials. Their values are never returned.
    pub has_credentials: bool,

    pub id: uuid::Uuid,

    pub kafka_service_id: uuid::Uuid,

    pub kind: String,

    pub message: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// `Pending`, `Running`, `Paused`, `Stopped`, `Failed` or `Deleting`.
    pub phase: String,

    pub state: Option<StreamConnectorStateDto>,

    pub tasks: Vec<StreamConnectorTaskResponse>,

    pub tasks_max: Option<i32>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StreamConnectorResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: std::collections::HashMap<String, serde_json::Value>,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        has_credentials: bool,
        id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        kind: impl Into<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: impl Into<String>,
        tasks: Vec<StreamConnectorTaskResponse>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            config,
            connector_state: None,
            created_at,
            harbor_id,
            has_credentials,
            id,
            kafka_service_id,
            kind: kind.into(),
            message: None,
            name: name.into(),
            organization_id,
            phase: phase.into(),
            state: None,
            tasks,
            tasks_max: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StreamConnectorResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config")?;
        let field_1 = fields.optional("connector_state")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("has_credentials")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("kafka_service_id")?;
        let field_7 = fields.required("kind")?;
        let field_8 = fields.optional("message")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.required("organization_id")?;
        let field_11 = fields.required("phase")?;
        let field_12 = fields.optional("state")?;
        let field_13 = fields.required("tasks")?;
        let field_14 = fields.optional("tasks_max")?;
        let field_15 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            connector_state: field_1,
            created_at: field_2,
            harbor_id: field_3,
            has_credentials: field_4,
            id: field_5,
            kafka_service_id: field_6,
            kind: field_7,
            message: field_8,
            name: field_9,
            organization_id: field_10,
            phase: field_11,
            state: field_12,
            tasks: field_13,
            tasks_max: field_14,
            updated_at: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StreamConnectorResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config", &self.config)?;
        crate::models::codec::put_some(out, "connector_state", &self.connector_state)?;
        out.put("created_at", &self.created_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("has_credentials", &self.has_credentials)?;
        out.put("id", &self.id)?;
        out.put("kafka_service_id", &self.kafka_service_id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        out.put("tasks", &self.tasks)?;
        crate::models::codec::put_some(out, "tasks_max", &self.tasks_max)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StreamConnectorResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StreamConnectorResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
