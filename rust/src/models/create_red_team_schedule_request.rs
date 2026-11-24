// this file is @generated
use super::red_team_profile::RedTeamProfile;

/// `POST …/schedules`. The caller becomes the schedule's owner: its runs are
/// attributed to them, and it stops when they lose `red_team:manage`.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateRedTeamScheduleRequest {
    /// Agent invocations per run. Absent: the profile's default, resolved
    /// when each run is reconciled.
    pub budget: Option<Option<i32>>,

    /// Five fields (minute hour day-of-month month day-of-week, Sunday 0) or
    /// `@hourly`, `@daily`, `@weekly`, `@monthly`; at most once an hour. UTC.
    pub cron: String,

    /// The model each run requests, one the `red_team_allowed_models` rule
    /// lists (checked now and at every fire). Absent: the platform default,
    /// resolved when each run is reconciled.
    pub model: Option<Option<String>>,

    pub profile: RedTeamProfile,

    pub repository_id: uuid::Uuid,

    pub scope_paths: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateRedTeamScheduleRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cron: impl Into<String>,
        profile: impl Into<RedTeamProfile>,
        repository_id: uuid::Uuid,
    ) -> Self {
        Self {
            budget: None,
            cron: cron.into(),
            model: None,
            profile: profile.into(),
            repository_id,
            scope_paths: None,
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
}

impl crate::models::codec::Decode for CreateRedTeamScheduleRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("budget")?;
        let field_1 = fields.required("cron")?;
        let field_2 = fields.nullable("model")?;
        let field_3 = fields.required("profile")?;
        let field_4 = fields.required("repository_id")?;
        let field_5 = fields.nullable("scope_paths")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            cron: field_1,
            model: field_2,
            profile: field_3,
            repository_id: field_4,
            scope_paths: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateRedTeamScheduleRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "budget", &self.budget)?;
        out.put("cron", &self.cron)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("profile", &self.profile)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::put_some(out, "scope_paths", &self.scope_paths)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateRedTeamScheduleRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateRedTeamScheduleRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
