// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateSavedQueryRequest {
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
}
