// this file is @generated

/// Replace the hosts allowed for the product's Builder sessions (to take some away).
#[derive(Clone, Debug, PartialEq)]
pub struct SetBuilderEgressRequest {
    pub fqdns: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetBuilderEgressRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdns: Vec<String>) -> Self {
        Self {
            fqdns,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetBuilderEgressRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fqdns")?;
        let rest = fields.rest()?;
        Ok(Self {
            fqdns: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetBuilderEgressRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fqdns", &self.fqdns)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetBuilderEgressRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetBuilderEgressRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
