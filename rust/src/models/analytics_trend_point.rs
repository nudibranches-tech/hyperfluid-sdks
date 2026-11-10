// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AnalyticsTrendPoint {
    pub avg_execution_time_ms: Option<f64>,

    pub bucket: chrono::DateTime<chrono::Utc>,

    pub failed_count: i64,

    pub query_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AnalyticsTrendPoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket: chrono::DateTime<chrono::Utc>, failed_count: i64, query_count: i64) -> Self {
        Self {
            avg_execution_time_ms: None,
            bucket,
            failed_count,
            query_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AnalyticsTrendPoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("avg_execution_time_ms")?;
        let field_1 = fields.required("bucket")?;
        let field_2 = fields.required("failed_count")?;
        let field_3 = fields.required("query_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            avg_execution_time_ms: field_0,
            bucket: field_1,
            failed_count: field_2,
            query_count: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AnalyticsTrendPoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "avg_execution_time_ms", &self.avg_execution_time_ms)?;
        out.put("bucket", &self.bucket)?;
        out.put("failed_count", &self.failed_count)?;
        out.put("query_count", &self.query_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AnalyticsTrendPoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AnalyticsTrendPoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
