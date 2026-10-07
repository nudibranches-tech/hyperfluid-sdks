// this file is @generated
use serde::{Deserialize, Serialize};

/// Structured projection of a **control-plane** (console) authorization decision,
/// distilled from the raw OPA decision log for `console/authz/decision`. This is
/// the `event` payload stored for the `console_authz_decision` audit-log type and
/// rendered by the audit-log UI.
///
/// `organization_id` is the trusted scoping key (set by the PEP from the
/// authenticated request, never the client). Per-org isolation on read relies on
/// it: the read path filters `WHERE organization_id = $1` after an `is_viewer`
/// check, so a correctly-attributed org here is what prevents cross-org leakage.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ConsoleAuthzDecisionLog {
    /// The requested action key, e.g. `secret:create`.
    pub action: String,

    /// The decision outcome — `true` = allowed, `false` = denied.
    pub allow: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_id: Option<String>,

    pub decision_id: String,

    pub organization_id: uuid::Uuid,

    /// "user" | "service_account" | "unknown".
    pub principal_kind: String,

    /// Canonical resource name the request targeted, `hrn:<org>:<type>:<id>`.
    pub resource_hrn: String,

    /// The `<id>` segment of the HRN (empty for collection/type-level requests).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_id: Option<String>,

    /// The `<resource_type>` half of the action key, e.g. `secret`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_type: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub span_id: Option<String>,

    /// The principal's OPA subject (a user's OIDC `sub`, or a service account's
    /// `client_id`).
    pub subject: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConsoleAuthzDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        allow: bool,
        decision_id: impl Into<String>,
        organization_id: uuid::Uuid,
        principal_kind: impl Into<String>,
        resource_hrn: impl Into<String>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            allow,
            client_id: None,
            decision_id: decision_id.into(),
            organization_id,
            principal_kind: principal_kind.into(),
            resource_hrn: resource_hrn.into(),
            resource_id: None,
            resource_type: None,
            span_id: None,
            subject: subject.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
