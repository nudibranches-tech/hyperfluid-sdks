// this file is @generated
use super::{
    github_runner_scope::GithubRunnerScope, runner_flavor_dto::RunnerFlavorDto,
    workload_egress::WorkloadEgress,
};

/// Request body for creating a pool of GitHub runners.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateGithubRunnerRequest {
    /// Name of the `GithubConnection` holding the credential (as returned by
    /// the connections API — the leaf name, not the full secret path).
    pub connection: String,

    pub egress: Option<Option<WorkloadEgress>>,

    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// Ceiling on concurrent runners. Defaults to 3.
    pub max_runners: Option<Option<i32>>,

    /// Warm runners kept idle. Defaults to 0 (scale-to-zero).
    pub min_runners: Option<Option<i32>>,

    /// Pool name — must be a valid DNS-1123 label, at most 45 characters
    /// (GitHub's runner scale-set name limit). The value workflows put in
    /// `runs-on:` is the registered scale-set name the platform derives from
    /// it and reports back as `status.runner_scale_set_name`.
    pub name: String,

    /// GitHub runner group (org scope only). Defaults to GitHub's default group.
    pub runner_group: Option<Option<String>>,

    /// Runner container image override. Defaults to the platform-pinned
    /// `ghcr.io/actions/actions-runner` release.
    pub runner_image: Option<Option<String>>,

    /// The name this pool registers under with GitHub — **the value workflows
    /// put in `runs-on:`**, and the only thing GitHub schedules a job on for a
    /// runner scale set.
    pub runs_on: Option<Option<String>>,

    pub scope: GithubRunnerScope,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGithubRunnerRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection: impl Into<String>,
        name: impl Into<String>,
        scope: impl Into<GithubRunnerScope>,
    ) -> Self {
        Self {
            connection: connection.into(),
            egress: None,
            flavor: None,
            max_runners: None,
            min_runners: None,
            name: name.into(),
            runner_group: None,
            runner_image: None,
            runs_on: None,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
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

    /// Sets `flavor`.
    #[must_use]
    pub fn flavor(mut self, flavor: impl Into<RunnerFlavorDto>) -> Self {
        self.flavor = Some(Some(flavor.into()));
        self
    }

    /// Sends `flavor` as `null`, clearing it.
    #[must_use]
    pub fn clear_flavor(mut self) -> Self {
        self.flavor = Some(None);
        self
    }

    /// Sets `max_runners`.
    #[must_use]
    pub fn max_runners(mut self, max_runners: impl Into<i32>) -> Self {
        self.max_runners = Some(Some(max_runners.into()));
        self
    }

    /// Sends `max_runners` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_runners(mut self) -> Self {
        self.max_runners = Some(None);
        self
    }

    /// Sets `min_runners`.
    #[must_use]
    pub fn min_runners(mut self, min_runners: impl Into<i32>) -> Self {
        self.min_runners = Some(Some(min_runners.into()));
        self
    }

    /// Sends `min_runners` as `null`, clearing it.
    #[must_use]
    pub fn clear_min_runners(mut self) -> Self {
        self.min_runners = Some(None);
        self
    }

    /// Sets `runner_group`.
    #[must_use]
    pub fn runner_group(mut self, runner_group: impl Into<String>) -> Self {
        self.runner_group = Some(Some(runner_group.into()));
        self
    }

    /// Sends `runner_group` as `null`, clearing it.
    #[must_use]
    pub fn clear_runner_group(mut self) -> Self {
        self.runner_group = Some(None);
        self
    }

    /// Sets `runner_image`.
    #[must_use]
    pub fn runner_image(mut self, runner_image: impl Into<String>) -> Self {
        self.runner_image = Some(Some(runner_image.into()));
        self
    }

    /// Sends `runner_image` as `null`, clearing it.
    #[must_use]
    pub fn clear_runner_image(mut self) -> Self {
        self.runner_image = Some(None);
        self
    }

    /// Sets `runs_on`.
    #[must_use]
    pub fn runs_on(mut self, runs_on: impl Into<String>) -> Self {
        self.runs_on = Some(Some(runs_on.into()));
        self
    }

    /// Sends `runs_on` as `null`, clearing it.
    #[must_use]
    pub fn clear_runs_on(mut self) -> Self {
        self.runs_on = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateGithubRunnerRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connection")?;
        let field_1 = fields.nullable("egress")?;
        let field_2 = fields.nullable("flavor")?;
        let field_3 = fields.nullable("max_runners")?;
        let field_4 = fields.nullable("min_runners")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.nullable("runner_group")?;
        let field_7 = fields.nullable("runner_image")?;
        let field_8 = fields.nullable("runs_on")?;
        let field_9 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            egress: field_1,
            flavor: field_2,
            max_runners: field_3,
            min_runners: field_4,
            name: field_5,
            runner_group: field_6,
            runner_image: field_7,
            runs_on: field_8,
            scope: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateGithubRunnerRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connection", &self.connection)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "flavor", &self.flavor)?;
        crate::models::codec::put_some(out, "max_runners", &self.max_runners)?;
        crate::models::codec::put_some(out, "min_runners", &self.min_runners)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "runner_group", &self.runner_group)?;
        crate::models::codec::put_some(out, "runner_image", &self.runner_image)?;
        crate::models::codec::put_some(out, "runs_on", &self.runs_on)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateGithubRunnerRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateGithubRunnerRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
