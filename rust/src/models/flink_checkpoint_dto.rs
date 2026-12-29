// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkCheckpointDto {
    pub end_to_end_duration_ms: Option<i64>,

    pub external_path: Option<String>,

    pub id: i64,

    pub is_savepoint: bool,

    pub latest_ack_time: Option<chrono::DateTime<chrono::Utc>>,

    pub state_size_bytes: Option<i64>,

    pub status: String,

    pub trigger_time: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkCheckpointDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: i64, is_savepoint: bool, status: impl Into<String>) -> Self {
        Self {
            end_to_end_duration_ms: None,
            external_path: None,
            id,
            is_savepoint,
            latest_ack_time: None,
            state_size_bytes: None,
            status: status.into(),
            trigger_time: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkCheckpointDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("end_to_end_duration_ms")?;
        let field_1 = fields.optional("external_path")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("is_savepoint")?;
        let field_4 = fields.optional("latest_ack_time")?;
        let field_5 = fields.optional("state_size_bytes")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.optional("trigger_time")?;
        let rest = fields.rest()?;
        Ok(Self {
            end_to_end_duration_ms: field_0,
            external_path: field_1,
            id: field_2,
            is_savepoint: field_3,
            latest_ack_time: field_4,
            state_size_bytes: field_5,
            status: field_6,
            trigger_time: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkCheckpointDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "end_to_end_duration_ms",
            &self.end_to_end_duration_ms,
        )?;
        crate::models::codec::put_some(out, "external_path", &self.external_path)?;
        out.put("id", &self.id)?;
        out.put("is_savepoint", &self.is_savepoint)?;
        crate::models::codec::put_some(out, "latest_ack_time", &self.latest_ack_time)?;
        crate::models::codec::put_some(out, "state_size_bytes", &self.state_size_bytes)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "trigger_time", &self.trigger_time)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkCheckpointDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkCheckpointDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
