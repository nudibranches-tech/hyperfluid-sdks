// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    intended_use::IntendedUse, requested_size::RequestedSize, requester_kind::RequesterKind,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSignupRequestBody {
    pub email: String,

    pub intended_use: IntendedUse,

    /// Company/institution name; expected (but not strictly required) when
    /// `requester_kind` isn't `personal`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_name: Option<String>,

    pub requested_size: RequestedSize,

    pub requester_kind: RequesterKind,

    pub use_case: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSignupRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        intended_use: IntendedUse,
        requested_size: RequestedSize,
        requester_kind: RequesterKind,
        use_case: impl Into<String>,
    ) -> Self {
        Self {
            email: email.into(),
            intended_use,
            organization_name: None,
            requested_size,
            requester_kind,
            use_case: use_case.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `organization_name`.
    #[must_use]
    pub fn organization_name(mut self, organization_name: impl Into<String>) -> Self {
        self.organization_name = Some(organization_name.into());
        self
    }
}
