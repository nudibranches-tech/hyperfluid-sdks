// this file is @generated
use super::{evidence_item::EvidenceItem, trace_step::TraceStep};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingRejectedVariant {
    pub claimed_root_cause: String,

    pub description: String,

    pub evidence: Vec<EvidenceItem>,

    pub fingerprint: String,

    pub reason: String,

    pub title: String,

    pub trace: Vec<TraceStep>,

    pub verdict: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingRejectedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        claimed_root_cause: impl Into<String>,
        description: impl Into<String>,
        evidence: Vec<EvidenceItem>,
        fingerprint: impl Into<String>,
        reason: impl Into<String>,
        title: impl Into<String>,
        trace: Vec<TraceStep>,
    ) -> Self {
        Self {
            claimed_root_cause: claimed_root_cause.into(),
            description: description.into(),
            evidence,
            fingerprint: fingerprint.into(),
            reason: reason.into(),
            title: title.into(),
            trace,
            verdict: "rejected".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingRejectedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("claimed_root_cause")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.required("evidence")?;
        let field_3 = fields.required("fingerprint")?;
        let field_4 = fields.required("reason")?;
        let field_5 = fields.required("title")?;
        let field_6 = fields.required("trace")?;
        let field_7 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            claimed_root_cause: field_0,
            description: field_1,
            evidence: field_2,
            fingerprint: field_3,
            reason: field_4,
            title: field_5,
            trace: field_6,
            verdict: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingRejectedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("claimed_root_cause", &self.claimed_root_cause)?;
        out.put("description", &self.description)?;
        out.put("evidence", &self.evidence)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("reason", &self.reason)?;
        out.put("title", &self.title)?;
        out.put("trace", &self.trace)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingRejectedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingRejectedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
