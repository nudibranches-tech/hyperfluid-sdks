// this file is @generated
use serde::{Deserialize, Serialize};

/// Pipeline metadata configuration (common to all pipeline types)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PipelineMetadata {
    /// Whether the pipeline is enabled. A disabled pipeline is created
    /// suspended and runs nothing until it is resumed.
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<String>,

    /// When true, spawn an immediate Job in addition to the CronJob on creation.
    /// Only meaningful for scheduled (non-one_off), enabled pipelines.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub trigger_immediate_run: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
