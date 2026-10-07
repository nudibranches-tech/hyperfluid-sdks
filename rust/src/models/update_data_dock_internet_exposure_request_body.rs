// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateDataDockInternetExposureRequestBody {
    /// `false` prunes the public Trino Ingress: the URL the console and
    /// `hfctl data-docks connect` hand out is cleared on the operator's next
    /// reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no
    /// longer reach the coordinator from outside the cluster — Bifrost and every
    /// in-cluster consumer are unaffected, they use the Service address. `true`
    /// restores it.
    pub expose_to_internet: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockInternetExposureRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expose_to_internet: bool) -> Self {
        Self {
            expose_to_internet,
            extra: serde_json::Map::new(),
        }
    }
}
