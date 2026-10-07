// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationStatusResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub phase: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod_namespace: Option<String>,

    /// `WorkstationTemplate` name the workstation was created from. `None` =
    /// platform default base.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub template_ref: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>) -> Self {
        Self {
            message: None,
            phase: phase.into(),
            pod_name: None,
            pod_namespace: None,
            template_ref: None,
            extra: serde_json::Map::new(),
        }
    }
}
