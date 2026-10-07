// this file is @generated
use serde::{Deserialize, Serialize};

/// Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ForgejoRunnerStatusResponse {
    /// Every FQDN the runner's network policy currently allows: registry
    /// hosts, extra FQDNs and the resolved allow-lists.
    pub effective_egress_fqdns: Vec<String>,

    /// CR generation the network policy was last rendered from.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress_observed_generation: Option<i64>,

    /// Human-readable status message (last error or transition reason).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    /// Name of the Pod currently managed by the operator.  `null` before the
    /// Pod is created or after it is deleted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub observed_pod: Option<String>,

    /// Current lifecycle phase string
    /// (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`, `"Failed"`).
    /// `null` before the operator acts on the CR.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    /// Whether the runner has successfully registered with its Forgejo instance.
    pub registered: bool,

    /// Names from `allowlists` that could not be resolved on the most recent
    /// reconcile — a dangling reference (the `EgressAllowlist` was deleted or
    /// never existed in this harbor). Non-empty means the runner's egress
    /// policy is narrower than `allowlists` implies.
    pub unresolved_allowlists: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRunnerStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effective_egress_fqdns: Vec<String>,
        registered: bool,
        unresolved_allowlists: Vec<String>,
    ) -> Self {
        Self {
            effective_egress_fqdns,
            egress_observed_generation: None,
            message: None,
            observed_pod: None,
            phase: None,
            registered,
            unresolved_allowlists,
            extra: serde_json::Map::new(),
        }
    }
}
