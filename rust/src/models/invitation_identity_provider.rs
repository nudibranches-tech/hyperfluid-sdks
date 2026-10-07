// this file is @generated
use serde::{Deserialize, Serialize};

/// An identity provider offered on the invitation page, so the invitee can
/// sign in through it instead of setting a password. Only the fields the public
/// invite page needs — never any secret.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct InvitationIdentityProvider {
    pub alias: String,

    pub display_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationIdentityProvider {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(alias: impl Into<String>, display_name: impl Into<String>) -> Self {
        Self {
            alias: alias.into(),
            display_name: display_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
