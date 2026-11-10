// this file is @generated

/// Never add `SecretAccessKey` or `SessionToken` here — the same line
/// `outbound::sts_service::redact::SECRET_ELEMENTS` draws.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3GatewaySessionIssuedLog {
    pub access_key_id: String,

    pub endpoint: String,

    /// RFC 3339 UTC, as reported by the gateway.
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

impl crate::models::codec::Decode for S3GatewaySessionIssuedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_id")?;
        let field_1 = fields.required("endpoint")?;
        let field_2 = fields.optional("expires_at")?;
        let field_3 = fields.required("principal_type")?;
        let field_4 = fields.required("resource_id")?;
        let field_5 = fields.required("subject_key")?;
        let field_6 = fields.required("tenant")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            endpoint: field_1,
            expires_at: field_2,
            principal_type: field_3,
            resource_id: field_4,
            subject_key: field_5,
            tenant: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3GatewaySessionIssuedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_id", &self.access_key_id)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("principal_type", &self.principal_type)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("subject_key", &self.subject_key)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3GatewaySessionIssuedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3GatewaySessionIssuedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
