// this file is @generated
use super::role::Role;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListRolesResponseData {
    pub roles: Vec<Role>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListRolesResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(roles: Vec<Role>) -> Self {
        Self {
            roles,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListRolesResponseData {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("roles")?;
        let rest = fields.rest()?;
        Ok(Self {
            roles: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListRolesResponseData {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("roles", &self.roles)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListRolesResponseData {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListRolesResponseData {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
