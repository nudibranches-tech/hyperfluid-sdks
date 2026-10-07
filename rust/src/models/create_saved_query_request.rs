// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSavedQueryRequest {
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
}
