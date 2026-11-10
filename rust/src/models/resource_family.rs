// this file is @generated

/// One node of the resource hierarchy: a family and the family it nests under.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceFamily {
    /// Family key, e.g. `secret`, `data_dock`, `bucket`.
    pub family: String,

    /// The family this one nests under (ancestor grants cascade down), or `null`
    /// for a root / org-scoped family.
    pub parent: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceFamily {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(family: impl Into<String>) -> Self {
        Self {
            family: family.into(),
            parent: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceFamily {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("family")?;
        let field_1 = fields.optional("parent")?;
        let rest = fields.rest()?;
        Ok(Self {
            family: field_0,
            parent: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceFamily {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("family", &self.family)?;
        crate::models::codec::put_some(out, "parent", &self.parent)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceFamily {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceFamily {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
