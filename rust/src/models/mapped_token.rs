// this file is @generated

/// A token the DTCG import mapped: the DTCG path and the Style field it landed in.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MappedToken {
    pub path: String,

    pub token: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MappedToken {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>, token: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            token: token.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MappedToken {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("path")?;
        let field_1 = fields.required("token")?;
        let rest = fields.rest()?;
        Ok(Self {
            path: field_0,
            token: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MappedToken {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("path", &self.path)?;
        out.put("token", &self.token)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MappedToken {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MappedToken {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
