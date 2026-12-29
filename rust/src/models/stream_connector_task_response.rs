// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StreamConnectorTaskResponse {
    pub id: i32,

    pub state: String,

    /// The failure trace, redacted by the platform. Null unless the caller holds
    /// `stream_connector:operate`.
    pub trace: Option<String>,

    pub worker_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StreamConnectorTaskResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: i32, state: impl Into<String>) -> Self {
        Self {
            id,
            state: state.into(),
            trace: None,
            worker_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StreamConnectorTaskResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("state")?;
        let field_2 = fields.optional("trace")?;
        let field_3 = fields.optional("worker_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            state: field_1,
            trace: field_2,
            worker_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StreamConnectorTaskResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "trace", &self.trace)?;
        crate::models::codec::put_some(out, "worker_id", &self.worker_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StreamConnectorTaskResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StreamConnectorTaskResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
