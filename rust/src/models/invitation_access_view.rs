// this file is @generated
use super::{access_mode::AccessMode, assignment_view::AssignmentView, group_view::GroupView};

/// Everything the editor needs to show and change the access of a pending invitation.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvitationAccessView {
    pub assignments: Vec<AssignmentView>,

    pub groups: Vec<GroupView>,

    /// The `role_id` of a legacy invitation.
    pub legacy_role_id: Option<uuid::Uuid>,

    pub mode: AccessMode,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationAccessView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        assignments: Vec<AssignmentView>,
        groups: Vec<GroupView>,
        mode: impl Into<AccessMode>,
    ) -> Self {
        Self {
            assignments,
            groups,
            legacy_role_id: None,
            mode: mode.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationAccessView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("assignments")?;
        let field_1 = fields.required("groups")?;
        let field_2 = fields.optional("legacy_role_id")?;
        let field_3 = fields.required("mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            assignments: field_0,
            groups: field_1,
            legacy_role_id: field_2,
            mode: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationAccessView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("assignments", &self.assignments)?;
        out.put("groups", &self.groups)?;
        crate::models::codec::put_some(out, "legacy_role_id", &self.legacy_role_id)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationAccessView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationAccessView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
