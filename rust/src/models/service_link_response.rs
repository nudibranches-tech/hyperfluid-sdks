// this file is @generated
use serde::{Deserialize, Serialize};

use super::{harbor_ref::HarborRef, service_link_port::ServiceLinkPort, service_ref::ServiceRef};

/// A service link as surfaced to the console UI. Built directly from the CRD —
/// there is no database row (links are pure custom resources).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ServiceLinkResponse {
    pub consumer: ServiceRef,

    pub harbor: HarborRef,

    /// The CRD object name (also the link's identifier within a harbor).
    pub name: String,

    /// The `(port, protocol)` pairs the operator opened for this link; empty
    /// until it has reconciled.
    pub ports: Vec<ServiceLinkPort>,

    /// Aggregate readiness from the CRD status conditions.
    pub ready: bool,

    pub target: ServiceRef,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceLinkResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        consumer: ServiceRef,
        harbor: HarborRef,
        name: impl Into<String>,
        ports: Vec<ServiceLinkPort>,
        ready: bool,
        target: ServiceRef,
    ) -> Self {
        Self {
            consumer,
            harbor,
            name: name.into(),
            ports,
            ready,
            target,
            extra: serde_json::Map::new(),
        }
    }
}
