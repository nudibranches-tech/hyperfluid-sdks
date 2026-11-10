// this file is @generated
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
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateGithubRunnerRequest {
    /// Move the pool to a different `GithubConnection` — the leaf name, same
    /// value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
    /// rotated credential without deregistering the scale set. The new
    /// connection must point at the same GitHub host as the current one.
    pub connection: Option<Option<String>>,

    pub egress_mode: Option<Option<GithubRunnerEgressModeDto>>,

    /// Replacement egress allow-list (it replaces the previous one wholesale,
    /// it is not merged entry by entry). Send `[]` to keep only the built-in
    /// GitHub Actions preset. Entries are `host` (443/TCP) or `host:port`.
    pub extra_egress_fqdns: Option<Option<Vec<String>>>,

    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// New concurrency ceiling. Live resize, same as `min_runners`.
    pub max_runners: Option<Option<i32>>,

    /// New warm-runner floor. Live resize — ARC changes the target without
    /// recreating pods.
    pub min_runners: Option<Option<i32>>,

    /// New GitHub runner group (org scope only). Send `""` to fall back to
    /// GitHub's default group.
    pub runner_group: Option<Option<String>>,

    /// New runner container image. Rolls the runner template, same as
    /// `flavor`. Send `""` to go back to the platform-pinned default.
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
    pub runs_on: Option<Option<String>>,

    pub scope: Option<Option<GithubRunnerScope>>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for UpdateGithubRunnerRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("connection")?;
        let field_1 = fields.nullable("egress_mode")?;
        let field_2 = fields.nullable("extra_egress_fqdns")?;
        let field_3 = fields.nullable("flavor")?;
        let field_4 = fields.nullable("max_runners")?;
        let field_5 = fields.nullable("min_runners")?;
        let field_6 = fields.nullable("runner_group")?;
        let field_7 = fields.nullable("runner_image")?;
        let field_8 = fields.nullable("runs_on")?;
        let field_9 = fields.nullable("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            egress_mode: field_1,
            extra_egress_fqdns: field_2,
            flavor: field_3,
            max_runners: field_4,
            min_runners: field_5,
            runner_group: field_6,
            runner_image: field_7,
            runs_on: field_8,
            scope: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateGithubRunnerRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "connection", &self.connection)?;
        crate::models::codec::put_some(out, "egress_mode", &self.egress_mode)?;
        crate::models::codec::put_some(out, "extra_egress_fqdns", &self.extra_egress_fqdns)?;
        crate::models::codec::put_some(out, "flavor", &self.flavor)?;
        crate::models::codec::put_some(out, "max_runners", &self.max_runners)?;
        crate::models::codec::put_some(out, "min_runners", &self.min_runners)?;
        crate::models::codec::put_some(out, "runner_group", &self.runner_group)?;
        crate::models::codec::put_some(out, "runner_image", &self.runner_image)?;
        crate::models::codec::put_some(out, "runs_on", &self.runs_on)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateGithubRunnerRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateGithubRunnerRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
