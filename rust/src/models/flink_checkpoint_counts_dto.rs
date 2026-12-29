// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkCheckpointCountsDto {
    pub completed: i64,

    pub failed: i64,

    pub in_progress: i64,

    pub restored: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkCheckpointCountsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(completed: i64, failed: i64, in_progress: i64, restored: i64, total: i64) -> Self {
        Self {
            completed,
            failed,
            in_progress,
            restored,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkCheckpointCountsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("completed")?;
        let field_1 = fields.required("failed")?;
        let field_2 = fields.required("in_progress")?;
        let field_3 = fields.required("restored")?;
        let field_4 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed: field_0,
            failed: field_1,
            in_progress: field_2,
            restored: field_3,
            total: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkCheckpointCountsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("completed", &self.completed)?;
        out.put("failed", &self.failed)?;
        out.put("in_progress", &self.in_progress)?;
        out.put("restored", &self.restored)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkCheckpointCountsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkCheckpointCountsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
