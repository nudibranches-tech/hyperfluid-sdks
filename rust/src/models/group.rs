// this file is @generated
use serde::{Deserialize, Serialize};

/// A named, org-scoped collection of principals. Binding an access level to a
/// group (a [`Grant`] with `principal_type = "group"` and `principal_id` = this
/// id) applies that access to every member, resolved through the OPA projection.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Group {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    /// Number of principals (users + service accounts) in the group. Computed by
    /// every group-returning query via a correlated count, so it is always
    /// populated — a query that omits it fails loudly in `FromRow` rather than
    /// silently reporting 0.
    pub member_count: i64,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Group {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        member_count: i64,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            description: None,
            id,
            member_count,
            name: name.into(),
            organization_id,
            extra: serde_json::Map::new(),
        }
    }
}
