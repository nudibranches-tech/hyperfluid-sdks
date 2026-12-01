// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OpaDecisionLog {
    pub bundles: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub decision_id: String,

    pub delegated: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub erased: Option<Vec<String>>,

    pub gate: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub gateway: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub input: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub labels: std::collections::HashMap<String, serde_json::Value>,

    pub masked: Option<Vec<String>>,

    pub metrics: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub nd_builtin_cache: Option<bool>,

    pub path: String,

    pub query: Option<String>,

    pub req_id: Option<i64>,

    pub request_context: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub requested_by: String,

    pub result: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub session_event: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub span_id: Option<String>,

    pub timestamp: String,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpaDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision_id: impl Into<String>,
        labels: std::collections::HashMap<String, serde_json::Value>,
        path: impl Into<String>,
        requested_by: impl Into<String>,
        timestamp: impl Into<String>,
    ) -> Self {
        Self {
            bundles: None,
            decision_id: decision_id.into(),
            delegated: None,
            erased: None,
            gate: None,
            gateway: None,
            input: None,
            labels,
            masked: None,
            metrics: None,
            nd_builtin_cache: None,
            path: path.into(),
            query: None,
            req_id: None,
            request_context: None,
            requested_by: requested_by.into(),
            result: None,
            session_event: None,
            span_id: None,
            timestamp: timestamp.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpaDecisionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bundles")?;
        let field_1 = fields.required("decision_id")?;
        let field_2 = fields.optional("delegated")?;
        let field_3 = fields.optional("erased")?;
        let field_4 = fields.optional("gate")?;
        let field_5 = fields.optional("gateway")?;
        let field_6 = fields.optional("input")?;
        let field_7 = fields.required("labels")?;
        let field_8 = fields.optional("masked")?;
        let field_9 = fields.optional("metrics")?;
        let field_10 = fields.optional("nd_builtin_cache")?;
        let field_11 = fields.required("path")?;
        let field_12 = fields.optional("query")?;
        let field_13 = fields.optional("req_id")?;
        let field_14 = fields.optional("request_context")?;
        let field_15 = fields.required("requested_by")?;
        let field_16 = fields.optional("result")?;
        let field_17 = fields.optional("session_event")?;
        let field_18 = fields.optional("span_id")?;
        let field_19 = fields.required("timestamp")?;
        let field_20 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bundles: field_0,
            decision_id: field_1,
            delegated: field_2,
            erased: field_3,
            gate: field_4,
            gateway: field_5,
            input: field_6,
            labels: field_7,
            masked: field_8,
            metrics: field_9,
            nd_builtin_cache: field_10,
            path: field_11,
            query: field_12,
            req_id: field_13,
            request_context: field_14,
            requested_by: field_15,
            result: field_16,
            session_event: field_17,
            span_id: field_18,
            timestamp: field_19,
            trace_id: field_20,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpaDecisionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bundles", &self.bundles)?;
        out.put("decision_id", &self.decision_id)?;
        crate::models::codec::put_some(out, "delegated", &self.delegated)?;
        crate::models::codec::put_some(out, "erased", &self.erased)?;
        crate::models::codec::put_some(out, "gate", &self.gate)?;
        crate::models::codec::put_some(out, "gateway", &self.gateway)?;
        crate::models::codec::put_some(out, "input", &self.input)?;
        out.put("labels", &self.labels)?;
        crate::models::codec::put_some(out, "masked", &self.masked)?;
        crate::models::codec::put_some(out, "metrics", &self.metrics)?;
        crate::models::codec::put_some(out, "nd_builtin_cache", &self.nd_builtin_cache)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "query", &self.query)?;
        crate::models::codec::put_some(out, "req_id", &self.req_id)?;
        crate::models::codec::put_some(out, "request_context", &self.request_context)?;
        out.put("requested_by", &self.requested_by)?;
        crate::models::codec::put_some(out, "result", &self.result)?;
        crate::models::codec::put_some(out, "session_event", &self.session_event)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("timestamp", &self.timestamp)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpaDecisionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpaDecisionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
