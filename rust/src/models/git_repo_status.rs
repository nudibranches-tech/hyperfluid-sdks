// this file is @generated
use serde::{Deserialize, Serialize};

/// A workstation repository with the live state of its clone. This is what the
/// Source Control panel's repo switcher renders: one entry per repo, each with
/// enough state to show a badge without a round-trip per repo.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GitRepoStatus {
    /// Current branch. Empty when not cloned.
    pub branch: String,

    /// False when the directory is not (yet) a git clone in the pod: the
    /// workstation was just created, the clone failed, or the repo was added
    /// while the pod was down.
    pub cloned: bool,

    /// Clone directory under `/workspace` — the value to pass back as `repo`.
    pub dir: String,

    /// Whether the working tree has uncommitted changes.
    pub dirty: bool,

    /// `null` for the primary repository, which cannot be removed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<uuid::Uuid>,

    pub is_primary: bool,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitRepoStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        cloned: bool,
        dir: impl Into<String>,
        dirty: bool,
        is_primary: bool,
        url: impl Into<String>,
    ) -> Self {
        Self {
            branch: branch.into(),
            cloned,
            dir: dir.into(),
            dirty,
            id: None,
            is_primary,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
