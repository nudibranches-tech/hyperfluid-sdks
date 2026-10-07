// this file is @generated
use serde::{Deserialize, Serialize};

use super::ticket_status::TicketStatus;

/// The explicit transitions a tenant may drive: resolve, close, or reopen.
/// `pending_support`/`pending_customer` are derived from the conversation and
/// are rejected here.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateTicketStatusRequest {
    pub status: TicketStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateTicketStatusRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: TicketStatus) -> Self {
        Self {
            status,
            extra: serde_json::Map::new(),
        }
    }
}
