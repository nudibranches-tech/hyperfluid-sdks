// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSavedQueryRequest {
    /// Whether the schedule gets its default "keeps failing" alert rule.
    /// Omitted means yes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alert_on_failure: Option<bool>,

    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Cron expression. Omitted or `null` means the query only runs on demand.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<String>,

    /// The service account the schedule runs as. Required whenever `schedule`
    /// is set, ignored otherwise — an on-demand query runs on its caller's own
    /// token and needs no standing identity.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_id: Option<uuid::Uuid>,

    pub sql_text: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    pub title: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub visibility: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSavedQueryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        sql_text: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            alert_on_failure: None,
            data_dock_id,
            description: None,
            schedule: None,
            service_account_id: None,
            sql_text: sql_text.into(),
            tags: None,
            title: title.into(),
            visibility: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `alert_on_failure`.
    #[must_use]
    pub fn alert_on_failure(mut self, alert_on_failure: impl Into<bool>) -> Self {
        self.alert_on_failure = Some(alert_on_failure.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }

    /// Sets `service_account_id`.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(service_account_id.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `visibility`.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<String>) -> Self {
        self.visibility = Some(visibility.into());
        self
    }
}
