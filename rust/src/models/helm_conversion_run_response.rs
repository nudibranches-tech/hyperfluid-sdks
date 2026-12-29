// this file is @generated
use super::{
    helm_conversion_delivery_response::HelmConversionDeliveryResponse,
    helm_conversion_engine::HelmConversionEngine,
    helm_conversion_ledger_response::HelmConversionLedgerResponse,
    helm_conversion_render_response::HelmConversionRenderResponse,
    helm_conversion_run_failure_reason::HelmConversionRunFailureReason,
    helm_conversion_run_state::HelmConversionRunState,
    helm_conversion_usage_response::HelmConversionUsageResponse,
    helm_conversion_validation_errors::HelmConversionValidationErrors,
};

/// A run, as the console reports it. Ids, enums, timestamps, counts and what
/// the platform reported; the ledger and the validation errors are the two
/// pieces of text that came from the pod.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionRunResponse {
    pub branch: String,

    pub bundle_accepted: bool,

    pub chart_path: String,

    /// The bundle was converted against another version of the platform's resource definitions than
    /// this console's.
    pub crd_skew: Option<bool>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub deadline_at: chrono::DateTime<chrono::Utc>,

    pub deliver: bool,

    pub delivery: Option<HelmConversionDeliveryResponse>,

    pub engine: Option<HelmConversionEngine>,

    pub failure_reason: Option<HelmConversionRunFailureReason>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub ledger: Option<HelmConversionLedgerResponse>,

    /// The model the environment chose, if it did.
    pub model: Option<String>,

    /// The concrete model the platform resolved.
    pub model_resolved: Option<String>,

    pub organization_id: uuid::Uuid,

    pub output_dir: String,

    /// The platform's last reported phase.
    pub phase: Option<String>,

    pub r#ref: String,

    pub render: Option<HelmConversionRenderResponse>,

    /// Absent once the registration was deleted.
    pub repository_id: Option<uuid::Uuid>,

    pub requested_by: uuid::Uuid,

    pub source_commit: Option<String>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: HelmConversionRunState,

    pub usage: Option<HelmConversionUsageResponse>,

    pub validation_errors: Option<HelmConversionValidationErrors>,

    pub values_file: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionRunResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        bundle_accepted: bool,
        chart_path: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        deadline_at: chrono::DateTime<chrono::Utc>,
        deliver: bool,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        output_dir: impl Into<String>,
        r#ref: impl Into<String>,
        requested_by: uuid::Uuid,
        status: impl Into<HelmConversionRunState>,
    ) -> Self {
        Self {
            branch: branch.into(),
            bundle_accepted,
            chart_path: chart_path.into(),
            crd_skew: None,
            created_at,
            deadline_at,
            deliver,
            delivery: None,
            engine: None,
            failure_reason: None,
            finished_at: None,
            harbor_id,
            id,
            ledger: None,
            model: None,
            model_resolved: None,
            organization_id,
            output_dir: output_dir.into(),
            phase: None,
            r#ref: r#ref.into(),
            render: None,
            repository_id: None,
            requested_by,
            source_commit: None,
            started_at: None,
            status: status.into(),
            usage: None,
            validation_errors: None,
            values_file: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionRunResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.required("bundle_accepted")?;
        let field_2 = fields.required("chart_path")?;
        let field_3 = fields.optional("crd_skew")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.required("deadline_at")?;
        let field_6 = fields.required("deliver")?;
        let field_7 = fields.optional("delivery")?;
        let field_8 = fields.optional("engine")?;
        let field_9 = fields.optional("failure_reason")?;
        let field_10 = fields.optional("finished_at")?;
        let field_11 = fields.required("harbor_id")?;
        let field_12 = fields.required("id")?;
        let field_13 = fields.optional("ledger")?;
        let field_14 = fields.optional("model")?;
        let field_15 = fields.optional("model_resolved")?;
        let field_16 = fields.required("organization_id")?;
        let field_17 = fields.required("output_dir")?;
        let field_18 = fields.optional("phase")?;
        let field_19 = fields.required("ref")?;
        let field_20 = fields.optional("render")?;
        let field_21 = fields.optional("repository_id")?;
        let field_22 = fields.required("requested_by")?;
        let field_23 = fields.optional("source_commit")?;
        let field_24 = fields.optional("started_at")?;
        let field_25 = fields.required("status")?;
        let field_26 = fields.optional("usage")?;
        let field_27 = fields.optional("validation_errors")?;
        let field_28 = fields.optional("values_file")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            bundle_accepted: field_1,
            chart_path: field_2,
            crd_skew: field_3,
            created_at: field_4,
            deadline_at: field_5,
            deliver: field_6,
            delivery: field_7,
            engine: field_8,
            failure_reason: field_9,
            finished_at: field_10,
            harbor_id: field_11,
            id: field_12,
            ledger: field_13,
            model: field_14,
            model_resolved: field_15,
            organization_id: field_16,
            output_dir: field_17,
            phase: field_18,
            r#ref: field_19,
            render: field_20,
            repository_id: field_21,
            requested_by: field_22,
            source_commit: field_23,
            started_at: field_24,
            status: field_25,
            usage: field_26,
            validation_errors: field_27,
            values_file: field_28,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionRunResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        out.put("bundle_accepted", &self.bundle_accepted)?;
        out.put("chart_path", &self.chart_path)?;
        crate::models::codec::put_some(out, "crd_skew", &self.crd_skew)?;
        out.put("created_at", &self.created_at)?;
        out.put("deadline_at", &self.deadline_at)?;
        out.put("deliver", &self.deliver)?;
        crate::models::codec::put_some(out, "delivery", &self.delivery)?;
        crate::models::codec::put_some(out, "engine", &self.engine)?;
        crate::models::codec::put_some(out, "failure_reason", &self.failure_reason)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "ledger", &self.ledger)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "model_resolved", &self.model_resolved)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("output_dir", &self.output_dir)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("ref", &self.r#ref)?;
        crate::models::codec::put_some(out, "render", &self.render)?;
        crate::models::codec::put_some(out, "repository_id", &self.repository_id)?;
        out.put("requested_by", &self.requested_by)?;
        crate::models::codec::put_some(out, "source_commit", &self.source_commit)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "usage", &self.usage)?;
        crate::models::codec::put_some(out, "validation_errors", &self.validation_errors)?;
        crate::models::codec::put_some(out, "values_file", &self.values_file)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionRunResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionRunResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
