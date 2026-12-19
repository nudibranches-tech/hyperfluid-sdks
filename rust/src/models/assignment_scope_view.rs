// this file is @generated
use super::{invitation_environment_ref::InvitationEnvironmentRef, scope_kind::ScopeKind};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AssignmentScopeView {
    /// Every environment of the assignment; empty for the whole organization.
    pub environments: Vec<InvitationEnvironmentRef>,

    pub r#type: ScopeKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssignmentScopeView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(environments: Vec<InvitationEnvironmentRef>, r#type: impl Into<ScopeKind>) -> Self {
        Self {
            environments,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AssignmentScopeView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("environments")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            environments: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AssignmentScopeView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("environments", &self.environments)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AssignmentScopeView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AssignmentScopeView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
