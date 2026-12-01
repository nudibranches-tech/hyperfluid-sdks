// this file is @generated

/// A member opened a request.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestCreatedLog {
    /// `permission`, `approval_rule_change`, ...
    pub kind: String,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// `users.id` of the requester.
    pub requester_id: uuid::Uuid,

    pub required_approvals: i32,

    /// The approval rule the request resolved at creation.
    pub rule_key: String,

    /// A one-line description of what is asked, built from the payload.
    pub summary: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestCreatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<String>,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        requester_id: uuid::Uuid,
        required_approvals: i32,
        rule_key: impl Into<String>,
        summary: impl Into<String>,
    ) -> Self {
        Self {
            kind: kind.into(),
            organization_id,
            request_id,
            requester_id,
            required_approvals,
            rule_key: rule_key.into(),
            summary: summary.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestCreatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("organization_id")?;
        let field_2 = fields.required("request_id")?;
        let field_3 = fields.required("requester_id")?;
        let field_4 = fields.required("required_approvals")?;
        let field_5 = fields.required("rule_key")?;
        let field_6 = fields.required("summary")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            organization_id: field_1,
            request_id: field_2,
            requester_id: field_3,
            required_approvals: field_4,
            rule_key: field_5,
            summary: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestCreatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        out.put("requester_id", &self.requester_id)?;
        out.put("required_approvals", &self.required_approvals)?;
        out.put("rule_key", &self.rule_key)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestCreatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestCreatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
