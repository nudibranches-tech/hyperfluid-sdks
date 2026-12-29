// this file is @generated
use super::replication_task_response::ReplicationTaskResponse;

/// One MirrorMaker 2 connector of the replication.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReplicationConnectorResponse {
    pub name: String,

    /// The Connect state of the connector (`RUNNING`, `FAILED`, ...).
    pub state: String,

    pub tasks: Vec<ReplicationTaskResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReplicationConnectorResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        state: impl Into<String>,
        tasks: Vec<ReplicationTaskResponse>,
    ) -> Self {
        Self {
            name: name.into(),
            state: state.into(),
            tasks,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReplicationConnectorResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("state")?;
        let field_2 = fields.required("tasks")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            state: field_1,
            tasks: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReplicationConnectorResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("state", &self.state)?;
        out.put("tasks", &self.tasks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReplicationConnectorResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReplicationConnectorResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
