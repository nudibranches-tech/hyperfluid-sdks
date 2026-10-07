// this file is @generated
use serde::{Deserialize, Serialize};

use super::runtime_security_alert_log::RuntimeSecurityAlertLog;

/// A runtime-security detection fired on a node. Emitted by Falco and
/// ingested through the internal runtime-security router.
///
/// Attribution is best-effort: the enclosing request's `organization_id`
/// is `None` for platform namespaces and for anything the namespace-label
/// resolver could not place. Those are surfaced as "unattributed", never
/// silently dropped — see `runtime_security::attribution`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogEventRuntimeSecurityAlertVariant {
    pub data: RuntimeSecurityAlertLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventRuntimeSecurityAlertVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: RuntimeSecurityAlertLog) -> Self {
        Self {
            data,
            r#type: "runtime_security_alert".into(),
            extra: serde_json::Map::new(),
        }
    }
}
