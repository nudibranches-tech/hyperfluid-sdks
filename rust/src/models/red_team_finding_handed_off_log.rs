// this file is @generated

/// Audit payload for a Red Team finding handed to a coding agent in the
/// caller's workstation (ADR-0066 S10). Ids only: never the finding's text,
/// never the prompt. The actor is the enclosing request's `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingHandedOffLog {
    /// The Code session started from the finding.
    pub code_session_id: Option<uuid::Uuid>,

    /// The record (`red_team_findings.id`).
    pub finding_id: uuid::Uuid,

    pub harbor_id: uuid::Uuid,

    /// Its identity, absent on an ad hoc run's record.
    pub identity_id: Option<uuid::Uuid>,

    pub repository_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    /// The caller's workstation the prompt was placed in.
    pub workstation_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingHandedOffLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        finding_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> Self {
        Self {
            code_session_id: None,
            finding_id,
            harbor_id,
            identity_id: None,
            repository_id,
            run_id,
            workstation_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingHandedOffLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("code_session_id")?;
        let field_1 = fields.required("finding_id")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.optional("identity_id")?;
        let field_4 = fields.required("repository_id")?;
        let field_5 = fields.required("run_id")?;
        let field_6 = fields.optional("workstation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            code_session_id: field_0,
            finding_id: field_1,
            harbor_id: field_2,
            identity_id: field_3,
            repository_id: field_4,
            run_id: field_5,
            workstation_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingHandedOffLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "code_session_id", &self.code_session_id)?;
        out.put("finding_id", &self.finding_id)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "identity_id", &self.identity_id)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::put_some(out, "workstation_id", &self.workstation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingHandedOffLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingHandedOffLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
