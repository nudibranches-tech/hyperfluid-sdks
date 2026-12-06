// this file is @generated

/// The organization's own typical use of a model for one hour of the week.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OwnUsageCell {
    /// Average tokens per week-hour over the window.
    pub average_tokens: f64,

    pub hour: i32,

    pub weekday: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OwnUsageCell {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(average_tokens: f64, hour: i32, weekday: i32) -> Self {
        Self {
            average_tokens,
            hour,
            weekday,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OwnUsageCell {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("average_tokens")?;
        let field_1 = fields.required("hour")?;
        let field_2 = fields.required("weekday")?;
        let rest = fields.rest()?;
        Ok(Self {
            average_tokens: field_0,
            hour: field_1,
            weekday: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OwnUsageCell {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("average_tokens", &self.average_tokens)?;
        out.put("hour", &self.hour)?;
        out.put("weekday", &self.weekday)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OwnUsageCell {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OwnUsageCell {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
