// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_origin::ResourceOrigin;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppResponse {
    pub available_replicas: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub desired_replicas: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// Every public URL this app answers on: the platform endpoint when it is still
    /// advertised, plus each custom domain that is serving. Empty when the app has no
    /// public route. Populated on list/get; the `From` impl leaves it empty because the
    /// DB row alone does not know about custom domains.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoints: Option<Vec<String>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// The image reference the app runs, from its CRD: `spec.image`, or the
    /// image its Git source resolved. Populated on list only. Absent when the
    /// CRD could not be read, when a Git source has resolved nothing yet, and
    /// for a freshly created app until the operator has written its console id
    /// back to the CRD status (that id is what the CRD is matched on).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    pub ram_mib: i32,

    pub replicas: i32,

    pub slug: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<ResourceOrigin>,

    pub storage_gib: i32,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub updated_ready_replicas: i32,

    pub updated_replicas: i32,

    pub vcpu_millis: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available_replicas: i32,
        created_at: chrono::DateTime<chrono::Utc>,
        desired_replicas: i32,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        ram_mib: i32,
        replicas: i32,
        slug: impl Into<String>,
        storage_gib: i32,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        updated_ready_replicas: i32,
        updated_replicas: i32,
        vcpu_millis: i32,
    ) -> Self {
        Self {
            available_replicas,
            conditions: None,
            created_at,
            description: None,
            desired_replicas,
            endpoint: None,
            endpoints: None,
            harbor_id,
            id,
            image: None,
            name: name.into(),
            organization_id,
            phase: None,
            ram_mib,
            replicas,
            slug: slug.into(),
            source: None,
            storage_gib,
            tags,
            updated_at,
            updated_ready_replicas,
            updated_replicas,
            vcpu_millis,
            extra: serde_json::Map::new(),
        }
    }
}
