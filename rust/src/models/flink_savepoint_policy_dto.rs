// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct FlinkSavepointPolicyDto {
    pub interval_minutes: Option<i32>,

    pub retention: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkSavepointPolicyDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            interval_minutes: None,
            retention: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `interval_minutes`.
    #[must_use]
    pub fn interval_minutes(mut self, interval_minutes: impl Into<i32>) -> Self {
        self.interval_minutes = Some(interval_minutes.into());
        self
    }

    /// Sets `retention`.
    #[must_use]
    pub fn retention(mut self, retention: impl Into<i32>) -> Self {
        self.retention = Some(retention.into());
        self
    }
}

impl crate::models::codec::Decode for FlinkSavepointPolicyDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("interval_minutes")?;
        let field_1 = fields.optional("retention")?;
        let rest = fields.rest()?;
        Ok(Self {
            interval_minutes: field_0,
            retention: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkSavepointPolicyDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "interval_minutes", &self.interval_minutes)?;
        crate::models::codec::put_some(out, "retention", &self.retention)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkSavepointPolicyDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkSavepointPolicyDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
