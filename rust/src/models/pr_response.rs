// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrResponse {
    /// Branch the changes were pushed to.
    pub branch: String,

    /// PR number, parsed from the URL (`…/pull/{number}`, `…/pulls/{number}`, or
    /// `…/-/merge_requests/{number}`, which on GitLab is the per-project `iid`).
    /// `None` when the forge answered with a URL in an unexpected shape.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub number: Option<i64>,

    /// PR state at creation time. Always `OPEN` for a freshly created PR; the
    /// live state is fetched separately via the PR list.
    pub state: String,

    /// Web URL of the pull request the pod opened, or of the merge request on
    /// GitLab.
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        state: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            branch: branch.into(),
            number: None,
            state: state.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
