// this file is @generated

/// Request body for PATCH /organizations/{org_id}/pipelines/{pipeline_id}
#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineRequest {
    /// Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand
    /// the budget back to the schedule — three times its interval, clamped into
    /// 15 minutes ..= 6 hours.
    ///
    /// Applied as stated rather than as a patch, like `suspend` beside it: this
    /// is the value the pipeline should end up with. An omitted field therefore
    /// means "automatic", which is what every pipeline had before the column
    /// existed, so a caller written against the older shape is unaffected.
    pub max_duration_minutes: Option<Option<i32>>,

    /// When true the underlying CronJob is suspended (no new runs will be scheduled).
    pub suspend: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(suspend: bool) -> Self {
        Self {
            max_duration_minutes: None,
            suspend,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(Some(max_duration_minutes.into()));
        self
    }

    /// Sends `max_duration_minutes` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_duration_minutes(mut self) -> Self {
        self.max_duration_minutes = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("max_duration_minutes")?;
        let field_1 = fields.required("suspend")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_duration_minutes: field_0,
            suspend: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("suspend", &self.suspend)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
