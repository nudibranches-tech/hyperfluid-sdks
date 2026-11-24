// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ValidationPlan {
    pub deployment: Option<String>,

    pub local: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ValidationPlan {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            deployment: None,
            local: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ValidationPlan {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("deployment")?;
        let field_1 = fields.optional("local")?;
        let rest = fields.rest()?;
        Ok(Self {
            deployment: field_0,
            local: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ValidationPlan {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "deployment", &self.deployment)?;
        crate::models::codec::put_some(out, "local", &self.local)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ValidationPlan {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ValidationPlan {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
