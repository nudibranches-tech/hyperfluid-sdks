// this file is @generated
use serde::{Deserialize, Serialize};

use super::runner_flavor_dto::RunnerFlavorDto;

/// Partial update of a `ForgejoRunner` CR. Every field is optional; an absent
/// field leaves the current value untouched.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateForgejoRunnerRequest {
    /// Replacement allow-list references. An empty list detaches them all.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub allowlists: Option<Option<Vec<String>>>,

    /// Replacement extra egress FQDNs. The platform registry host the console
    /// injected at creation is always kept, so an empty list leaves only that.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub extra_egress_fqdns: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub flavor: Option<Option<RunnerFlavorDto>>,

    /// Replacement registration labels. An empty list clears them (the runner
    /// then only accepts jobs without a label constraint).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub labels: Option<Option<Vec<String>>>,

    /// New replica count; must be at least 1.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub replicas: Option<Option<i32>>,

    /// Replacement runner image. An empty string returns the runner to the
    /// platform default, which is resolved at reconcile time.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub runner_image: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateForgejoRunnerRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowlists: None,
            extra_egress_fqdns: None,
            flavor: None,
            labels: None,
            replicas: None,
            runner_image: None,
            extra: serde_json::Map::new(),
        }
    }
}
