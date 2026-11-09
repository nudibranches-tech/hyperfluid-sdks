// this file is @generated

/// Count of denials for a resource.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceDenialCount {
    pub count: i64,

    pub resource_path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceDenialCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, resource_path: impl Into<String>) -> Self {
        Self {
            count,
            resource_path: resource_path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceDenialCount {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("resource_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            resource_path: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceDenialCount {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("resource_path", &self.resource_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceDenialCount {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceDenialCount {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
