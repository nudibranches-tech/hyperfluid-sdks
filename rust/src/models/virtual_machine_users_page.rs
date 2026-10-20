// this file is @generated
use serde::{Deserialize, Serialize};

use super::virtual_machine_user_response::VirtualMachineUserResponse;

/// One page of a VM's guest users, plus the total matching the same filters so
/// the console can render a page count.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineUsersPage {
    pub data: Vec<VirtualMachineUserResponse>,

    pub limit: i64,

    pub page: i64,

    /// Rows matching the filters across every page.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineUsersPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<VirtualMachineUserResponse>, limit: i64, page: i64, total: i64) -> Self {
        Self {
            data,
            limit,
            page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
