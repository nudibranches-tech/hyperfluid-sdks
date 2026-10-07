// this file is @generated
use serde::{Deserialize, Serialize};

/// A harbor is a collection of [DataDocks](super::datadock::Datadock)
/// Each harbor belongs to an [Org](super::org::Org)
/// Each harbor has an owner who is a [User](super::user::User)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Harbor {
    pub id: uuid::Uuid,

    pub name: String,

    /// The Kubernetes namespace the harbor's workloads are placed in
    /// (`hf-{org}-{harbor}`, hash-truncated to 63 chars). The console derives
    /// it once when it inserts the row and stores it in `harbors.namespace`;
    /// every reader uses the stored value.
    pub namespace: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub owner_id: Option<uuid::Uuid>,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Harbor {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        name: impl Into<String>,
        namespace: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            id,
            name: name.into(),
            namespace: namespace.into(),
            organization_id,
            owner_id: None,
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}
