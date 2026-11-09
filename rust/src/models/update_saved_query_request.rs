// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateSavedQueryRequest {
    /// Omitted leaves the alert choice unchanged.
    pub alert_on_failure: Option<Option<bool>>,

    pub description: Option<Option<String>>,

    /// Absent = keep the current schedule; `null` = unschedule the query;
    /// a string = replace the cron.
    ///
    /// This is a double option on purpose. With a plain `Option<String>` serde
    /// folds "absent" and "explicit null" together, and the repository's
    /// `.or(current)` fallback then writes the old cron back — which left no
    /// request at all that could stop a scheduled query.
    pub schedule: Option<Option<String>>,

    /// Absent = keep the current account; a value = reassign the schedule to
    /// it. Deliberately *not* a double option: there is no request that
    /// detaches an account while leaving the schedule active, because that
    /// would be a schedule nothing can authorize. Clearing the `schedule`
    /// clears this alongside it.
    pub service_account_id: Option<Option<uuid::Uuid>>,

    pub sql_text: Option<Option<String>>,

    /// Omitted leaves suspended state unchanged. `Some(false)` (an explicit
    /// resume) with no schedule text change also recomputes `next_run_at`
    /// fresh from now, rather than firing immediately on a stale, long-past
    /// value.
    pub suspended: Option<Option<bool>>,

    pub tags: Option<Option<Vec<String>>>,

    pub title: Option<Option<String>>,

    pub visibility: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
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

    /// Sets `sql_text`.
    #[must_use]
    pub fn sql_text(mut self, sql_text: impl Into<String>) -> Self {
        self.sql_text = Some(Some(sql_text.into()));
        self
    }

    /// Sends `sql_text` as `null`, clearing it.
    #[must_use]
    pub fn clear_sql_text(mut self) -> Self {
        self.sql_text = Some(None);
        self
    }

    /// Sets `suspended`.
    #[must_use]
    pub fn suspended(mut self, suspended: impl Into<bool>) -> Self {
        self.suspended = Some(Some(suspended.into()));
        self
    }

    /// Sends `suspended` as `null`, clearing it.
    #[must_use]
    pub fn clear_suspended(mut self) -> Self {
        self.suspended = Some(None);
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

    /// Sets `title`.
    #[must_use]
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(Some(title.into()));
        self
    }

    /// Sends `title` as `null`, clearing it.
    #[must_use]
    pub fn clear_title(mut self) -> Self {
        self.title = Some(None);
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

impl crate::models::codec::Decode for UpdateSavedQueryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("alert_on_failure")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("schedule")?;
        let field_3 = fields.nullable("service_account_id")?;
        let field_4 = fields.nullable("sql_text")?;
        let field_5 = fields.nullable("suspended")?;
        let field_6 = fields.nullable("tags")?;
        let field_7 = fields.nullable("title")?;
        let field_8 = fields.nullable("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            alert_on_failure: field_0,
            description: field_1,
            schedule: field_2,
            service_account_id: field_3,
            sql_text: field_4,
            suspended: field_5,
            tags: field_6,
            title: field_7,
            visibility: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateSavedQueryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "alert_on_failure", &self.alert_on_failure)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "sql_text", &self.sql_text)?;
        crate::models::codec::put_some(out, "suspended", &self.suspended)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::put_some(out, "visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateSavedQueryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateSavedQueryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
