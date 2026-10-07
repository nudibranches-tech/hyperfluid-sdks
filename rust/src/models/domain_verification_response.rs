// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    app_usage_ref::AppUsageRef, domain_verification_state_dto::DomainVerificationStateDto,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DomainVerificationResponse {
    /// Apex domain being verified, e.g. `acme.com`.
    pub apex: String,

    /// ContainerApps in the same org that have a `customDomain` falling under this apex.
    /// Always empty in list responses to avoid N+1 K8s calls — populated on detail only.
    #[serde(rename = "appsUsing", skip_serializing_if = "Option::is_none")]
    pub apps_using: Option<Vec<AppUsageRef>>,

    #[serde(rename = "createdAt")]
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Pre-computed DNS record name where the user must place the TXT challenge,
    /// e.g. `_hyperfluid-challenge.acme.com`.
    #[serde(rename = "expectedTxtRecord")]
    pub expected_txt_record: String,

    /// Pre-computed TXT value the user must publish, e.g.
    /// `hyperfluid-domain-verification=ABCD1234...`.
    #[serde(rename = "expectedTxtValue")]
    pub expected_txt_value: String,

    pub id: uuid::Uuid,

    /// Error from the most recent failed poll. Cleared on success.
    #[serde(rename = "lastCheckError", skip_serializing_if = "Option::is_none")]
    pub last_check_error: Option<String>,

    /// Timestamp of the most recent poll attempt (regardless of outcome).
    #[serde(rename = "lastCheckedAt", skip_serializing_if = "Option::is_none")]
    pub last_checked_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(rename = "organizationId")]
    pub organization_id: uuid::Uuid,

    pub state: DomainVerificationStateDto,

    /// Timestamp at which ownership was successfully verified.
    #[serde(rename = "verifiedAt", skip_serializing_if = "Option::is_none")]
    pub verified_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DomainVerificationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        apex: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        expected_txt_record: impl Into<String>,
        expected_txt_value: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        state: DomainVerificationStateDto,
    ) -> Self {
        Self {
            apex: apex.into(),
            apps_using: None,
            created_at,
            expected_txt_record: expected_txt_record.into(),
            expected_txt_value: expected_txt_value.into(),
            id,
            last_check_error: None,
            last_checked_at: None,
            organization_id,
            state,
            verified_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
