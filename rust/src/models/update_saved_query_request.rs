// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateSavedQueryRequest {
    /// Omitted leaves the alert choice unchanged.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alert_on_failure: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Absent = keep the current schedule; `null` = unschedule the query;
    /// a string = replace the cron.
    ///
    /// This is a double option on purpose. With a plain `Option<String>` serde
    /// folds "absent" and "explicit null" together, and the repository's
    /// `.or(current)` fallback then writes the old cron back — which left no
    /// request at all that could stop a scheduled query.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub schedule: Option<String>,

    /// Absent = keep the current account; a value = reassign the schedule to
    /// it. Deliberately *not* a double option: there is no request that
    /// detaches an account while leaving the schedule active, because that
    /// would be a schedule nothing can authorize. Clearing the `schedule`
    /// clears this alongside it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub sql_text: Option<String>,

    /// Omitted leaves suspended state unchanged. `Some(false)` (an explicit
    /// resume) with no schedule text change also recomputes `next_run_at`
    /// fresh from now, rather than firing immediately on a stale, long-past
    /// value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub suspended: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub visibility: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSavedQueryRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            alert_on_failure: None,
            description: None,
            schedule: None,
            service_account_id: None,
            sql_text: None,
            suspended: None,
            tags: None,
            title: None,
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

    /// Sets `sql_text`.
    #[must_use]
    pub fn sql_text(mut self, sql_text: impl Into<String>) -> Self {
        self.sql_text = Some(sql_text.into());
        self
    }

    /// Sets `suspended`.
    #[must_use]
    pub fn suspended(mut self, suspended: impl Into<bool>) -> Self {
        self.suspended = Some(suspended.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `title`.
    #[must_use]
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(title.into());
        self
    }

    /// Sets `visibility`.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<String>) -> Self {
        self.visibility = Some(visibility.into());
        self
    }
}
