// this file is @generated
use super::{access_mode::AccessMode, summary_role::SummaryRole};

/// What an invitation will give, for the list and the public preview.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvitationAccessSummary {
    pub group_count: i32,

    /// Every group, by name: at most `MAX_GROUPS`. Empty on the public preview.
    pub group_names: Option<Vec<String>>,

    pub mode: AccessMode,

    pub roles: Vec<SummaryRole>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationAccessSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(group_count: i32, mode: impl Into<AccessMode>, roles: Vec<SummaryRole>) -> Self {
        Self {
            group_count,
            group_names: None,
            mode: mode.into(),
            roles,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationAccessSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("group_count")?;
        let field_1 = fields.optional("group_names")?;
        let field_2 = fields.required("mode")?;
        let field_3 = fields.required("roles")?;
        let rest = fields.rest()?;
        Ok(Self {
            group_count: field_0,
            group_names: field_1,
            mode: field_2,
            roles: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationAccessSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("group_count", &self.group_count)?;
        crate::models::codec::put_some(out, "group_names", &self.group_names)?;
        out.put("mode", &self.mode)?;
        out.put("roles", &self.roles)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationAccessSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationAccessSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
