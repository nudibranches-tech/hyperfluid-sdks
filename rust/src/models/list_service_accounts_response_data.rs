// this file is @generated
use serde::{Deserialize, Serialize};

use super::service_account::ServiceAccount;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListServiceAccountsResponseData {
    pub service_accounts: Vec<ServiceAccount>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListServiceAccountsResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(service_accounts: Vec<ServiceAccount>) -> Self {
        Self {
            service_accounts,
            extra: serde_json::Map::new(),
        }
    }
}
