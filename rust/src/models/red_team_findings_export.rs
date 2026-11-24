// this file is @generated
use super::{
    red_team_exported_run::RedTeamExportedRun, red_team_finding_response::RedTeamFindingResponse,
};

/// `GET …/export/findings`: every stored record of the run, the three
/// verdicts included, with the identity each tracked one is linked to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingsExport {
    pub findings: Vec<RedTeamFindingResponse>,

    /// Always `hyperfluid.red_team.findings`.
    pub format: String,

    /// The method (ADR-0066 Licence): the skill, its licence and commit.
    pub method: String,

    pub run: RedTeamExportedRun,

    /// The version of this format: 1.
    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingsExport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: Vec<RedTeamFindingResponse>,
        format: impl Into<String>,
        method: impl Into<String>,
        run: RedTeamExportedRun,
        version: i32,
    ) -> Self {
        Self {
            findings,
            format: format.into(),
            method: method.into(),
            run,
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingsExport {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("findings")?;
        let field_1 = fields.required("format")?;
        let field_2 = fields.required("method")?;
        let field_3 = fields.required("run")?;
        let field_4 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            findings: field_0,
            format: field_1,
            method: field_2,
            run: field_3,
            version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingsExport {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("findings", &self.findings)?;
        out.put("format", &self.format)?;
        out.put("method", &self.method)?;
        out.put("run", &self.run)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingsExport {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingsExport {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
