// this file is @generated
use super::{
    register_person::RegisterPerson, register_route::RegisterRoute, request_payload::RequestPayload,
};

/// One line of the register: a request, or a change of access made outside one.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestRegisterItem {
    pub applied_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Approvals that count.
    pub approvals: i32,

    pub approvers: Vec<RegisterPerson>,

    pub closure: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub decided_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    /// The request kind, or the kind of direct change.
    pub kind: String,

    /// The organization's name when the entry was recorded: it survives the
    /// organization's deletion.
    pub organization_name: Option<String>,

    pub payload: Option<RequestPayload>,

    pub person: Option<RegisterPerson>,

    pub required_approvals: Option<i32>,

    pub route: RegisterRoute,

    pub rule_key: Option<String>,

    /// The request's state; absent for a direct change.
    pub state: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestRegisterItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: i32,
        approvers: Vec<RegisterPerson>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: impl Into<String>,
        route: impl Into<RegisterRoute>,
    ) -> Self {
        Self {
            applied_at: None,
            approvals,
            approvers,
            closure: None,
            created_at,
            decided_at: None,
            id,
            kind: kind.into(),
            organization_name: None,
            payload: None,
            person: None,
            required_approvals: None,
            route: route.into(),
            rule_key: None,
            state: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestRegisterItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied_at")?;
        let field_1 = fields.required("approvals")?;
        let field_2 = fields.required("approvers")?;
        let field_3 = fields.optional("closure")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.optional("decided_at")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("kind")?;
        let field_8 = fields.optional("organization_name")?;
        let field_9 = fields.optional("payload")?;
        let field_10 = fields.optional("person")?;
        let field_11 = fields.optional("required_approvals")?;
        let field_12 = fields.required("route")?;
        let field_13 = fields.optional("rule_key")?;
        let field_14 = fields.optional("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied_at: field_0,
            approvals: field_1,
            approvers: field_2,
            closure: field_3,
            created_at: field_4,
            decided_at: field_5,
            id: field_6,
            kind: field_7,
            organization_name: field_8,
            payload: field_9,
            person: field_10,
            required_approvals: field_11,
            route: field_12,
            rule_key: field_13,
            state: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestRegisterItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied_at", &self.applied_at)?;
        out.put("approvals", &self.approvals)?;
        out.put("approvers", &self.approvers)?;
        crate::models::codec::put_some(out, "closure", &self.closure)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "decided_at", &self.decided_at)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "organization_name", &self.organization_name)?;
        crate::models::codec::put_some(out, "payload", &self.payload)?;
        crate::models::codec::put_some(out, "person", &self.person)?;
        crate::models::codec::put_some(out, "required_approvals", &self.required_approvals)?;
        out.put("route", &self.route)?;
        crate::models::codec::put_some(out, "rule_key", &self.rule_key)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestRegisterItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestRegisterItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
