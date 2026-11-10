// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AnalyticsSummary {
    pub avg_execution_time_ms: Option<f64>,

    pub avg_peak_memory_bytes: Option<f64>,

    pub failed_queries: i64,

    pub p95_execution_time_ms: Option<f64>,

    pub success_rate: f64,

    pub successful_queries: i64,

    pub total_bytes_scanned: Option<i64>,

    pub total_queries: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AnalyticsSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        failed_queries: i64,
        success_rate: f64,
        successful_queries: i64,
        total_queries: i64,
    ) -> Self {
        Self {
            avg_execution_time_ms: None,
            avg_peak_memory_bytes: None,
            failed_queries,
            p95_execution_time_ms: None,
            success_rate,
            successful_queries,
            total_bytes_scanned: None,
            total_queries,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AnalyticsSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("avg_execution_time_ms")?;
        let field_1 = fields.optional("avg_peak_memory_bytes")?;
        let field_2 = fields.required("failed_queries")?;
        let field_3 = fields.optional("p95_execution_time_ms")?;
        let field_4 = fields.required("success_rate")?;
        let field_5 = fields.required("successful_queries")?;
        let field_6 = fields.optional("total_bytes_scanned")?;
        let field_7 = fields.required("total_queries")?;
        let rest = fields.rest()?;
        Ok(Self {
            avg_execution_time_ms: field_0,
            avg_peak_memory_bytes: field_1,
            failed_queries: field_2,
            p95_execution_time_ms: field_3,
            success_rate: field_4,
            successful_queries: field_5,
            total_bytes_scanned: field_6,
            total_queries: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AnalyticsSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "avg_execution_time_ms", &self.avg_execution_time_ms)?;
        crate::models::codec::put_some(out, "avg_peak_memory_bytes", &self.avg_peak_memory_bytes)?;
        out.put("failed_queries", &self.failed_queries)?;
        crate::models::codec::put_some(out, "p95_execution_time_ms", &self.p95_execution_time_ms)?;
        out.put("success_rate", &self.success_rate)?;
        out.put("successful_queries", &self.successful_queries)?;
        crate::models::codec::put_some(out, "total_bytes_scanned", &self.total_bytes_scanned)?;
        out.put("total_queries", &self.total_queries)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AnalyticsSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AnalyticsSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
