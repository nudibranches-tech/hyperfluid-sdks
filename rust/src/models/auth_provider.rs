// this file is @generated

/// Identity provider of a container app's sign-in.
#[derive(Clone, Debug, PartialEq)]
pub struct AuthProvider {
    /// A `UserPool` of the app's harbor, by name.
    pub user_pool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthProvider {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(user_pool: impl Into<String>) -> Self {
        Self {
            user_pool: user_pool.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuthProvider {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("userPool")?;
        let rest = fields.rest()?;
        Ok(Self {
            user_pool: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuthProvider {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("userPool", &self.user_pool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuthProvider {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuthProvider {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
