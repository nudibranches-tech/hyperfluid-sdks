// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ServiceAccount {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Mirrored from the CRD. `false` means the account cannot obtain new tokens.
    pub enabled: bool,

    /// The client_id of the Keycloak client.
    pub iam_sa_client_id: String,

    /// The secret path in the secret store for the service account credentials.
    pub iam_sa_credentials_path: String,

    /// This is the storage ID of the Keycloak client NOT the client_id.
    pub iam_sa_id: uuid::Uuid,

    /// Keycloak's id for the client's service-account user — equal to the
    /// `sub` claim on tokens the client mints via `client_credentials`.
    /// `None` for a public client (which has no service-account user) or a
    /// row not yet reconciled by the operator or authenticated since this
    /// column was added. Read-time actor enrichment resolves an audited
    /// `oauth_id` against this column so a service account's name shows up
    /// in the audit trail without querying Keycloak.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub iam_sa_subject: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_by_resource_id: Option<uuid::Uuid>,

    /// [`ResourceType`] key of the owning resource
    /// (`backup_target` | `registry` | `airflow` | `data_dock`), `null` when
    /// customer-owned.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_by_resource_type: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Mirrored from the `ServiceAccount` CRD by the operator. Kept on the row
    /// so the list screen can show and filter the client type without reading
    /// custom resources.
    pub public_client: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        iam_sa_client_id: impl Into<String>,
        iam_sa_credentials_path: impl Into<String>,
        iam_sa_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        public_client: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            enabled,
            iam_sa_client_id: iam_sa_client_id.into(),
            iam_sa_credentials_path: iam_sa_credentials_path.into(),
            iam_sa_id,
            iam_sa_subject: None,
            id,
            managed_by_resource_id: None,
            managed_by_resource_type: None,
            name: name.into(),
            organization_id,
            public_client,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
