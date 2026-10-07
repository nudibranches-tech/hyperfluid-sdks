// this file is @generated
use serde::{Deserialize, Serialize};

use super::{rescan_scope::RescanScope, workload_kind::WorkloadKind};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OrgRescanRequestBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub digest: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<WorkloadKind>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<uuid::Uuid>,

    pub scope: RescanScope,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgRescanRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(scope: RescanScope) -> Self {
        Self {
            digest: None,
            kind: None,
            name: None,
            namespace: None,
            organization_id: None,
            scope,
            extra: serde_json::Map::new(),
        }
    }
}
