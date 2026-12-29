// this file is @generated
use super::stream_connector_state_dto::StreamConnectorStateDto;

/// A create. Not `Debug`: it carries the credentials.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateStreamConnectorRequest {
    /// The config of the kind: `{"<member>": {...}}`, exactly the member the kind names.
    pub config: std::collections::HashMap<String, serde_json::Value>,

    /// Secret values (`token`, `username`, `password` as the kind allows). Never
    /// returned.
    pub credentials: Option<Option<std::collections::HashMap<String, String>>>,

    pub kafka_service_id: uuid::Uuid,

    /// A kind of the catalog (`GET .../stream-connectors/catalog`). Immutable.
    pub kind: String,

    /// A DNS label, unique in the environment.
    pub name: String,

    pub state: Option<Option<StreamConnectorStateDto>>,

    /// At most the catalog maximum of the kind. Absent: the catalog default.
    pub tasks_max: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateStreamConnectorRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: std::collections::HashMap<String, serde_json::Value>,
        kafka_service_id: uuid::Uuid,
        kind: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            config,
            credentials: None,
            kafka_service_id,
            kind: kind.into(),
            name: name.into(),
            state: None,
            tasks_max: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `credentials`.
    #[must_use]
    pub fn credentials(
        mut self,
        credentials: impl Into<std::collections::HashMap<String, String>>,
    ) -> Self {
        self.credentials = Some(Some(credentials.into()));
        self
    }

    /// Sends `credentials` as `null`, clearing it.
    #[must_use]
    pub fn clear_credentials(mut self) -> Self {
        self.credentials = Some(None);
        self
    }

    /// Sets `state`.
    #[must_use]
    pub fn state(mut self, state: impl Into<StreamConnectorStateDto>) -> Self {
        self.state = Some(Some(state.into()));
        self
    }

    /// Sends `state` as `null`, clearing it.
    #[must_use]
    pub fn clear_state(mut self) -> Self {
        self.state = Some(None);
        self
    }

    /// Sets `tasks_max`.
    #[must_use]
    pub fn tasks_max(mut self, tasks_max: impl Into<i32>) -> Self {
        self.tasks_max = Some(Some(tasks_max.into()));
        self
    }

    /// Sends `tasks_max` as `null`, clearing it.
    #[must_use]
    pub fn clear_tasks_max(mut self) -> Self {
        self.tasks_max = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateStreamConnectorRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config")?;
        let field_1 = fields.nullable("credentials")?;
        let field_2 = fields.required("kafka_service_id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.nullable("state")?;
        let field_6 = fields.nullable("tasks_max")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            credentials: field_1,
            kafka_service_id: field_2,
            kind: field_3,
            name: field_4,
            state: field_5,
            tasks_max: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateStreamConnectorRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config", &self.config)?;
        crate::models::codec::put_some(out, "credentials", &self.credentials)?;
        out.put("kafka_service_id", &self.kafka_service_id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        crate::models::codec::put_some(out, "tasks_max", &self.tasks_max)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateStreamConnectorRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateStreamConnectorRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
