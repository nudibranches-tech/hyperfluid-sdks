// this file is @generated

/// One task of a MirrorMaker 2 connector.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReplicationTaskResponse {
    pub id: i32,

    /// The Connect state (`RUNNING`, `FAILED`, `PAUSED`, `UNASSIGNED`).
    pub state: String,

    /// The failure trace, redacted by the platform. Null unless the caller holds
    /// `kafka_hf_replication:update`, and always null in a list.
    pub trace: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReplicationTaskResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: i32, state: impl Into<String>) -> Self {
        Self {
            id,
            state: state.into(),
            trace: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReplicationTaskResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("state")?;
        let field_2 = fields.optional("trace")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            state: field_1,
            trace: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReplicationTaskResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "trace", &self.trace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReplicationTaskResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReplicationTaskResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
