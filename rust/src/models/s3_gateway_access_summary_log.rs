// this file is @generated

/// Allowed reads or lists of one platform service account, one session and one
/// operation on one bucket, that the S3 gateway folded into one record
/// (s0 ADR-011, hyperfluid ADR-0047 D6). It names the volume, not the objects.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3GatewayAccessSummaryLog {
    /// The access-key id the requests were signed with (never the secret).
    pub access_key_id: Option<String>,

    /// `read_objects` | `list_objects` | `read`.
    pub action: String,

    pub backend_id: String,

    pub bucket: String,

    /// The first folded request's decision id.
    pub decision_id: String,

    /// RFC 3339: the earliest and latest decision times folded in.
    pub first_at: String,

    pub last_at: String,

    pub method: String,

    /// The control plane's name for the bucket, when the bundle placed it.
    pub object_name: Option<String>,

    /// The s3s operation, e.g. `GetObject`.
    pub operation: String,

    pub organization_id: uuid::Uuid,

    pub presigned: bool,

    pub requests: i64,

    pub span_id: Option<String>,

    /// The service account's client id.
    pub subject: String,

    pub tenant: String,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewayAccessSummaryLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        backend_id: impl Into<String>,
        bucket: impl Into<String>,
        decision_id: impl Into<String>,
        first_at: impl Into<String>,
        last_at: impl Into<String>,
        method: impl Into<String>,
        operation: impl Into<String>,
        organization_id: uuid::Uuid,
        presigned: bool,
        requests: i64,
        subject: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: None,
            action: action.into(),
            backend_id: backend_id.into(),
            bucket: bucket.into(),
            decision_id: decision_id.into(),
            first_at: first_at.into(),
            last_at: last_at.into(),
            method: method.into(),
            object_name: None,
            operation: operation.into(),
            organization_id,
            presigned,
            requests,
            span_id: None,
            subject: subject.into(),
            tenant: tenant.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for S3GatewayAccessSummaryLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access_key_id")?;
        let field_1 = fields.required("action")?;
        let field_2 = fields.required("backend_id")?;
        let field_3 = fields.required("bucket")?;
        let field_4 = fields.required("decision_id")?;
        let field_5 = fields.required("first_at")?;
        let field_6 = fields.required("last_at")?;
        let field_7 = fields.required("method")?;
        let field_8 = fields.optional("object_name")?;
        let field_9 = fields.required("operation")?;
        let field_10 = fields.required("organization_id")?;
        let field_11 = fields.required("presigned")?;
        let field_12 = fields.required("requests")?;
        let field_13 = fields.optional("span_id")?;
        let field_14 = fields.required("subject")?;
        let field_15 = fields.required("tenant")?;
        let field_16 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            action: field_1,
            backend_id: field_2,
            bucket: field_3,
            decision_id: field_4,
            first_at: field_5,
            last_at: field_6,
            method: field_7,
            object_name: field_8,
            operation: field_9,
            organization_id: field_10,
            presigned: field_11,
            requests: field_12,
            span_id: field_13,
            subject: field_14,
            tenant: field_15,
            trace_id: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3GatewayAccessSummaryLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access_key_id", &self.access_key_id)?;
        out.put("action", &self.action)?;
        out.put("backend_id", &self.backend_id)?;
        out.put("bucket", &self.bucket)?;
        out.put("decision_id", &self.decision_id)?;
        out.put("first_at", &self.first_at)?;
        out.put("last_at", &self.last_at)?;
        out.put("method", &self.method)?;
        crate::models::codec::put_some(out, "object_name", &self.object_name)?;
        out.put("operation", &self.operation)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("presigned", &self.presigned)?;
        out.put("requests", &self.requests)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("subject", &self.subject)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3GatewayAccessSummaryLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3GatewayAccessSummaryLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
