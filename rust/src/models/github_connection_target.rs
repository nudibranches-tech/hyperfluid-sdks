// this file is @generated
use serde::{Deserialize, Serialize};

use super::github_connection_target_kind::GithubConnectionTargetKind;

/// One place a stored `GithubConnection` can register a runner pool, as GitHub
/// itself reports it.
///
/// This is what makes the pool-create form self-filling: `login` is the value
/// `scope` needs, and `installation_id` is the number the user used to copy out
/// of an installation settings URL by hand.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GithubConnectionTarget {
    /// Whether the credential really carries runner-management rights here.
    ///
    /// For an App, derived from the installation's permissions
    /// (`organization_self_hosted_runners: write`, or the broader
    /// `administration: write`) — a `false` here is why a pool would otherwise
    /// come up and then fail to register. For a PAT this is `true` by
    /// assumption: GitHub does not report a token's scopes on these endpoints.
    pub can_manage_runners: bool,

    /// The App installation id backing this target. Always set for a
    /// `github_app` connection (and always the one the connection is pinned
    /// to); always `null` for a `pat` connection, which has no installation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub installation_id: Option<i64>,

    pub kind: GithubConnectionTargetKind,

    /// Organization or user login, e.g. `nudibranches-tech`. Validated against
    /// the GitHub login character set before being echoed.
    pub login: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionTarget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_manage_runners: bool,
        kind: GithubConnectionTargetKind,
        login: impl Into<String>,
    ) -> Self {
        Self {
            can_manage_runners,
            installation_id: None,
            kind,
            login: login.into(),
            extra: serde_json::Map::new(),
        }
    }
}
