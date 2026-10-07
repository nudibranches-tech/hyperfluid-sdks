// this file is @generated
use serde::{Deserialize, Serialize};

/// Any ArgoCD/Flux/Helm marker detected. Deleting here is almost
/// always pointless — the GitOps reconciler will recreate the CRD
/// on its next sync.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CrdOwnerGitopsVariant {
    pub kind: String,

    /// Best-effort app / release identifier (ArgoCD app name, Helm
    /// release name, Flux kustomization). `None` if the marker is a
    /// bare `managed-by` label without a qualifying annotation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reference: Option<String>,

    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerGitopsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tool: impl Into<String>) -> Self {
        Self {
            kind: "gitops".into(),
            reference: None,
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}
