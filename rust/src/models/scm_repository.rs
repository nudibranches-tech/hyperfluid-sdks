// this file is @generated
use serde::{Deserialize, Serialize};

/// A repository the user can pick to clone into a dev-workstation.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ScmRepository {
    /// HTTPS clone URL, ready to use as the workstation's `repo_url`. Built
    /// server-side from an origin the console validated — github.com for a
    /// GitHub credential, the credential's own instance for GitLab — because a
    /// self-managed GitLab is only knowable from the credential, and because
    /// this string decides what a workstation fetches and offers its token to.
    pub clone_url: String,

    /// Default branch — pre-fills the branch picker as a sensible starting point.
    pub default_branch: String,

    /// Short description for the picker subtitle, if the SCM has one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Canonical path identifier: `owner/name` on GitHub, and the full
    /// `group/subgroup/project` path on GitLab, where namespaces nest. Pass it
    /// back verbatim as the `repo` parameter of the branches endpoint.
    pub full_name: String,

    /// Browsable URL on the forge the credential points at, behind the picker's
    /// open-in-a-new-tab link.
    pub html_url: String,

    pub private: bool,

    /// ISO-8601 timestamp of the last push, used to sort and label the picker
    /// rows ("Updated 3 days ago").
    pub updated_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmRepository {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clone_url: impl Into<String>,
        default_branch: impl Into<String>,
        full_name: impl Into<String>,
        html_url: impl Into<String>,
        private: bool,
        updated_at: impl Into<String>,
    ) -> Self {
        Self {
            clone_url: clone_url.into(),
            default_branch: default_branch.into(),
            description: None,
            full_name: full_name.into(),
            html_url: html_url.into(),
            private,
            updated_at: updated_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}
