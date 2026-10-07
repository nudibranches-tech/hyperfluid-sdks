// this file is @generated
use serde::{Deserialize, Serialize};

/// Projection of a Hyperfluid CRD's `.status` subresource, suitable for
/// surfacing in list endpoints so the UI can render a live status badge
/// without having to call kube-apiserver itself.
///
/// - For `TrinoSchema`: `phase` + `message` are populated; drift fields
///   stay empty.
/// - For `TrinoTable`: all four fields are meaningful — `missing_columns`
///   and `extra_columns` come from the reconciler's drift detection.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CrdStatusSnapshot {
    /// Columns present in Trino but not declared in the CRD spec. The
    /// reconciler never drops these automatically. Empty for schemas.
    #[serde(rename = "extraColumns", skip_serializing_if = "Option::is_none")]
    pub extra_columns: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Columns declared in the CRD spec but absent from the actual Trino
    /// table (subject to opt-in migration). Empty for schemas.
    #[serde(rename = "missingColumns", skip_serializing_if = "Option::is_none")]
    pub missing_columns: Option<Vec<String>>,

    /// `Pending` / `Ready` / `Drifted` / `Failed` / `Terminating`.
    /// Stringly-typed because `TrinoSchema` and `TrinoTable` don't share
    /// the same phase enum (Drifted is Table-only).
    pub phase: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdStatusSnapshot {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>) -> Self {
        Self {
            extra_columns: None,
            message: None,
            missing_columns: None,
            phase: phase.into(),
            extra: serde_json::Map::new(),
        }
    }
}
