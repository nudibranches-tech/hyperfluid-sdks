// this file is @generated

/// Audit payload for a member's triage of a Red Team finding (ADR-0066 S6).
/// Ids, states and the acceptance date only: never the finding's text, and
/// never the member's reason (the module's triage trail holds it).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingTriagedLog {
    pub accepted_until: Option<chrono::DateTime<chrono::Utc>>,

    /// `open`, `accepted_risk`, `fixed` or `false_positive`.
    pub from_state: String,

    pub harbor_id: uuid::Uuid,

    /// The finding identity (`red_team_finding_identities.id`).
    pub identity_id: uuid::Uuid,

    /// Present on an owner validation: `true` recorded, `false` withdrawn.
    pub owner_validated: Option<bool>,

    pub repository_id: uuid::Uuid,

    pub to_state: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingTriagedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from_state: impl Into<String>,
        harbor_id: uuid::Uuid,
        identity_id: uuid::Uuid,
        repository_id: uuid::Uuid,
        to_state: impl Into<String>,
    ) -> Self {
        Self {
            accepted_until: None,
            from_state: from_state.into(),
            harbor_id,
            identity_id,
            owner_validated: None,
            repository_id,
            to_state: to_state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingTriagedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accepted_until")?;
        let field_1 = fields.required("from_state")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("identity_id")?;
        let field_4 = fields.optional("owner_validated")?;
        let field_5 = fields.required("repository_id")?;
        let field_6 = fields.required("to_state")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepted_until: field_0,
            from_state: field_1,
            harbor_id: field_2,
            identity_id: field_3,
            owner_validated: field_4,
            repository_id: field_5,
            to_state: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingTriagedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accepted_until", &self.accepted_until)?;
        out.put("from_state", &self.from_state)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("identity_id", &self.identity_id)?;
        crate::models::codec::put_some(out, "owner_validated", &self.owner_validated)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("to_state", &self.to_state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingTriagedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingTriagedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
