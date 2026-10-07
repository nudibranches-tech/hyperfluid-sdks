// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    crd_owner::CrdOwner, delete_preview_downstream::DeletePreviewDownstream,
    delete_warning::DeleteWarning,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DeletePreviewResponse {
    /// `true` when a matching Hyperfluid CRD was found. If `false`, the
    /// delete will go straight to DDL and no cascade concerns apply.
    pub crd_present: bool,

    /// Resources that will also be affected. Empty for table deletes
    /// today; populated for schema deletes with child-table count.
    pub downstream: Vec<DeletePreviewDownstream>,

    /// Fully-qualified name of the target (`catalog.schema` or
    /// `catalog.schema.table`).
    pub fqn: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub owner: Option<CrdOwner>,

    /// Canonical unqualified name the user types in the confirm box.
    /// Emitted by the server (instead of letting the client `split(".")`
    /// the `fqn`) so identifiers with embedded dots — Trino allows
    /// `"schema.with.dots"` when quoted — don't round-trip to a garbled
    /// token the user can't physically type.
    pub short_name: String,

    /// Pre-rendered, user-facing warnings. The UI can render them
    /// directly; severity controls the color.
    pub warnings: Vec<DeleteWarning>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeletePreviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        crd_present: bool,
        downstream: Vec<DeletePreviewDownstream>,
        fqn: impl Into<String>,
        short_name: impl Into<String>,
        warnings: Vec<DeleteWarning>,
    ) -> Self {
        Self {
            crd_present,
            downstream,
            fqn: fqn.into(),
            owner: None,
            short_name: short_name.into(),
            warnings,
            extra: serde_json::Map::new(),
        }
    }
}
