// this file is @generated
use super::{evidence_item::EvidenceItem, trace_step::TraceStep, validation_plan::ValidationPlan};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingNeedsValidationVariant {
    pub blockers: Vec<String>,

    pub claimed_root_cause: String,

    pub description: String,

    pub evidence: Vec<EvidenceItem>,

    pub fingerprint: String,

    pub title: String,

    pub trace: Vec<TraceStep>,

    pub validation_plan: ValidationPlan,

    pub verdict: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingNeedsValidationVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        blockers: Vec<String>,
        claimed_root_cause: impl Into<String>,
        description: impl Into<String>,
        evidence: Vec<EvidenceItem>,
        fingerprint: impl Into<String>,
        title: impl Into<String>,
        trace: Vec<TraceStep>,
        validation_plan: ValidationPlan,
    ) -> Self {
        Self {
            blockers,
            claimed_root_cause: claimed_root_cause.into(),
            description: description.into(),
            evidence,
            fingerprint: fingerprint.into(),
            title: title.into(),
            trace,
            validation_plan,
            verdict: "needs_validation".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingNeedsValidationVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("blockers")?;
        let field_1 = fields.required("claimed_root_cause")?;
        let field_2 = fields.required("description")?;
        let field_3 = fields.required("evidence")?;
        let field_4 = fields.required("fingerprint")?;
        let field_5 = fields.required("title")?;
        let field_6 = fields.required("trace")?;
        let field_7 = fields.required("validation_plan")?;
        let field_8 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            blockers: field_0,
            claimed_root_cause: field_1,
            description: field_2,
            evidence: field_3,
            fingerprint: field_4,
            title: field_5,
            trace: field_6,
            validation_plan: field_7,
            verdict: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingNeedsValidationVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("blockers", &self.blockers)?;
        out.put("claimed_root_cause", &self.claimed_root_cause)?;
        out.put("description", &self.description)?;
        out.put("evidence", &self.evidence)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("title", &self.title)?;
        out.put("trace", &self.trace)?;
        out.put("validation_plan", &self.validation_plan)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingNeedsValidationVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingNeedsValidationVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
