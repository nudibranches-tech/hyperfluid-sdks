// this file is @generated

/// Aggregated statistics for a pipeline, derived from its run history.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineStats {
    pub completed_runs: i64,

    pub failed_runs: i64,

    pub last_run_at: Option<String>,

    pub total_failures: i64,

    pub total_runs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineStats {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        completed_runs: i64,
        failed_runs: i64,
        total_failures: i64,
        total_runs: i64,
    ) -> Self {
        Self {
            completed_runs,
            failed_runs,
            last_run_at: None,
            total_failures,
            total_runs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineStats {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("completed_runs")?;
        let field_1 = fields.required("failed_runs")?;
        let field_2 = fields.optional("last_run_at")?;
        let field_3 = fields.required("total_failures")?;
        let field_4 = fields.required("total_runs")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed_runs: field_0,
            failed_runs: field_1,
            last_run_at: field_2,
            total_failures: field_3,
            total_runs: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineStats {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("completed_runs", &self.completed_runs)?;
        out.put("failed_runs", &self.failed_runs)?;
        crate::models::codec::put_some(out, "last_run_at", &self.last_run_at)?;
        out.put("total_failures", &self.total_failures)?;
        out.put("total_runs", &self.total_runs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineStats {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineStats {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
