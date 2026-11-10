// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateSavedQueryRequest {
    /// Whether the schedule gets its default "keeps failing" alert rule.
    /// Omitted means yes.
    pub alert_on_failure: Option<Option<bool>>,

    pub data_dock_id: uuid::Uuid,

    pub description: Option<Option<String>>,

    /// Cron expression. Omitted or `null` means the query only runs on demand.
    pub schedule: Option<Option<String>>,

    /// The service account the schedule runs as. Required whenever `schedule`
    /// is set, ignored otherwise — an on-demand query runs on its caller's own
    /// token and needs no standing identity.
    pub service_account_id: Option<Option<uuid::Uuid>>,

    pub sql_text: String,

    pub tags: Option<Option<Vec<String>>>,

    pub title: String,

    pub visibility: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
        self.alert_on_failure = Some(Some(alert_on_failure.into()));
        self
    }

    /// Sends `alert_on_failure` as `null`, clearing it.
    #[must_use]
    pub fn clear_alert_on_failure(mut self) -> Self {
        self.alert_on_failure = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(Some(schedule.into()));
        self
    }

    /// Sends `schedule` as `null`, clearing it.
    #[must_use]
    pub fn clear_schedule(mut self) -> Self {
        self.schedule = Some(None);
        self
    }

    /// Sets `service_account_id`.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(Some(service_account_id.into()));
        self
    }

    /// Sends `service_account_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_service_account_id(mut self) -> Self {
        self.service_account_id = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }

    /// Sets `visibility`.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<String>) -> Self {
        self.visibility = Some(Some(visibility.into()));
        self
    }

    /// Sends `visibility` as `null`, clearing it.
    #[must_use]
    pub fn clear_visibility(mut self) -> Self {
        self.visibility = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateSavedQueryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("alert_on_failure")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.nullable("schedule")?;
        let field_4 = fields.nullable("service_account_id")?;
        let field_5 = fields.required("sql_text")?;
        let field_6 = fields.nullable("tags")?;
        let field_7 = fields.required("title")?;
        let field_8 = fields.nullable("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            alert_on_failure: field_0,
            data_dock_id: field_1,
            description: field_2,
            schedule: field_3,
            service_account_id: field_4,
            sql_text: field_5,
            tags: field_6,
            title: field_7,
            visibility: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSavedQueryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "alert_on_failure", &self.alert_on_failure)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        out.put("sql_text", &self.sql_text)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        out.put("title", &self.title)?;
        crate::models::codec::put_some(out, "visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSavedQueryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSavedQueryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
