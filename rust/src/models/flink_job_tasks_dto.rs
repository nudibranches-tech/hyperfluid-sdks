// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkJobTasksDto {
    pub canceled: i64,

    pub failed: i64,

    pub finished: i64,

    pub running: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJobTasksDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(canceled: i64, failed: i64, finished: i64, running: i64, total: i64) -> Self {
        Self {
            canceled,
            failed,
            finished,
            running,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkJobTasksDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("canceled")?;
        let field_1 = fields.required("failed")?;
        let field_2 = fields.required("finished")?;
        let field_3 = fields.required("running")?;
        let field_4 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            canceled: field_0,
            failed: field_1,
            finished: field_2,
            running: field_3,
            total: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJobTasksDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("canceled", &self.canceled)?;
        out.put("failed", &self.failed)?;
        out.put("finished", &self.finished)?;
        out.put("running", &self.running)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJobTasksDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJobTasksDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
