// this file is @generated
use super::{
    github_runner_egress_mode_dto::GithubRunnerEgressModeDto,
    github_runner_scope::GithubRunnerScope, runner_flavor_dto::RunnerFlavorDto,
};

/// Request body for creating a `GithubRunner` pool CR.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateGithubRunnerRequest {
    /// Name of the `GithubConnection` holding the credential (as returned by
    /// the connections API — the leaf name, not the full secret path).
    pub connection: String,

    pub egress_mode: Option<Option<GithubRunnerEgressModeDto>>,

    /// Extra destinations the pool's network policy allows egress to, beyond
    /// the built-in GitHub Actions preset. `host` opens 443/TCP; `host:port`
    /// opens that port instead (`deb.debian.org:80`,
    /// `registry.corp.example:5000`).
    pub extra_egress_fqdns: Option<Option<Vec<String>>>,

    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// Ceiling on concurrent runners. Defaults to 3.
    pub max_runners: Option<Option<i32>>,

    /// Warm runners kept idle. Defaults to 0 (scale-to-zero).
    pub min_runners: Option<Option<i32>>,

    /// Pool name — must be a valid DNS-1123 label, at most 45 characters
    /// (GitHub's runner scale-set name limit). The value workflows put in
    /// `runs-on:` is the registered scale-set name the operator derives from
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
    ///
    /// Absent (or empty) keeps the name Hyperfluid derives, `<name>-<digest>`,
    /// which is unique across the GitHub org by construction. Setting it
    /// trades that for a name you choose (`ubuntu-latest`,
    /// `hyperfluid-linux-l`, …); the request is rejected with a 409 if another
    /// pool on the same GitHub target and runner group already claims it.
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
            egress_mode: None,
            extra_egress_fqdns: None,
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

    /// Sets `egress_mode`.
    #[must_use]
    pub fn egress_mode(mut self, egress_mode: impl Into<GithubRunnerEgressModeDto>) -> Self {
        self.egress_mode = Some(Some(egress_mode.into()));
        self
    }

    /// Sends `egress_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress_mode(mut self) -> Self {
        self.egress_mode = Some(None);
        self
    }

    /// Sets `extra_egress_fqdns`.
    #[must_use]
    pub fn extra_egress_fqdns(mut self, extra_egress_fqdns: impl Into<Vec<String>>) -> Self {
        self.extra_egress_fqdns = Some(Some(extra_egress_fqdns.into()));
        self
    }

    /// Sends `extra_egress_fqdns` as `null`, clearing it.
    #[must_use]
    pub fn clear_extra_egress_fqdns(mut self) -> Self {
        self.extra_egress_fqdns = Some(None);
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
        let field_1 = fields.nullable("egress_mode")?;
        let field_2 = fields.nullable("extra_egress_fqdns")?;
        let field_3 = fields.nullable("flavor")?;
        let field_4 = fields.nullable("max_runners")?;
        let field_5 = fields.nullable("min_runners")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.nullable("runner_group")?;
        let field_8 = fields.nullable("runner_image")?;
        let field_9 = fields.nullable("runs_on")?;
        let field_10 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            egress_mode: field_1,
            extra_egress_fqdns: field_2,
            flavor: field_3,
            max_runners: field_4,
            min_runners: field_5,
            name: field_6,
            runner_group: field_7,
            runner_image: field_8,
            runs_on: field_9,
            scope: field_10,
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
        crate::models::codec::put_some(out, "egress_mode", &self.egress_mode)?;
        crate::models::codec::put_some(out, "extra_egress_fqdns", &self.extra_egress_fqdns)?;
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
