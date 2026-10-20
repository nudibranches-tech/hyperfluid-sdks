// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsAudit::list_dev_workstation_audit_transcript`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions {
    /// Restrict to one actor. The common review is "what did this person do".
    pub actor: Option<uuid::Uuid>,
    /// The `start_date` query parameter.
    pub start_date: Option<chrono::DateTime<chrono::Utc>>,
    /// The `end_date` query parameter.
    pub end_date: Option<chrono::DateTime<chrono::Utc>>,
    /// The `page` query parameter.
    pub page: Option<i64>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
}

impl DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            actor: None,
            start_date: None,
            end_date: None,
            page: None,
            limit: None,
        }
    }

    /// Sets the `actor` query parameter.
    #[must_use]
    pub fn actor(mut self, actor: impl Into<uuid::Uuid>) -> Self {
        self.actor = Some(actor.into());
        self
    }

    /// Sets the `actor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_actor(mut self, actor: Option<uuid::Uuid>) -> Self {
        self.actor = actor;
        self
    }

    /// Sets the `start_date` query parameter.
    #[must_use]
    pub fn start_date(mut self, start_date: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.start_date = Some(start_date.into());
        self
    }

    /// Sets the `start_date` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_start_date(mut self, start_date: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.start_date = start_date;
        self
    }

    /// Sets the `end_date` query parameter.
    #[must_use]
    pub fn end_date(mut self, end_date: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.end_date = Some(end_date.into());
        self
    }

    /// Sets the `end_date` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_end_date(mut self, end_date: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.end_date = end_date;
        self
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }
}

/// The dev workstations audit API, from the client's
/// [`dev_workstations_audit`](crate::api::Hyperfluid::dev_workstations_audit).
#[derive(Clone)]
pub struct DevWorkstationsAudit {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAudit {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAudit")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAudit {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// `GET /api/dev/workstations/{id}/audit`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_dev_workstation_audit(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DevWorkstationAuditStatus> {
        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/audit")
            .with_styled_path_param("id", &id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/audit/transcript`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_dev_workstation_audit_transcript(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions>>,
    ) -> crate::api::Call<Vec<crate::models::DevWorkstationTranscriptEntry>> {
        let DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions {
            actor,
            start_date,
            end_date,
            page,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/audit/transcript",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("actor", actor)
        .with_optional_query_param("start_date", start_date)
        .with_optional_query_param("end_date", end_date)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
