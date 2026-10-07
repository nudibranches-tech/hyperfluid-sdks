// this file is @generated
use serde::{Deserialize, Serialize};

use super::s3_gateway_session_issued_log::S3GatewaySessionIssuedLog;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventS3GatewaySessionIssuedVariant {
    pub data: S3GatewaySessionIssuedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventS3GatewaySessionIssuedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: S3GatewaySessionIssuedLog) -> Self {
        Self {
            data,
            r#type: "s3_gateway_session_issued".into(),
            extra: serde_json::Map::new(),
        }
    }
}
