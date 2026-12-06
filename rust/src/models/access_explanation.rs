// this file is @generated
use super::{
    explain_reason::ExplainReason, open_request_ref_view::OpenRequestRefView,
    system_role::SystemRole,
};

/// Whether you may do something, and if not, why and what asking involves.
/// About your own access only; a resource you cannot read and one that does
/// not exist get the same answer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessExplanation {
    pub action: String,

    pub allowed: bool,

    /// Members other than you who could approve: 0, 1, 2, or 3 for "3 or
    /// more". Absent on an environment you cannot read.
    pub approver_count: Option<i32>,

    pub min_role: SystemRole,

    /// The roles you hold that reach the resource, by name.
    pub my_roles_here: Vec<String>,

    pub open_request: Option<OpenRequestRefView>,

    pub reason: ExplainReason,

    /// Asking would open a request.
    pub requestable: bool,

    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessExplanation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        allowed: bool,
        min_role: impl Into<SystemRole>,
        my_roles_here: Vec<String>,
        reason: impl Into<ExplainReason>,
        requestable: bool,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            allowed,
            approver_count: None,
            min_role: min_role.into(),
            my_roles_here,
            open_request: None,
            reason: reason.into(),
            requestable,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessExplanation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("allowed")?;
        let field_2 = fields.optional("approver_count")?;
        let field_3 = fields.required("min_role")?;
        let field_4 = fields.required("my_roles_here")?;
        let field_5 = fields.optional("open_request")?;
        let field_6 = fields.required("reason")?;
        let field_7 = fields.required("requestable")?;
        let field_8 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            allowed: field_1,
            approver_count: field_2,
            min_role: field_3,
            my_roles_here: field_4,
            open_request: field_5,
            reason: field_6,
            requestable: field_7,
            resource_id: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessExplanation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("allowed", &self.allowed)?;
        crate::models::codec::put_some(out, "approver_count", &self.approver_count)?;
        out.put("min_role", &self.min_role)?;
        out.put("my_roles_here", &self.my_roles_here)?;
        crate::models::codec::put_some(out, "open_request", &self.open_request)?;
        out.put("reason", &self.reason)?;
        out.put("requestable", &self.requestable)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessExplanation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessExplanation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
