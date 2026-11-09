// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeleteDirectoryResponse {
    /// Number of secrets deleted under the prefix.
    pub deleted: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeleteDirectoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(deleted: i64) -> Self {
        Self {
            deleted,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeleteDirectoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("deleted")?;
        let rest = fields.rest()?;
        Ok(Self {
            deleted: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeleteDirectoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("deleted", &self.deleted)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeleteDirectoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeleteDirectoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
