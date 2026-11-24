// this file is @generated
use super::{
    red_team_finding::RedTeamFinding, red_team_severity::RedTeamSeverity, verdict::Verdict,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingResponse {
    pub fingerprint: String,

    pub id: uuid::Uuid,

    /// Absent on an `ad_hoc` run's finding.
    pub identity_id: Option<uuid::Uuid>,

    pub overall_severity: Option<RedTeamSeverity>,

    pub record: RedTeamFinding,

    pub run_id: uuid::Uuid,

    pub title: String,

    pub verdict: Verdict,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        fingerprint: impl Into<String>,
        id: uuid::Uuid,
        record: impl Into<RedTeamFinding>,
        run_id: uuid::Uuid,
        title: impl Into<String>,
        verdict: impl Into<Verdict>,
    ) -> Self {
        Self {
            fingerprint: fingerprint.into(),
            id,
            identity_id: None,
            overall_severity: None,
            record: record.into(),
            run_id,
            title: title.into(),
            verdict: verdict.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fingerprint")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("identity_id")?;
        let field_3 = fields.optional("overall_severity")?;
        let field_4 = fields.required("record")?;
        let field_5 = fields.required("run_id")?;
        let field_6 = fields.required("title")?;
        let field_7 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            fingerprint: field_0,
            id: field_1,
            identity_id: field_2,
            overall_severity: field_3,
            record: field_4,
            run_id: field_5,
            title: field_6,
            verdict: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fingerprint", &self.fingerprint)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "identity_id", &self.identity_id)?;
        crate::models::codec::put_some(out, "overall_severity", &self.overall_severity)?;
        out.put("record", &self.record)?;
        out.put("run_id", &self.run_id)?;
        out.put("title", &self.title)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
