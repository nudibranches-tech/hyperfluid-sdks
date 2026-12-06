// this file is @generated
use super::person_name::PersonName;

/// Who already holds what is asked on the scope.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HoldersSummary {
    /// Members holding it only through a grant of their own.
    pub direct: i32,

    /// Their names, only for a viewer who holds `grant:read` on the scope.
    pub names: Option<Vec<PersonName>>,

    /// Members holding it only through a group.
    pub via_group: i32,

    /// Members holding it through a role binding (an organization-wide role
    /// included), each counted once.
    pub via_role: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HoldersSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(direct: i32, via_group: i32, via_role: i32) -> Self {
        Self {
            direct,
            names: None,
            via_group,
            via_role,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HoldersSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("direct")?;
        let field_1 = fields.optional("names")?;
        let field_2 = fields.required("via_group")?;
        let field_3 = fields.required("via_role")?;
        let rest = fields.rest()?;
        Ok(Self {
            direct: field_0,
            names: field_1,
            via_group: field_2,
            via_role: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HoldersSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("direct", &self.direct)?;
        crate::models::codec::put_some(out, "names", &self.names)?;
        out.put("via_group", &self.via_group)?;
        out.put("via_role", &self.via_role)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HoldersSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HoldersSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
