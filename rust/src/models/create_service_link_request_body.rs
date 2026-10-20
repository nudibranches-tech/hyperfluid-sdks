// this file is @generated
use serde::{Deserialize, Serialize};

use super::{service_link_port::ServiceLinkPort, service_ref::ServiceRef};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateServiceLinkRequestBody {
    pub consumer: ServiceRef,

    pub target: ServiceRef,

    /// Specific target ports to open. Empty ⇒ the operator resolves the default
    /// (a ContainerApp's primary port, or a fixed-port kind's known port).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub target_ports: Option<Vec<ServiceLinkPort>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateServiceLinkRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(consumer: ServiceRef, target: ServiceRef) -> Self {
        Self {
            consumer,
            target,
            target_ports: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `target_ports`.
    #[must_use]
    pub fn target_ports(mut self, target_ports: impl Into<Vec<ServiceLinkPort>>) -> Self {
        self.target_ports = Some(target_ports.into());
        self
    }
}
