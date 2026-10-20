// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    github_runner_egress_mode_dto::GithubRunnerEgressModeDto,
    github_runner_scope::GithubRunnerScope, runner_flavor_dto::RunnerFlavorDto,
};

/// Request body for editing a `GithubRunner` pool in place.
///
/// **Every field is optional and absent means unchanged** — this is a partial
/// update, applied to the live CR spec as a JSON merge patch, not a replace.
/// A field that is present is validated exactly as it would be on create, and
/// the *merged* result is re-checked against every create-time rule (sizing
/// ceiling, `min <= max`, image shape, FQDN sanitation, connection exists).
///
/// [`scope`](Self::scope) is accepted only so a scope change can be refused
/// with an explanation: the scope is what the runner scale set is registered
/// under on GitHub, and moving it means deregistering and re-registering —
/// delete and recreate the pool instead.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateGithubRunnerRequest {
    /// Move the pool to a different `GithubConnection` — the leaf name, same
    /// value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
    /// rotated credential without deregistering the scale set. The new
    /// connection must point at the same GitHub host as the current one.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub connection: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub egress_mode: Option<Option<GithubRunnerEgressModeDto>>,

    /// Replacement egress allow-list (it replaces the previous one wholesale,
    /// it is not merged entry by entry). Send `[]` to keep only the built-in
    /// GitHub Actions preset. Entries are `host` (443/TCP) or `host:port`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub extra_egress_fqdns: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// New concurrency ceiling. Live resize, same as `min_runners`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub max_runners: Option<Option<i32>>,

    /// New warm-runner floor. Live resize — ARC changes the target without
    /// recreating pods.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub min_runners: Option<Option<i32>>,

    /// New GitHub runner group (org scope only). Send `""` to fall back to
    /// GitHub's default group.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub runner_group: Option<Option<String>>,

    /// New runner container image. Rolls the runner template, same as
    /// `flavor`. Send `""` to go back to the platform-pinned default.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub runner_image: Option<Option<String>>,

    /// New `runs-on:` name. Send `""` to go back to the name Hyperfluid
    /// derives from the pool name.
    ///
    /// Unlike every other field here this one is **not** transparent to
    /// running workflows: the scale set is deregistered and registered again
    /// under the new name, so a workflow still saying `runs-on: <old name>`
    /// queues until it is edited.
    ///
    /// It is also the only edit with downtime. GitHub will not move a
    /// registration's runner label in place, so the `AutoscalingRunnerSet` is
    /// deleted and re-applied (under its unchanged Kubernetes name). ARC
    /// drains in-flight runners first — no job is killed — but the pool
    /// accepts nothing until the new registration is live. `status.message`
    /// names the old value to keep using meanwhile.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub runs_on: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub scope: Option<Option<GithubRunnerScope>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateGithubRunnerRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            connection: None,
            egress_mode: None,
            extra_egress_fqdns: None,
            flavor: None,
            max_runners: None,
            min_runners: None,
            runner_group: None,
            runner_image: None,
            runs_on: None,
            scope: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `connection`.
    #[must_use]
    pub fn connection(mut self, connection: impl Into<String>) -> Self {
        self.connection = Some(Some(connection.into()));
        self
    }

    /// Sends `connection` as `null`, clearing it.
    #[must_use]
    pub fn clear_connection(mut self) -> Self {
        self.connection = Some(None);
        self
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

    /// Sets `scope`.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<GithubRunnerScope>) -> Self {
        self.scope = Some(Some(scope.into()));
        self
    }

    /// Sends `scope` as `null`, clearing it.
    #[must_use]
    pub fn clear_scope(mut self) -> Self {
        self.scope = Some(None);
        self
    }
}
