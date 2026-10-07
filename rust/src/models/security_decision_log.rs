// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    restriction_evaluation_result::RestrictionEvaluationResult,
    security_decision::SecurityDecision, security_resource_type::SecurityResourceType,
};

/// A security decision log entry for the audit log system.
///
/// This is the data payload stored in the `event` JSONB column of the `audit_logs` table.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecurityDecisionLog {
    /// Client IP address.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_ip: Option<String>,

    /// Data dock being accessed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    pub decision: SecurityDecision,

    /// Human-readable reason for the decision (especially for denials).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub decision_reason: Option<String>,

    /// Contextual restrictions that were evaluated.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub evaluated_restrictions: Option<Vec<RestrictionEvaluationResult>>,

    /// Security switches state at decision time.
    pub evaluated_switches: std::collections::HashMap<String, serde_json::Value>,

    /// Operation being performed (e.g., "SelectFromColumns", "InsertIntoTable").
    pub operation: String,

    /// SHA256 hash of the query for grouping similar queries.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_hash: Option<String>,

    /// Correlation ID for distributed tracing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub request_id: Option<uuid::Uuid>,

    /// Full path to the resource (e.g., "catalog.schema.table.column").
    pub resource_path: String,

    pub resource_type: SecurityResourceType,

    /// User agent string.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_agent: Option<String>,

    /// Snapshot of user context at decision time (attributes, clearance, etc.).
    pub user_context: std::collections::HashMap<String, serde_json::Value>,

    /// User identifier (email or OAuth ID).
    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecurityDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision: SecurityDecision,
        evaluated_switches: std::collections::HashMap<String, serde_json::Value>,
        operation: impl Into<String>,
        resource_path: impl Into<String>,
        resource_type: SecurityResourceType,
        user_context: std::collections::HashMap<String, serde_json::Value>,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            client_ip: None,
            data_dock_id: None,
            decision,
            decision_reason: None,
            evaluated_restrictions: None,
            evaluated_switches,
            operation: operation.into(),
            query_hash: None,
            request_id: None,
            resource_path: resource_path.into(),
            resource_type,
            user_agent: None,
            user_context,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
