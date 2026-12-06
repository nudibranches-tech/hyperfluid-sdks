// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`LogInvestigations::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct LogInvestigationsListOptions {
    /// `container_app`, `managed_postgresql` or `organization`.
    pub subject_kind: Option<String>,
    /// The `subject_id` query parameter.
    pub subject_id: Option<String>,
    /// At most 20 (the default).
    pub limit: Option<i64>,
}

impl LogInvestigationsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            subject_kind: None,
            subject_id: None,
            limit: None,
        }
    }

    /// Sets the `subject_kind` query parameter.
    #[must_use]
    pub fn subject_kind(mut self, subject_kind: impl Into<String>) -> Self {
        self.subject_kind = Some(subject_kind.into());
        self
    }

    /// Sets the `subject_kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_subject_kind(mut self, subject_kind: Option<String>) -> Self {
        self.subject_kind = subject_kind;
        self
    }

    /// Sets the `subject_id` query parameter.
    #[must_use]
    pub fn subject_id(mut self, subject_id: impl Into<String>) -> Self {
        self.subject_id = Some(subject_id.into());
        self
    }

    /// Sets the `subject_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_subject_id(mut self, subject_id: Option<String>) -> Self {
        self.subject_id = subject_id;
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

/// Query and header parameters of [`LogInvestigations::delete_all`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct LogInvestigationsDeleteAllOptions {
    /// Only the runs of this member (their OIDC subject).
    pub owner_id: Option<String>,
    /// Only the runs created before this instant.
    pub before: Option<chrono::DateTime<chrono::Utc>>,
}

impl LogInvestigationsDeleteAllOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            owner_id: None,
            before: None,
        }
    }

    /// Sets the `owner_id` query parameter.
    #[must_use]
    pub fn owner_id(mut self, owner_id: impl Into<String>) -> Self {
        self.owner_id = Some(owner_id.into());
        self
    }

    /// Sets the `owner_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_owner_id(mut self, owner_id: Option<String>) -> Self {
        self.owner_id = owner_id;
        self
    }

    /// Sets the `before` query parameter.
    #[must_use]
    pub fn before(mut self, before: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.before = Some(before.into());
        self
    }

    /// Sets the `before` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_before(mut self, before: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.before = before;
        self
    }
}

/// Query and header parameters of [`LogInvestigations::list_events`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct LogInvestigationsListEventsOptions {
    /// Resume after this event. The `Last-Event-ID` header does the same, and
    /// wins when both are sent.
    pub after_seq: Option<i64>,
}

impl LogInvestigationsListEventsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { after_seq: None }
    }

    /// Sets the `after_seq` query parameter.
    #[must_use]
    pub fn after_seq(mut self, after_seq: impl Into<i64>) -> Self {
        self.after_seq = Some(after_seq.into());
        self
    }

    /// Sets the `after_seq` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_after_seq(mut self, after_seq: Option<i64>) -> Self {
        self.after_seq = after_seq;
        self
    }
}

/// The log investigations API, from the client's
/// [`log_investigations`](crate::api::Hyperfluid::log_investigations).
#[derive(Clone)]
pub struct LogInvestigations {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for LogInvestigations {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("LogInvestigations")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl LogInvestigations {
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

    /// The caller's own runs, newest first. Someone else's runs are never listed.
    ///
    /// `GET /api/v1/organizations/{organization_id}/log-investigations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<LogInvestigationsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::LogInvestigationSummary>> {
        let LogInvestigationsListOptions {
            subject_kind,
            subject_id,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/log-investigations",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("subject_kind", subject_kind)
        .with_optional_query_param("subject_id", subject_id)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Starts an investigation from selected log lines.
    ///
    /// The lines and the question are masked before they are stored. The caller
    /// needs the same access as the subject's logs view plus the read permission of
    /// the resource itself. One run per member and five per organization at a
    /// time.
    ///
    /// `POST /api/v1/organizations/{organization_id}/log-investigations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (402, 403, 404, 409, 422, 503).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_log_investigation_request: crate::models::CreateLogInvestigationRequest,
    ) -> crate::api::Call<crate::models::LogInvestigationResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/log-investigations",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_log_investigation_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Deletes members' runs without reading them (organization admins).
    ///
    /// Optionally only one member's, and only those created before an instant.
    /// Audited with the count. Available with the organization rule off.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/log-investigations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn delete_all(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<LogInvestigationsDeleteAllOptions>>,
    ) -> crate::api::Call<crate::models::PurgeLogInvestigationsResponse> {
        let LogInvestigationsDeleteAllOptions { owner_id, before } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/log-investigations",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("owner_id", owner_id)
        .with_optional_query_param("before", before)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One of the caller's runs, with every event so far and its result.
    ///
    /// Someone else's run, or one of another organization, is a 404. Available
    /// with the organization rule off.
    ///
    /// `GET /api/v1/organizations/{organization_id}/log-investigations/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::LogInvestigationResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Deletes one of the caller's runs, with its events and history.
    /// Available with the organization rule off.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/log-investigations/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(&self, organization_id: uuid::Uuid, run_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Hands the request's own token to the run's worker, exactly as a stream
    /// connect does. The console pushes it on every token renewal, so a run never
    /// waits for a session while the tab is open.
    ///
    /// `POST /api/v1/organizations/{organization_id}/log-investigations/{run_id}/credential`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn credential(
        &self,
        organization_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/credential",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// The events of a run as server-sent events, then live until it ends.
    ///
    /// Each frame is `id: <seq>`, `event: <kind>`, `data: <json>`; a keep-alive
    /// comment every 15 s. Resume with the `Last-Event-ID` header or `?after_seq=`.
    /// The stream closes itself after its lifetime with an `event: reconnect`, and
    /// at once on a finished run. A stream of the owner's moves the run to this
    /// replica and keeps its token fresh.
    ///
    /// `GET /api/v1/organizations/{organization_id}/log-investigations/{run_id}/events`, as an event stream of [`LogInvestigationEvent`](crate::models::LogInvestigationEvent).
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 429).
    pub fn list_events(
        &self,
        organization_id: uuid::Uuid,
        run_id: uuid::Uuid,
        options: impl Into<Option<LogInvestigationsListEventsOptions>>,
    ) -> crate::api::Call<crate::api::EventStream<crate::models::LogInvestigationEvent>> {
        let LogInvestigationsListEventsOptions { after_seq } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/events",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_optional_query_param("after_seq", after_seq)
        .with_options(&self.options)
        .typed_events(&self.cfg, false)
    }

    /// Was the result useful? Available with the rule off.
    ///
    /// `POST /api/v1/organizations/{organization_id}/log-investigations/{run_id}/feedback`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn feedback(
        &self,
        organization_id: uuid::Uuid,
        run_id: uuid::Uuid,
        log_investigation_feedback_request: crate::models::LogInvestigationFeedbackRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/feedback",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_body_param(log_investigation_feedback_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Asks a follow-up on a finished run (a fresh budget for the turn, the
    /// history kept; at most three), or resumes a paused one with no message.
    ///
    /// `POST /api/v1/organizations/{organization_id}/log-investigations/{run_id}/follow-ups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (402, 403, 404, 409, 422, 503).
    pub fn create_follow_up(
        &self,
        organization_id: uuid::Uuid,
        run_id: uuid::Uuid,
        follow_up_log_investigation_request: crate::models::FollowUpLogInvestigationRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/follow-ups",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_body_param(follow_up_log_investigation_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Sends a message to the agent; it reads it at its next step.
    ///
    /// `POST /api/v1/organizations/{organization_id}/log-investigations/{run_id}/steer`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 429).
    pub fn steer(
        &self,
        organization_id: uuid::Uuid,
        run_id: uuid::Uuid,
        steer_log_investigation_request: crate::models::SteerLogInvestigationRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/steer",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_body_param(steer_log_investigation_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Stops a run. The worker sees it within a second, even during a model call;
    /// the result stays as far as it got. Available with the rule off.
    ///
    /// `POST /api/v1/organizations/{organization_id}/log-investigations/{run_id}/stop`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn stop(&self, organization_id: uuid::Uuid, run_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/stop",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("run_id", run_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
