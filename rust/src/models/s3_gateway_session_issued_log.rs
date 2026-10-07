// this file is @generated
use serde::{Deserialize, Serialize};

/// Never add `SecretAccessKey` or `SessionToken` here — the same line
/// `outbound::sts_service::redact::SECRET_ELEMENTS` draws.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct S3GatewaySessionIssuedLog {
    pub access_key_id: String,

    pub endpoint: String,

    /// RFC 3339 UTC, as reported by the gateway.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expires_at: Option<String>,

    /// `user` or `service_account`, spelled exactly as the gateway spells them.
    pub principal_type: String,

    /// The harbor slug, named `resource_id` so the audit-log API's existing `resource_id`
    /// filter (`event->'data'->>'resource_id'`) reaches this event.
    pub resource_id: String,

    /// The prefixed bundle subject key (`user:<oidc sub>` / `sa:<keycloak client id>`),
    /// as the gateway's decision records key it.
    pub subject_key: String,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewaySessionIssuedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        principal_type: impl Into<String>,
        resource_id: impl Into<String>,
        subject_key: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            expires_at: None,
            principal_type: principal_type.into(),
            resource_id: resource_id.into(),
            subject_key: subject_key.into(),
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}
