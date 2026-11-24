// this file is @generated

/// A request the S3 gateway delegated to the platform's control backend (bucket creation and
/// configuration) instead of evaluating policy and proxying it. The platform's control backend, not
/// the gateway's policy, decides it, so there is no policy input; this records what was asked and what the control backend
/// answered. `decision_id` is the gateway's request id, the `x-s0-request-id` the control
/// backend logs.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3GatewayDelegatedLog {
    /// The control backend's authorisation answer. False for `denied`, for a request it never
    /// answered and for an unreadable record.
    pub allow: bool,

    pub backend_id: String,

    pub backend_kind: String,

    pub bucket: String,

    /// The S3 error code the control backend answered, when it was an error.
    pub control_error: Option<String>,

    /// The HTTP status the control backend answered; absent when it never did.
    pub control_status: Option<i32>,

    pub decision_id: String,

    /// The s3s operation, e.g. `PutBucketCors`.
    pub operation: String,

    pub organization_id: uuid::Uuid,

    /// `allowed` | `error` | `denied`, the gateway's own classification of the request.
    pub outcome: String,

    /// The gateway's note on whether it waited for a new bucket to appear in its bundle
    /// (CreateBucket) or to leave it (DeleteBucket), present on those two.
    pub placement_wait: Option<String>,

    pub reason: String,

    pub span_id: Option<String>,

    /// The caller as the gateway authenticated it, e.g. `sa:alice`.
    pub subject: String,

    pub tenant: String,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewayDelegatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allow: bool,
        backend_id: impl Into<String>,
        backend_kind: impl Into<String>,
        bucket: impl Into<String>,
        decision_id: impl Into<String>,
        operation: impl Into<String>,
        organization_id: uuid::Uuid,
        outcome: impl Into<String>,
        reason: impl Into<String>,
        subject: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            allow,
            backend_id: backend_id.into(),
            backend_kind: backend_kind.into(),
            bucket: bucket.into(),
            control_error: None,
            control_status: None,
            decision_id: decision_id.into(),
            operation: operation.into(),
            organization_id,
            outcome: outcome.into(),
            placement_wait: None,
            reason: reason.into(),
            span_id: None,
            subject: subject.into(),
            tenant: tenant.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for S3GatewayDelegatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow")?;
        let field_1 = fields.required("backend_id")?;
        let field_2 = fields.required("backend_kind")?;
        let field_3 = fields.required("bucket")?;
        let field_4 = fields.optional("control_error")?;
        let field_5 = fields.optional("control_status")?;
        let field_6 = fields.required("decision_id")?;
        let field_7 = fields.required("operation")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("outcome")?;
        let field_10 = fields.optional("placement_wait")?;
        let field_11 = fields.required("reason")?;
        let field_12 = fields.optional("span_id")?;
        let field_13 = fields.required("subject")?;
        let field_14 = fields.required("tenant")?;
        let field_15 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow: field_0,
            backend_id: field_1,
            backend_kind: field_2,
            bucket: field_3,
            control_error: field_4,
            control_status: field_5,
            decision_id: field_6,
            operation: field_7,
            organization_id: field_8,
            outcome: field_9,
            placement_wait: field_10,
            reason: field_11,
            span_id: field_12,
            subject: field_13,
            tenant: field_14,
            trace_id: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3GatewayDelegatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow", &self.allow)?;
        out.put("backend_id", &self.backend_id)?;
        out.put("backend_kind", &self.backend_kind)?;
        out.put("bucket", &self.bucket)?;
        crate::models::codec::put_some(out, "control_error", &self.control_error)?;
        crate::models::codec::put_some(out, "control_status", &self.control_status)?;
        out.put("decision_id", &self.decision_id)?;
        out.put("operation", &self.operation)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "placement_wait", &self.placement_wait)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("subject", &self.subject)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3GatewayDelegatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3GatewayDelegatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
