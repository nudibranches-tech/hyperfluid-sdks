// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    github_runner_egress_mode_dto::GithubRunnerEgressModeDto,
    github_runner_status_response::GithubRunnerStatusResponse, runner_flavor_dto::RunnerFlavorDto,
    runner_resources_dto::RunnerResourcesDto,
};

/// Response DTO for a `GithubRunner` pool CR, including live status for
/// polling in the UI.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GithubRunnerResponse {
    /// Leaf name of the `GithubConnection` backing this pool.
    pub connection: String,

    pub egress_mode: GithubRunnerEgressModeDto,

    /// Destinations allowed for this pool ON TOP of the mandatory GitHub
    /// Actions / registry preset every runner gets — the user-editable half of
    /// the pool's egress policy.
    ///
    /// Returned so a client can APPEND to it. Without it the only safe edit is
    /// to replace the whole list, which means the user has to retype every
    /// entry to add one — and makes the "allow this blocked destination"
    /// action on the pool's network tab impossible to write correctly.
    /// `null` when the pool has no extras, which is how it is stored.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub extra_egress_fqdns: Option<Vec<String>>,

    pub flavor: RunnerFlavorDto,

    /// GitHub config URL the scale set registers against
    /// (`https://github.com/<org>` or `https://github.com/<owner>/<repo>`).
    pub github_config_url: String,

    pub harbor_id: uuid::Uuid,

    pub max_runners: i32,

    pub min_runners: i32,

    /// CR `metadata.name`. The `runs-on:` target is
    /// `status.runner_scale_set_name`, which the operator derives from this.
    pub name: String,

    pub organization_id: uuid::Uuid,

    pub resources: RunnerResourcesDto,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_group: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_image: Option<String>,

    /// The `runs-on:` name this pool was explicitly given, or `null` when it
    /// uses the derived one. This is the *configured* value — what a form
    /// should round-trip; the name actually registered with GitHub is
    /// `status.runner_scale_set_name`, which is set either way and is what a
    /// workflow must use.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runs_on: Option<String>,

    pub status: GithubRunnerStatusResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection: impl Into<String>,
        egress_mode: GithubRunnerEgressModeDto,
        flavor: RunnerFlavorDto,
        github_config_url: impl Into<String>,
        harbor_id: uuid::Uuid,
        max_runners: i32,
        min_runners: i32,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        resources: RunnerResourcesDto,
        status: GithubRunnerStatusResponse,
    ) -> Self {
        Self {
            connection: connection.into(),
            egress_mode,
            extra_egress_fqdns: None,
            flavor,
            github_config_url: github_config_url.into(),
            harbor_id,
            max_runners,
            min_runners,
            name: name.into(),
            organization_id,
            resources,
            runner_group: None,
            runner_image: None,
            runs_on: None,
            status,
            extra: serde_json::Map::new(),
        }
    }
}
