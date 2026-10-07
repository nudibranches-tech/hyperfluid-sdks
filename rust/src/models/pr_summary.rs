// this file is @generated
use serde::{Deserialize, Serialize};

use super::pr_checks::PrChecks;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrSummary {
    pub checks: PrChecks,

    /// Whether this PR was opened from a Hyperfluid workstation (branch prefix
    /// `hf/`), so the UI can surface "your" PRs first.
    pub from_workstation: bool,

    /// Source branch (`headRefName`).
    pub head_ref: String,

    pub number: i64,

    /// `OPEN`, `MERGED`, or `CLOSED`: GitHub's uppercase state, which the other
    /// providers' arms map onto so the UI reads one vocabulary. A GitLab merge
    /// request GitLab is merging right now (`locked`) reports `OPEN`.
    pub state: String,

    pub title: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        checks: PrChecks,
        from_workstation: bool,
        head_ref: impl Into<String>,
        number: i64,
        state: impl Into<String>,
        title: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            checks,
            from_workstation,
            head_ref: head_ref.into(),
            number,
            state: state.into(),
            title: title.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
