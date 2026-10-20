// this file is @generated
use serde::{Deserialize, Serialize};

use super::console_session_phase::ConsoleSessionPhase;

/// Audit payload for a browser console session on a virtual machine. The
/// actor is the enclosing request's `oauth_id`.
///
/// The console carries keyboard-and-screen control of the guest, so the ledger
/// records who attached to which VM and for how long; the bytes relayed are
/// never captured.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineConsoleSessionLog {
    /// `graphical` or `serial`.
    pub console_kind: String,

    /// Seconds the session stayed open. Absent on `opened`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration_seconds: Option<i64>,

    /// Why a `closed` session ended: `browser`, `guest`, `token_expired`,
    /// `access_revoked` or `error`. Absent on `opened`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_reason: Option<String>,

    pub phase: ConsoleSessionPhase,

    /// `<harbor_slug>/<virtual_machine_id>`, the VM's HRN path, named
    /// `resource_id` so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineConsoleSessionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        console_kind: impl Into<String>,
        phase: ConsoleSessionPhase,
        resource_id: impl Into<String>,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            console_kind: console_kind.into(),
            duration_seconds: None,
            end_reason: None,
            phase,
            resource_id: resource_id.into(),
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}
