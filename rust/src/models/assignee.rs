// this file is @generated
use super::{assignee_kind::AssigneeKind, product_role::ProductRole};

/// Who must act: a person, a team, a role (with the team that holds it), or the AI on behalf of a
/// person.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Assignee {
    /// The user or the group.
    pub id: Option<uuid::Uuid>,

    pub kind: AssigneeKind,

    /// The person the AI works for.
    pub on_behalf_of: Option<uuid::Uuid>,

    pub role: Option<ProductRole>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Assignee {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<AssigneeKind>) -> Self {
        Self {
            id: None,
            kind: kind.into(),
            on_behalf_of: None,
            role: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Assignee {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.optional("on_behalf_of")?;
        let field_3 = fields.optional("role")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            on_behalf_of: field_2,
            role: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Assignee {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "on_behalf_of", &self.on_behalf_of)?;
        crate::models::codec::put_some(out, "role", &self.role)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Assignee {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Assignee {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
