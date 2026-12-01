// this file is @generated

/// One point of a series. `value: null` is a gap: no sample, which is not zero.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TrafficPoint {
    pub at: chrono::DateTime<chrono::Utc>,

    pub value: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrafficPoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: chrono::DateTime<chrono::Utc>) -> Self {
        Self {
            at,
            value: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TrafficPoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.optional("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            value: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrafficPoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrafficPoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrafficPoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
