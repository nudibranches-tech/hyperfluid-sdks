// this file is @generated
use super::{red_team_profile::RedTeamProfile, workload_egress::WorkloadEgress};

/// `POST /runs`. `budget` and `model` take the platform default when absent.
#[derive(Clone, Debug, PartialEq)]
pub struct StartRedTeamRunRequest {
    /// Agent invocations. Absent: the profile's default.
    pub budget: Option<Option<i32>>,

    pub diff_base: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    /// The model the audit runs on. Absent: the environment's audit model,
    /// else the platform default. A model the `red_team_allowed_models` rule
    /// does not list is reached only while it is served in the cluster.
    pub model: Option<Option<String>>,

    pub profile: RedTeamProfile,

    /// A branch, tag or commit other than the tracked ref; needs the
    /// `red_team_branch_runs` rule. Absent: the tracked ref.
    pub r#ref: Option<Option<String>>,

    pub repository_id: uuid::Uuid,

    pub scope_paths: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StartRedTeamRunRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(profile: impl Into<RedTeamProfile>, repository_id: uuid::Uuid) -> Self {
        Self {
            budget: None,
            diff_base: None,
            egress: None,
            model: None,
            profile: profile.into(),
            r#ref: None,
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

    /// Sets `diff_base`.
    #[must_use]
    pub fn diff_base(mut self, diff_base: impl Into<String>) -> Self {
        self.diff_base = Some(Some(diff_base.into()));
        self
    }

    /// Sends `diff_base` as `null`, clearing it.
    #[must_use]
    pub fn clear_diff_base(mut self) -> Self {
        self.diff_base = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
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

    /// Sets `ref`.
    #[must_use]
    pub fn r#ref(mut self, r#ref: impl Into<String>) -> Self {
        self.r#ref = Some(Some(r#ref.into()));
        self
    }

    /// Sends `ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_ref(mut self) -> Self {
        self.r#ref = Some(None);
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

impl crate::models::codec::Decode for StartRedTeamRunRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("budget")?;
        let field_1 = fields.nullable("diff_base")?;
        let field_2 = fields.nullable("egress")?;
        let field_3 = fields.nullable("model")?;
        let field_4 = fields.required("profile")?;
        let field_5 = fields.nullable("ref")?;
        let field_6 = fields.required("repository_id")?;
        let field_7 = fields.nullable("scope_paths")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            diff_base: field_1,
            egress: field_2,
            model: field_3,
            profile: field_4,
            r#ref: field_5,
            repository_id: field_6,
            scope_paths: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StartRedTeamRunRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "budget", &self.budget)?;
        crate::models::codec::put_some(out, "diff_base", &self.diff_base)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("profile", &self.profile)?;
        crate::models::codec::put_some(out, "ref", &self.r#ref)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::put_some(out, "scope_paths", &self.scope_paths)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StartRedTeamRunRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StartRedTeamRunRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
