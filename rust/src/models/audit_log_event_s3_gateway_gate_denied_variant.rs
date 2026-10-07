// this file is @generated
use serde::{Deserialize, Serialize};

use super::s3_gateway_gate_denied_log::S3GatewayGateDeniedLog;

/// A request the S3 gateway refused before any policy ran (unsigned,
/// unknown credential…). Unattributable to a principal by nature; kept
/// because it is the only record of a credential-forgery attempt.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventS3GatewayGateDeniedVariant {
    pub data: S3GatewayGateDeniedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventS3GatewayGateDeniedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: S3GatewayGateDeniedLog) -> Self {
        Self {
            data,
            r#type: "s3_gateway_gate_denied".into(),
            extra: serde_json::Map::new(),
        }
    }
}
