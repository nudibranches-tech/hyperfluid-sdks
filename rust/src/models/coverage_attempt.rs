// this file is @generated
use super::{attempt_status::AttemptStatus, local_check::LocalCheck};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CoverageAttempt {
    pub agent_id: String,

    pub local_checks: Vec<LocalCheck>,

    pub reassignment_reason: String,

    pub result_fingerprints: Vec<String>,

    pub reviewed_paths: Vec<String>,

    pub status: AttemptStatus,

    pub unresolved: Vec<String>,

    pub wave: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CoverageAttempt {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent_id: impl Into<String>,
        local_checks: Vec<LocalCheck>,
        reassignment_reason: impl Into<String>,
        result_fingerprints: Vec<String>,
        reviewed_paths: Vec<String>,
        status: impl Into<AttemptStatus>,
        unresolved: Vec<String>,
        wave: i32,
    ) -> Self {
        Self {
            agent_id: agent_id.into(),
            local_checks,
            reassignment_reason: reassignment_reason.into(),
            result_fingerprints,
            reviewed_paths,
            status: status.into(),
            unresolved,
            wave,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CoverageAttempt {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agent_id")?;
        let field_1 = fields.required("local_checks")?;
        let field_2 = fields.required("reassignment_reason")?;
        let field_3 = fields.required("result_fingerprints")?;
        let field_4 = fields.required("reviewed_paths")?;
        let field_5 = fields.required("status")?;
        let field_6 = fields.required("unresolved")?;
        let field_7 = fields.required("wave")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent_id: field_0,
            local_checks: field_1,
            reassignment_reason: field_2,
            result_fingerprints: field_3,
            reviewed_paths: field_4,
            status: field_5,
            unresolved: field_6,
            wave: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CoverageAttempt {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agent_id", &self.agent_id)?;
        out.put("local_checks", &self.local_checks)?;
        out.put("reassignment_reason", &self.reassignment_reason)?;
        out.put("result_fingerprints", &self.result_fingerprints)?;
        out.put("reviewed_paths", &self.reviewed_paths)?;
        out.put("status", &self.status)?;
        out.put("unresolved", &self.unresolved)?;
        out.put("wave", &self.wave)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CoverageAttempt {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CoverageAttempt {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
