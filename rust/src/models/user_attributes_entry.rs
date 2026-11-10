// this file is @generated

/// Entry for a single user's attributes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserAttributesEntry {
    /// List of attributes in `namespace::value` format.
    pub attributes: Vec<String>,

    /// User ID.
    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserAttributesEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>, user_id: uuid::Uuid) -> Self {
        Self {
            attributes,
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserAttributesEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attributes")?;
        let field_1 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            attributes: field_0,
            user_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserAttributesEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attributes", &self.attributes)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserAttributesEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserAttributesEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
