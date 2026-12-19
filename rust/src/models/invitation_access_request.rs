// this file is @generated
use super::invitation_role_assignment::InvitationRoleAssignment;

/// What an invitation gives, as the client writes it.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct InvitationAccessRequest {
    /// Must be true to send no role and no group: an invitation that gives nothing is a
    /// member with no access.
    pub allow_empty: Option<bool>,

    /// At most 20; a role appears at most once.
    pub assignments: Option<Vec<InvitationRoleAssignment>>,

    /// At most 20 groups of the organization.
    pub group_ids: Option<Vec<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationAccessRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allow_empty: None,
            assignments: None,
            group_ids: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_empty`.
    #[must_use]
    pub fn allow_empty(mut self, allow_empty: impl Into<bool>) -> Self {
        self.allow_empty = Some(allow_empty.into());
        self
    }

    /// Sets `assignments`.
    #[must_use]
    pub fn assignments(mut self, assignments: impl Into<Vec<InvitationRoleAssignment>>) -> Self {
        self.assignments = Some(assignments.into());
        self
    }

    /// Sets `group_ids`.
    #[must_use]
    pub fn group_ids(mut self, group_ids: impl Into<Vec<uuid::Uuid>>) -> Self {
        self.group_ids = Some(group_ids.into());
        self
    }
}

impl crate::models::codec::Decode for InvitationAccessRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allow_empty")?;
        let field_1 = fields.optional("assignments")?;
        let field_2 = fields.optional("group_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_empty: field_0,
            assignments: field_1,
            group_ids: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationAccessRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allow_empty", &self.allow_empty)?;
        crate::models::codec::put_some(out, "assignments", &self.assignments)?;
        crate::models::codec::put_some(out, "group_ids", &self.group_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationAccessRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationAccessRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
