// this file is @generated

/// Pipeline metadata configuration (common to all pipeline types)
#[derive(Clone, Debug, PartialEq)]
pub struct PipelineMetadata {
    /// Whether the pipeline is enabled. A disabled pipeline is created
    /// suspended and runs nothing until it is resumed.
    pub enabled: Option<bool>,

    /// The harbor the pipeline belongs to; the pipeline runs in that harbor's
    /// namespace.
    pub harbor_id: uuid::Uuid,

    /// Wall-clock budget for one run, in minutes (1..=1440).
    ///
    /// Omit it — the default — to let the run's budget follow its own cadence:
    /// three times the schedule's interval, clamped into 15 minutes ..= 6 hours.
    /// Set it for the run that genuinely needs longer than its cadence suggests,
    /// such as a bulk ingest on a tight polling schedule.
    pub max_duration_minutes: Option<i32>,

    /// Pipeline name
    pub name: String,

    /// Organization ID
    pub organization_id: uuid::Uuid,

    /// Organization slug (used for Keycloak realm)
    pub organization_slug: String,

    /// Cron expression (5-field) or "one_off" for a one-time run.
    ///
    /// Omit it to get the pipeline type's own default cadence — every ten
    /// minutes for most, every six hours for the context enricher — which is
    /// the value each of them used to apply. Send `"one_off"` explicitly to ask
    /// for a single run.
    pub schedule: Option<String>,

    /// When true, spawn an immediate Job in addition to the CronJob on creation.
    /// Only meaningful for scheduled (non-one_off), enabled pipelines.
    pub trigger_immediate_run: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        organization_slug: impl Into<String>,
    ) -> Self {
        Self {
            enabled: None,
            harbor_id,
            max_duration_minutes: None,
            name: name.into(),
            organization_id,
            organization_slug: organization_slug.into(),
            schedule: None,
            trigger_immediate_run: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `max_duration_minutes`.
    #[must_use]
    pub fn max_duration_minutes(mut self, max_duration_minutes: impl Into<i32>) -> Self {
        self.max_duration_minutes = Some(max_duration_minutes.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }

    /// Sets `trigger_immediate_run`.
    #[must_use]
    pub fn trigger_immediate_run(mut self, trigger_immediate_run: impl Into<bool>) -> Self {
        self.trigger_immediate_run = Some(trigger_immediate_run.into());
        self
    }
}

impl crate::models::codec::Decode for PipelineMetadata {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("enabled")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.optional("max_duration_minutes")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("organization_slug")?;
        let field_6 = fields.optional("schedule")?;
        let field_7 = fields.optional("trigger_immediate_run")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            harbor_id: field_1,
            max_duration_minutes: field_2,
            name: field_3,
            organization_id: field_4,
            organization_slug: field_5,
            schedule: field_6,
            trigger_immediate_run: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineMetadata {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("organization_slug", &self.organization_slug)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "trigger_immediate_run", &self.trigger_immediate_run)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineMetadata {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineMetadata {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
