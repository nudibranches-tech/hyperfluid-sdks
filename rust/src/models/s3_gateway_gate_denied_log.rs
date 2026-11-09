// this file is @generated

/// A request the S3 gateway refused at its pre-policy gate. There is no
/// principal to attribute it to (an unsigned request, a forged or expired
/// credential); the org is the gateway's own, stamped by the operator, so the
/// event reads as "an access attempt against this org's gateway".
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3GatewayGateDeniedLog {
    /// The access-key id presented, when one was (never the secret).
    pub access_key_id: Option<String>,

    pub decision_id: String,

    /// The s3s operation the request resolved to, e.g. `ListObjectsV2`.
    pub operation: String,

    pub organization_id: uuid::Uuid,

    pub reason: String,

    pub span_id: Option<String>,

    /// `anonymous` | `operation_not_enforced` | `identity_rejected` | `tenant_not_routable`.
    pub stage: String,

    /// Gate denials the gateway rate-limited away since the last one it
    /// recorded; non-zero means the stream is sampled.
    pub suppressed_since_last: i64,

    pub tenant: Option<String>,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewayGateDeniedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision_id: impl Into<String>,
        operation: impl Into<String>,
        organization_id: uuid::Uuid,
        reason: impl Into<String>,
        stage: impl Into<String>,
        suppressed_since_last: i64,
    ) -> Self {
        Self {
            access_key_id: None,
            decision_id: decision_id.into(),
            operation: operation.into(),
            organization_id,
            reason: reason.into(),
            span_id: None,
            stage: stage.into(),
            suppressed_since_last,
            tenant: None,
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for S3GatewayGateDeniedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access_key_id")?;
        let field_1 = fields.required("decision_id")?;
        let field_2 = fields.required("operation")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.required("reason")?;
        let field_5 = fields.optional("span_id")?;
        let field_6 = fields.required("stage")?;
        let field_7 = fields.required("suppressed_since_last")?;
        let field_8 = fields.optional("tenant")?;
        let field_9 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            decision_id: field_1,
            operation: field_2,
            organization_id: field_3,
            reason: field_4,
            span_id: field_5,
            stage: field_6,
            suppressed_since_last: field_7,
            tenant: field_8,
            trace_id: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3GatewayGateDeniedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access_key_id", &self.access_key_id)?;
        out.put("decision_id", &self.decision_id)?;
        out.put("operation", &self.operation)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("stage", &self.stage)?;
        out.put("suppressed_since_last", &self.suppressed_since_last)?;
        crate::models::codec::put_some(out, "tenant", &self.tenant)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3GatewayGateDeniedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3GatewayGateDeniedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
