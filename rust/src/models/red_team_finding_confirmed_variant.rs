// this file is @generated
use super::{
    confidence_assessment::ConfidenceAssessment, evidence_item::EvidenceItem, execution::Execution,
    red_team_condition::RedTeamCondition, remediation::Remediation,
    severity_assessment::SeverityAssessment, trace_step::TraceStep,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingConfirmedVariant {
    pub conditions: Vec<RedTeamCondition>,

    pub confidence: ConfidenceAssessment,

    pub description: String,

    pub evidence: Vec<EvidenceItem>,

    pub execution: Execution,

    pub fingerprint: String,

    pub intended_behavior: String,

    pub remediation: Remediation,

    pub root_cause: String,

    pub severity: SeverityAssessment,

    pub title: String,

    pub trace: Vec<TraceStep>,

    pub verdict: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingConfirmedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conditions: Vec<RedTeamCondition>,
        confidence: ConfidenceAssessment,
        description: impl Into<String>,
        evidence: Vec<EvidenceItem>,
        execution: Execution,
        fingerprint: impl Into<String>,
        intended_behavior: impl Into<String>,
        remediation: Remediation,
        root_cause: impl Into<String>,
        severity: SeverityAssessment,
        title: impl Into<String>,
        trace: Vec<TraceStep>,
    ) -> Self {
        Self {
            conditions,
            confidence,
            description: description.into(),
            evidence,
            execution,
            fingerprint: fingerprint.into(),
            intended_behavior: intended_behavior.into(),
            remediation,
            root_cause: root_cause.into(),
            severity,
            title: title.into(),
            trace,
            verdict: "confirmed".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingConfirmedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("conditions")?;
        let field_1 = fields.required("confidence")?;
        let field_2 = fields.required("description")?;
        let field_3 = fields.required("evidence")?;
        let field_4 = fields.required("execution")?;
        let field_5 = fields.required("fingerprint")?;
        let field_6 = fields.required("intended_behavior")?;
        let field_7 = fields.required("remediation")?;
        let field_8 = fields.required("root_cause")?;
        let field_9 = fields.required("severity")?;
        let field_10 = fields.required("title")?;
        let field_11 = fields.required("trace")?;
        let field_12 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            confidence: field_1,
            description: field_2,
            evidence: field_3,
            execution: field_4,
            fingerprint: field_5,
            intended_behavior: field_6,
            remediation: field_7,
            root_cause: field_8,
            severity: field_9,
            title: field_10,
            trace: field_11,
            verdict: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingConfirmedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("conditions", &self.conditions)?;
        out.put("confidence", &self.confidence)?;
        out.put("description", &self.description)?;
        out.put("evidence", &self.evidence)?;
        out.put("execution", &self.execution)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("intended_behavior", &self.intended_behavior)?;
        out.put("remediation", &self.remediation)?;
        out.put("root_cause", &self.root_cause)?;
        out.put("severity", &self.severity)?;
        out.put("title", &self.title)?;
        out.put("trace", &self.trace)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingConfirmedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingConfirmedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
