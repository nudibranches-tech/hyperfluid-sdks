// this file is @generated
use serde::{Deserialize, Serialize};

/// A request the S3 gateway refused at its pre-policy gate. There is no
/// principal to attribute it to (an unsigned request, a forged or expired
/// credential); the org is the gateway's own, stamped by the operator, so the
/// event reads as "an access attempt against this org's gateway".
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct S3GatewayGateDeniedLog {
    /// The access-key id presented, when one was (never the secret).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub access_key_id: Option<String>,

    pub decision_id: String,

    /// The s3s operation the request resolved to, e.g. `ListObjectsV2`.
    pub operation: String,

    pub organization_id: uuid::Uuid,

    pub reason: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub span_id: Option<String>,

    /// `anonymous` | `operation_not_enforced` | `identity_rejected` | `tenant_not_routable`.
    pub stage: String,

    /// Gate denials the gateway rate-limited away since the last one it
    /// recorded; non-zero means the stream is sampled.
    pub suppressed_since_last: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tenant: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewayGateDeniedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision_id: impl Into<String>,
        operation: impl Into<String>,
        organization_id: uuid::Uuid,
        reason: impl Into<String>,
        stage: impl Into<String>,
        suppressed_since_last: i64,
    ) -> Self {
        Self {
            access_key_id: None,
            decision_id: decision_id.into(),
            operation: operation.into(),
            organization_id,
            reason: reason.into(),
            span_id: None,
            stage: stage.into(),
            suppressed_since_last,
            tenant: None,
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
