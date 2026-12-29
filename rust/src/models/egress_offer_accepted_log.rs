// this file is @generated

/// A reviewer accepted an offer of the platform: the platform rule is enabled
/// for the organization by reference.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressOfferAcceptedLog {
    pub platform_rule: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressOfferAcceptedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(platform_rule: impl Into<String>) -> Self {
        Self {
            platform_rule: platform_rule.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressOfferAcceptedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("platform_rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            platform_rule: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressOfferAcceptedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("platform_rule", &self.platform_rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressOfferAcceptedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressOfferAcceptedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
