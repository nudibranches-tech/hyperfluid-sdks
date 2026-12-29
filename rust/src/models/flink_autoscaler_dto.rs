// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct FlinkAutoscalerDto {
    pub max_parallelism: i32,

    pub min_parallelism: Option<i32>,

    pub target_utilization_percent: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkAutoscalerDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(max_parallelism: i32) -> Self {
        Self {
            max_parallelism,
            min_parallelism: None,
            target_utilization_percent: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `min_parallelism`.
    #[must_use]
    pub fn min_parallelism(mut self, min_parallelism: impl Into<i32>) -> Self {
        self.min_parallelism = Some(min_parallelism.into());
        self
    }

    /// Sets `target_utilization_percent`.
    #[must_use]
    pub fn target_utilization_percent(
        mut self,
        target_utilization_percent: impl Into<i32>,
    ) -> Self {
        self.target_utilization_percent = Some(target_utilization_percent.into());
        self
    }
}

impl crate::models::codec::Decode for FlinkAutoscalerDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("max_parallelism")?;
        let field_1 = fields.optional("min_parallelism")?;
        let field_2 = fields.optional("target_utilization_percent")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_parallelism: field_0,
            min_parallelism: field_1,
            target_utilization_percent: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkAutoscalerDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("max_parallelism", &self.max_parallelism)?;
        crate::models::codec::put_some(out, "min_parallelism", &self.min_parallelism)?;
        crate::models::codec::put_some(
            out,
            "target_utilization_percent",
            &self.target_utilization_percent,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkAutoscalerDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkAutoscalerDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
