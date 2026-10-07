// this file is @generated
use serde::{Deserialize, Serialize};

use super::runtime_alert_priority::RuntimeAlertPriority;

/// One Falco detection, after redaction, dedup and attribution — the shape
/// actually persisted. Fields Falco's `output_fields` may omit (rule
/// dependent — see falcosidekick's own docs) are `Option`; forcing them
/// non-optional would make ingestion brittle to Falco's own rule authoring.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RuntimeSecurityAlertLog {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub falco_uuid: Option<String>,

    pub first_seen: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    /// `true` when the namespace resolver (D3) placed this alert in a
    /// platform namespace rather than a tenant one — distinct from
    /// unattributed (no organization AND `is_platform_namespace == false`).
    pub is_platform_namespace: bool,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    pub node: String,

    /// Repeats collapsed by the ingestion dedup window (D4). `1` when unique.
    pub occurrences: i32,

    /// Falco's rendered message, **after the D4 scrubber** — never verbatim.
    pub output: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod: Option<String>,

    pub priority: RuntimeAlertPriority,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub process: Option<String>,

    /// Scrubbed and length-capped before storage — see
    /// `runtime_security::redact`. Never verbatim.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub process_cmdline: Option<String>,

    pub rule: String,

    /// `"syscall"` today; `"k8s_audit"` once that plugin lands (phase 2).
    pub source: String,

    pub tags: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuntimeSecurityAlertLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        first_seen: chrono::DateTime<chrono::Utc>,
        is_platform_namespace: bool,
        last_seen: chrono::DateTime<chrono::Utc>,
        node: impl Into<String>,
        occurrences: i32,
        output: impl Into<String>,
        priority: RuntimeAlertPriority,
        rule: impl Into<String>,
        source: impl Into<String>,
        tags: Vec<String>,
    ) -> Self {
        Self {
            container_id: None,
            container_image: None,
            falco_uuid: None,
            first_seen,
            harbor_id: None,
            is_platform_namespace,
            last_seen,
            namespace: None,
            node: node.into(),
            occurrences,
            output: output.into(),
            pod: None,
            priority,
            process: None,
            process_cmdline: None,
            rule: rule.into(),
            source: source.into(),
            tags,
            extra: serde_json::Map::new(),
        }
    }
}
