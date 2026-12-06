// this file is @generated

/// The role carrying an access.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RoleRef {
    pub id: uuid::Uuid,

    pub name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RoleRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: uuid::Uuid) -> Self {
        Self {
            id,
            name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RoleRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.optional("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RoleRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RoleRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RoleRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
