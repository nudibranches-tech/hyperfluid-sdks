// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_spec::ResourceSpec;

/// Resource requests and limits for the container.
///
/// `limits.cpu` is intentionally omitted from most defaults: an unset CPU limit
/// avoids CPU throttling (the kernel CFS scheduler throttles containers that
/// hit their quota even when the node has spare capacity). Set it only when you
/// need hard isolation guarantees.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct ResourceRequirementsSpec {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub limits: Option<ResourceSpec>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub requests: Option<ResourceSpec>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceRequirementsSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limits: None,
            requests: None,
            extra: serde_json::Map::new(),
        }
    }
}
