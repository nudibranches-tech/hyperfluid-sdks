// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OptionProbability {
    pub label: String,

    pub probability: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OptionProbability {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(label: impl Into<String>, probability: f64) -> Self {
        Self {
            label: label.into(),
            probability,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OptionProbability {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("label")?;
        let field_1 = fields.required("probability")?;
        let rest = fields.rest()?;
        Ok(Self {
            label: field_0,
            probability: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OptionProbability {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("label", &self.label)?;
        out.put("probability", &self.probability)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OptionProbability {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OptionProbability {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
