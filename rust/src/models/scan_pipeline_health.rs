// this file is @generated

/// The pipeline's own health, independent of any single scan's outcome — see
/// [`crate::hf_console::domain::workload_security::risk::pipeline_health`].
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScanPipelineHealth {
    /// The pipeline cannot be trusted at all right now (stale inventory, no
    /// successful scan far past the interval while digests exist, or a
    /// dangerously outdated vulnerability database) — the UI should show a
    /// blocking banner, not just a warning badge.
    pub broken: bool,

    /// Degraded but still trustworthy (elevated failure rate, or a backed-up
    /// queue) — worth a warning, not a blocking banner.
    pub degraded: bool,

    /// `true` when `workload_security.enabled = false` (chart/config) — the
    /// feature was deliberately switched off, so `broken`/`degraded` are
    /// always `false` here too (a disabled feature is not a pipeline
    /// failure, and the chart-gated vmalert rules key on `broken`/
    /// `degraded`, so a disabled deployment must not spuriously page).
    pub disabled: bool,

    pub failed: i64,

    pub inflight: i64,

    pub inventory_age_seconds: Option<i64>,

    pub oldest_success_age_seconds: Option<i64>,

    pub reasons: Vec<String>,

    pub trivy_db_age_hours: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScanPipelineHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        broken: bool,
        degraded: bool,
        disabled: bool,
        failed: i64,
        inflight: i64,
        reasons: Vec<String>,
    ) -> Self {
        Self {
            broken,
            degraded,
            disabled,
            failed,
            inflight,
            inventory_age_seconds: None,
            oldest_success_age_seconds: None,
            reasons,
            trivy_db_age_hours: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScanPipelineHealth {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("broken")?;
        let field_1 = fields.required("degraded")?;
        let field_2 = fields.required("disabled")?;
        let field_3 = fields.required("failed")?;
        let field_4 = fields.required("inflight")?;
        let field_5 = fields.optional("inventory_age_seconds")?;
        let field_6 = fields.optional("oldest_success_age_seconds")?;
        let field_7 = fields.required("reasons")?;
        let field_8 = fields.optional("trivy_db_age_hours")?;
        let rest = fields.rest()?;
        Ok(Self {
            broken: field_0,
            degraded: field_1,
            disabled: field_2,
            failed: field_3,
            inflight: field_4,
            inventory_age_seconds: field_5,
            oldest_success_age_seconds: field_6,
            reasons: field_7,
            trivy_db_age_hours: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScanPipelineHealth {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("broken", &self.broken)?;
        out.put("degraded", &self.degraded)?;
        out.put("disabled", &self.disabled)?;
        out.put("failed", &self.failed)?;
        out.put("inflight", &self.inflight)?;
        crate::models::codec::put_some(out, "inventory_age_seconds", &self.inventory_age_seconds)?;
        crate::models::codec::put_some(
            out,
            "oldest_success_age_seconds",
            &self.oldest_success_age_seconds,
        )?;
        out.put("reasons", &self.reasons)?;
        crate::models::codec::put_some(out, "trivy_db_age_hours", &self.trivy_db_age_hours)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScanPipelineHealth {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScanPipelineHealth {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
