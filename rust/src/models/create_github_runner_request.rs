// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    github_runner_egress_mode_dto::GithubRunnerEgressModeDto,
    github_runner_scope::GithubRunnerScope, runner_flavor_dto::RunnerFlavorDto,
};

/// Request body for creating a `GithubRunner` pool CR.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateGithubRunnerRequest {
    /// Name of the `GithubConnection` holding the credential (as returned by
    /// the connections API — the leaf name, not the full secret path).
    pub connection: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress_mode: Option<GithubRunnerEgressModeDto>,

    /// Extra destinations the pool's network policy allows egress to, beyond
    /// the built-in GitHub Actions preset. `host` opens 443/TCP; `host:port`
    /// opens that port instead (`deb.debian.org:80`,
    /// `registry.corp.example:5000`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub extra_egress_fqdns: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub flavor: Option<RunnerFlavorDto>,

    /// Ceiling on concurrent runners. Defaults to 3.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_runners: Option<i32>,

    /// Warm runners kept idle. Defaults to 0 (scale-to-zero).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min_runners: Option<i32>,

    /// Pool name — must be a valid DNS-1123 label, at most 45 characters
    /// (GitHub's runner scale-set name limit). The value workflows put in
    /// `runs-on:` is the registered scale-set name the operator derives from
    /// it and reports back as `status.runner_scale_set_name`.
    pub name: String,

    /// GitHub runner group (org scope only). Defaults to GitHub's default group.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_group: Option<String>,

    /// Runner container image override. Defaults to the platform-pinned
    /// `ghcr.io/actions/actions-runner` release.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_image: Option<String>,

    /// The name this pool registers under with GitHub — **the value workflows
    /// put in `runs-on:`**, and the only thing GitHub schedules a job on for a
    /// runner scale set.
    ///
    /// Absent (or empty) keeps the name Hyperfluid derives, `<name>-<digest>`,
    /// which is unique across the GitHub org by construction. Setting it
    /// trades that for a name you choose (`ubuntu-latest`,
    /// `hyperfluid-linux-l`, …); the request is rejected with a 409 if another
    /// pool on the same GitHub target and runner group already claims it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runs_on: Option<String>,

    pub scope: GithubRunnerScope,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGithubRunnerRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection: impl Into<String>,
        name: impl Into<String>,
        scope: GithubRunnerScope,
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
            scope,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `egress_mode`.
    #[must_use]
    pub fn egress_mode(mut self, egress_mode: impl Into<GithubRunnerEgressModeDto>) -> Self {
        self.egress_mode = Some(egress_mode.into());
        self
    }

    /// Sets `extra_egress_fqdns`.
    #[must_use]
    pub fn extra_egress_fqdns(mut self, extra_egress_fqdns: impl Into<Vec<String>>) -> Self {
        self.extra_egress_fqdns = Some(extra_egress_fqdns.into());
        self
    }

    /// Sets `flavor`.
    #[must_use]
    pub fn flavor(mut self, flavor: impl Into<RunnerFlavorDto>) -> Self {
        self.flavor = Some(flavor.into());
        self
    }

    /// Sets `max_runners`.
    #[must_use]
    pub fn max_runners(mut self, max_runners: impl Into<i32>) -> Self {
        self.max_runners = Some(max_runners.into());
        self
    }

    /// Sets `min_runners`.
    #[must_use]
    pub fn min_runners(mut self, min_runners: impl Into<i32>) -> Self {
        self.min_runners = Some(min_runners.into());
        self
    }

    /// Sets `runner_group`.
    #[must_use]
    pub fn runner_group(mut self, runner_group: impl Into<String>) -> Self {
        self.runner_group = Some(runner_group.into());
        self
    }

    /// Sets `runner_image`.
    #[must_use]
    pub fn runner_image(mut self, runner_image: impl Into<String>) -> Self {
        self.runner_image = Some(runner_image.into());
        self
    }

    /// Sets `runs_on`.
    #[must_use]
    pub fn runs_on(mut self, runs_on: impl Into<String>) -> Self {
        self.runs_on = Some(runs_on.into());
        self
    }
}
