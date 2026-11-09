// this file is @generated
use super::user_attributes_entry::UserAttributesEntry;

/// Response for organization-wide user attributes (grouped by user).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgUserAttributesResponse {
    /// Map of user_id to their attributes.
    pub users: Vec<UserAttributesEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgUserAttributesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(users: Vec<UserAttributesEntry>) -> Self {
        Self {
            users,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgUserAttributesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("users")?;
        let rest = fields.rest()?;
        Ok(Self {
            users: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgUserAttributesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("users", &self.users)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgUserAttributesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgUserAttributesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
