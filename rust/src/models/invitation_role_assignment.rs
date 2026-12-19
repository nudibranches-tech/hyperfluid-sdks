// this file is @generated
use super::invitation_scope::InvitationScope;

#[derive(Clone, Debug, PartialEq)]
pub struct InvitationRoleAssignment {
    pub role_id: uuid::Uuid,

    pub scope: InvitationScope,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvitationRoleAssignment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(role_id: uuid::Uuid, scope: impl Into<InvitationScope>) -> Self {
        Self {
            role_id,
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvitationRoleAssignment {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("role_id")?;
        let field_1 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            role_id: field_0,
            scope: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvitationRoleAssignment {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("role_id", &self.role_id)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvitationRoleAssignment {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvitationRoleAssignment {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
