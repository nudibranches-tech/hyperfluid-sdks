// this file is @generated
use serde::{Deserialize, Serialize};

use super::condition_view::ConditionView;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HarborStorageBindingView {
    /// Full set of `.status.conditions` from the HarborStorageBinding CRD,
    /// surfaced to the UI so operators can see per-subsystem state
    /// (OrgStorageReady, TenantEnsured, OwnerUserEnsured, StsRoleReady,
    /// OwnerIamCapsRevoked).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<Vec<ConditionView>>,

    pub harbor_slug: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_message: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_transition_time: Option<chrono::DateTime<chrono::Utc>>,

    pub name: String,

    pub namespace: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub owner_credentials_secret_ref: Option<String>,

    pub owner_user_ensured: bool,

    pub quota_gb: i32,

    pub ready: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rgw_user: Option<String>,

    /// ARN of the per-Harbor STS IAM role registered in RGW. The console
    /// uses this to call `AssumeRoleWithWebIdentity` on behalf of users;
    /// surfacing it makes "is STS ready?" trivially diagnosable from the UI.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sts_role_arn: Option<String>,

    pub tenant: String,

    pub tenant_ensured: bool,

    /// Storage zone this tenant lives in (`"default"` for the primary).
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborStorageBindingView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_slug: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        owner_user_ensured: bool,
        quota_gb: i32,
        ready: bool,
        tenant: impl Into<String>,
        tenant_ensured: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            conditions: None,
            harbor_slug: harbor_slug.into(),
            last_message: None,
            last_transition_time: None,
            name: name.into(),
            namespace: namespace.into(),
            owner_credentials_secret_ref: None,
            owner_user_ensured,
            quota_gb,
            ready,
            rgw_user: None,
            sts_role_arn: None,
            tenant: tenant.into(),
            tenant_ensured,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
