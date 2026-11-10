// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct S3GatewayDecisionLog {
    pub action: String,

    pub allow: bool,

    pub backend_id: String,

    pub backend_kind: String,

    pub backend_status: Option<i64>,

    pub bucket: String,

    pub copy_source: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub decision_id: String,

    pub delete_keys: Option<Vec<String>>,

    pub denied_keys: Vec<String>,

    pub object: Option<String>,

    pub obligations: std::collections::HashMap<String, serde_json::Value>,

    pub organization_id: uuid::Uuid,

    pub outcome: String,

    pub prefix: Option<String>,

    pub reason: String,

    pub span_id: Option<String>,

    pub subject: String,

    pub tenant: String,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewayDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        allow: bool,
        backend_id: impl Into<String>,
        backend_kind: impl Into<String>,
        bucket: impl Into<String>,
        decision_id: impl Into<String>,
        denied_keys: Vec<String>,
        obligations: std::collections::HashMap<String, serde_json::Value>,
        organization_id: uuid::Uuid,
        outcome: impl Into<String>,
        reason: impl Into<String>,
        subject: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            allow,
            backend_id: backend_id.into(),
            backend_kind: backend_kind.into(),
            backend_status: None,
            bucket: bucket.into(),
            copy_source: None,
            decision_id: decision_id.into(),
            delete_keys: None,
            denied_keys,
            object: None,
            obligations,
            organization_id,
            outcome: outcome.into(),
            prefix: None,
            reason: reason.into(),
            span_id: None,
            subject: subject.into(),
            tenant: tenant.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for S3GatewayDecisionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("allow")?;
        let field_2 = fields.required("backend_id")?;
        let field_3 = fields.required("backend_kind")?;
        let field_4 = fields.optional("backend_status")?;
        let field_5 = fields.required("bucket")?;
        let field_6 = fields.optional("copy_source")?;
        let field_7 = fields.required("decision_id")?;
        let field_8 = fields.optional("delete_keys")?;
        let field_9 = fields.required("denied_keys")?;
        let field_10 = fields.optional("object")?;
        let field_11 = fields.required("obligations")?;
        let field_12 = fields.required("organization_id")?;
        let field_13 = fields.required("outcome")?;
        let field_14 = fields.optional("prefix")?;
        let field_15 = fields.required("reason")?;
        let field_16 = fields.optional("span_id")?;
        let field_17 = fields.required("subject")?;
        let field_18 = fields.required("tenant")?;
        let field_19 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            allow: field_1,
            backend_id: field_2,
            backend_kind: field_3,
            backend_status: field_4,
            bucket: field_5,
            copy_source: field_6,
            decision_id: field_7,
            delete_keys: field_8,
            denied_keys: field_9,
            object: field_10,
            obligations: field_11,
            organization_id: field_12,
            outcome: field_13,
            prefix: field_14,
            reason: field_15,
            span_id: field_16,
            subject: field_17,
            tenant: field_18,
            trace_id: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for S3GatewayDecisionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("allow", &self.allow)?;
        out.put("backend_id", &self.backend_id)?;
        out.put("backend_kind", &self.backend_kind)?;
        crate::models::codec::put_some(out, "backend_status", &self.backend_status)?;
        out.put("bucket", &self.bucket)?;
        crate::models::codec::put_some(out, "copy_source", &self.copy_source)?;
        out.put("decision_id", &self.decision_id)?;
        crate::models::codec::put_some(out, "delete_keys", &self.delete_keys)?;
        out.put("denied_keys", &self.denied_keys)?;
        crate::models::codec::put_some(out, "object", &self.object)?;
        out.put("obligations", &self.obligations)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("subject", &self.subject)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for S3GatewayDecisionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for S3GatewayDecisionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
