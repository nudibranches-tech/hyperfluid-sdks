// this file is @generated
use super::red_team_profile::RedTeamProfile;

/// `PUT …/schedules/{schedule_id}`: the whole definition, replaced.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdateRedTeamScheduleRequest {
    pub budget: Option<Option<i32>>,

    pub cron: String,

    /// Enabling clears the last refusal and needs the
    /// `red_team_scheduled_runs` rule.
    pub enabled: bool,

    /// The schedule's `updated_at` as the caller read it. When given, the
    /// replace is refused with 409 if the schedule changed since (a fire
    /// disabled it or recorded a refusal, another manager edited it), so a
    /// replace built from an earlier read never silently undoes it. Absent:
    /// replace whatever is stored.
    pub expected_updated_at: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// Absent: the platform default (a replace, so absent clears a model).
    pub model: Option<Option<String>>,

    pub profile: RedTeamProfile,

    pub scope_paths: Option<Option<Vec<String>>>,

    /// Makes the caller the owner: how a manager takes over a schedule whose
    /// owner lost the permission.
    pub take_ownership: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateRedTeamScheduleRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cron: impl Into<String>, enabled: bool, profile: impl Into<RedTeamProfile>) -> Self {
        Self {
            budget: None,
            cron: cron.into(),
            enabled,
            expected_updated_at: None,
            model: None,
            profile: profile.into(),
            scope_paths: None,
            take_ownership: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `budget`.
    #[must_use]
    pub fn budget(mut self, budget: impl Into<i32>) -> Self {
        self.budget = Some(Some(budget.into()));
        self
    }

    /// Sends `budget` as `null`, clearing it.
    #[must_use]
    pub fn clear_budget(mut self) -> Self {
        self.budget = Some(None);
        self
    }

    /// Sets `expected_updated_at`.
    #[must_use]
    pub fn expected_updated_at(
        mut self,
        expected_updated_at: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.expected_updated_at = Some(Some(expected_updated_at.into()));
        self
    }

    /// Sends `expected_updated_at` as `null`, clearing it.
    #[must_use]
    pub fn clear_expected_updated_at(mut self) -> Self {
        self.expected_updated_at = Some(None);
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }

    /// Sets `scope_paths`.
    #[must_use]
    pub fn scope_paths(mut self, scope_paths: impl Into<Vec<String>>) -> Self {
        self.scope_paths = Some(Some(scope_paths.into()));
        self
    }

    /// Sends `scope_paths` as `null`, clearing it.
    #[must_use]
    pub fn clear_scope_paths(mut self) -> Self {
        self.scope_paths = Some(None);
        self
    }

    /// Sets `take_ownership`.
    #[must_use]
    pub fn take_ownership(mut self, take_ownership: impl Into<bool>) -> Self {
        self.take_ownership = Some(take_ownership.into());
        self
    }
}

impl crate::models::codec::Decode for UpdateRedTeamScheduleRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("budget")?;
        let field_1 = fields.required("cron")?;
        let field_2 = fields.required("enabled")?;
        let field_3 = fields.nullable("expected_updated_at")?;
        let field_4 = fields.nullable("model")?;
        let field_5 = fields.required("profile")?;
        let field_6 = fields.nullable("scope_paths")?;
        let field_7 = fields.optional("take_ownership")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            cron: field_1,
            enabled: field_2,
            expected_updated_at: field_3,
            model: field_4,
            profile: field_5,
            scope_paths: field_6,
            take_ownership: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateRedTeamScheduleRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "budget", &self.budget)?;
        out.put("cron", &self.cron)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "expected_updated_at", &self.expected_updated_at)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("profile", &self.profile)?;
        crate::models::codec::put_some(out, "scope_paths", &self.scope_paths)?;
        crate::models::codec::put_some(out, "take_ownership", &self.take_ownership)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateRedTeamScheduleRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateRedTeamScheduleRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
