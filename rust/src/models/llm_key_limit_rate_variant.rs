// this file is @generated
use super::rate_axis::RateAxis;

/// One rate axis of the key: requests or tokens per minute.
#[derive(Clone, Debug, PartialEq)]
pub struct LlmKeyLimitRateVariant {
    pub axis: RateAxis,

    pub r#type: String,

    pub value: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmKeyLimitRateVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(axis: impl Into<RateAxis>, value: i64) -> Self {
        Self {
            axis: axis.into(),
            r#type: "rate".into(),
            value,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmKeyLimitRateVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("axis")?;
        let field_1 = fields.required("type")?;
        let field_2 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            axis: field_0,
            r#type: field_1,
            value: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmKeyLimitRateVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("axis", &self.axis)?;
        out.put("type", &self.r#type)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmKeyLimitRateVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmKeyLimitRateVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
