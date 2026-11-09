// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SecurityDecisionLogResponse {
    pub client_ip: Option<String>,

    pub data_dock_id: Option<uuid::Uuid>,

    pub decision: String,

    pub decision_reason: Option<String>,

    pub evaluated_restrictions: Option<serde_json::Value>,

    pub evaluated_switches: serde_json::Value,

    pub operation: String,

    pub query_hash: Option<String>,

    pub request_id: Option<uuid::Uuid>,

    pub resource_path: String,

    pub resource_type: String,

    pub user_agent: Option<String>,

    pub user_context: serde_json::Value,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecurityDecisionLogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision: impl Into<String>,
        evaluated_switches: serde_json::Value,
        operation: impl Into<String>,
        resource_path: impl Into<String>,
        resource_type: impl Into<String>,
        user_context: serde_json::Value,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            client_ip: None,
            data_dock_id: None,
            decision: decision.into(),
            decision_reason: None,
            evaluated_restrictions: None,
            evaluated_switches,
            operation: operation.into(),
            query_hash: None,
            request_id: None,
            resource_path: resource_path.into(),
            resource_type: resource_type.into(),
            user_agent: None,
            user_context,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SecurityDecisionLogResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("client_ip")?;
        let field_1 = fields.optional("data_dock_id")?;
        let field_2 = fields.required("decision")?;
        let field_3 = fields.optional("decision_reason")?;
        let field_4 = fields.optional("evaluated_restrictions")?;
        let field_5 = fields.required("evaluated_switches")?;
        let field_6 = fields.required("operation")?;
        let field_7 = fields.optional("query_hash")?;
        let field_8 = fields.optional("request_id")?;
        let field_9 = fields.required("resource_path")?;
        let field_10 = fields.required("resource_type")?;
        let field_11 = fields.optional("user_agent")?;
        let field_12 = fields.required("user_context")?;
        let field_13 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_ip: field_0,
            data_dock_id: field_1,
            decision: field_2,
            decision_reason: field_3,
            evaluated_restrictions: field_4,
            evaluated_switches: field_5,
            operation: field_6,
            query_hash: field_7,
            request_id: field_8,
            resource_path: field_9,
            resource_type: field_10,
            user_agent: field_11,
            user_context: field_12,
            user_id: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SecurityDecisionLogResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_ip", &self.client_ip)?;
        crate::models::codec::put_some(out, "data_dock_id", &self.data_dock_id)?;
        out.put("decision", &self.decision)?;
        crate::models::codec::put_some(out, "decision_reason", &self.decision_reason)?;
        crate::models::codec::put_some(
            out,
            "evaluated_restrictions",
            &self.evaluated_restrictions,
        )?;
        out.put("evaluated_switches", &self.evaluated_switches)?;
        out.put("operation", &self.operation)?;
        crate::models::codec::put_some(out, "query_hash", &self.query_hash)?;
        crate::models::codec::put_some(out, "request_id", &self.request_id)?;
        out.put("resource_path", &self.resource_path)?;
        out.put("resource_type", &self.resource_type)?;
        crate::models::codec::put_some(out, "user_agent", &self.user_agent)?;
        out.put("user_context", &self.user_context)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SecurityDecisionLogResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SecurityDecisionLogResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
