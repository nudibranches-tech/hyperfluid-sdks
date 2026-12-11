// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PageMemberItemsItem {
    pub connections: Vec<String>,

    pub email: Option<String>,

    pub first_name: Option<String>,

    pub last_name: Option<String>,

    pub roles: Vec<String>,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PageMemberItemsItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(connections: Vec<String>, roles: Vec<String>, user_id: impl Into<String>) -> Self {
        Self {
            connections,
            email: None,
            first_name: None,
            last_name: None,
            roles,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PageMemberItemsItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connections")?;
        let field_1 = fields.optional("email")?;
        let field_2 = fields.optional("first_name")?;
        let field_3 = fields.optional("last_name")?;
        let field_4 = fields.required("roles")?;
        let field_5 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            connections: field_0,
            email: field_1,
            first_name: field_2,
            last_name: field_3,
            roles: field_4,
            user_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PageMemberItemsItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connections", &self.connections)?;
        crate::models::codec::put_some(out, "email", &self.email)?;
        crate::models::codec::put_some(out, "first_name", &self.first_name)?;
        crate::models::codec::put_some(out, "last_name", &self.last_name)?;
        out.put("roles", &self.roles)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PageMemberItemsItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PageMemberItemsItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
