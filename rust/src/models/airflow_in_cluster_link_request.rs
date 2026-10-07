// this file is @generated
use serde::{Deserialize, Serialize};

use super::airflow_link_kind::AirflowLinkKind;

/// One in-cluster egress grant: a service of `kind` named `name` in the
/// environment's Harbor.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AirflowInClusterLinkRequest {
    pub kind: AirflowLinkKind,

    /// The target's name (its console slug) in the same Harbor.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowInClusterLinkRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: AirflowLinkKind, name: impl Into<String>) -> Self {
        Self {
            kind,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
