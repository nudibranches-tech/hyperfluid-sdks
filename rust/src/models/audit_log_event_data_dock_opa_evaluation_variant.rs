// this file is @generated
use serde::{Deserialize, Serialize};

use super::opa_decision_log::OpaDecisionLog;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventDataDockOpaEvaluationVariant {
    pub data: OpaDecisionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventDataDockOpaEvaluationVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: OpaDecisionLog) -> Self {
        Self {
            data,
            r#type: "data_dock_opa_evaluation".into(),
            extra: serde_json::Map::new(),
        }
    }
}
