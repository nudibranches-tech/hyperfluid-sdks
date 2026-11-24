// this file is @generated
use super::red_team_triage_state::RedTeamTriageState;

/// `PUT /findings/{identity_id}/triage`.
#[derive(Clone, Debug, PartialEq)]
pub struct RedTeamTriageRequest {
    /// Required for `accepted_risk`, and only there: in the future, and at
    /// most `redTeam.maxRiskAcceptanceDays` away. The finding returns to
    /// `open` when it passes.
    pub accepted_until: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// Required for `accepted_risk` and `false_positive`; at most 2,000
    /// characters. Stored scrubbed of credential shapes.
    pub reason: Option<Option<String>>,

    pub state: RedTeamTriageState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamTriageRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<RedTeamTriageState>) -> Self {
        Self {
            accepted_until: None,
            reason: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `accepted_until`.
    #[must_use]
    pub fn accepted_until(
        mut self,
        accepted_until: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.accepted_until = Some(Some(accepted_until.into()));
        self
    }

    /// Sends `accepted_until` as `null`, clearing it.
    #[must_use]
    pub fn clear_accepted_until(mut self) -> Self {
        self.accepted_until = Some(None);
        self
    }

    /// Sets `reason`.
    #[must_use]
    pub fn reason(mut self, reason: impl Into<String>) -> Self {
        self.reason = Some(Some(reason.into()));
        self
    }

    /// Sends `reason` as `null`, clearing it.
    #[must_use]
    pub fn clear_reason(mut self) -> Self {
        self.reason = Some(None);
        self
    }
}

impl crate::models::codec::Decode for RedTeamTriageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("accepted_until")?;
        let field_1 = fields.nullable("reason")?;
        let field_2 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepted_until: field_0,
            reason: field_1,
            state: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamTriageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accepted_until", &self.accepted_until)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamTriageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamTriageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
