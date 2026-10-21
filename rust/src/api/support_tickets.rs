// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`SupportTickets::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct SupportTicketsListOptions {
    /// Restrict to one status. Absent returns every ticket the caller can see.
    pub status: Option<TicketStatus>,
}

impl SupportTicketsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { status: None }
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<TicketStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<TicketStatus>) -> Self {
        self.status = status;
        self
    }
}

/// The support tickets API, from
/// [`Support::tickets`](crate::api::Support::tickets).
#[derive(Clone)]
pub struct SupportTickets {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SupportTickets {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SupportTickets")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SupportTickets {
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

    /// The messages API, with the options of this one.
    #[must_use]
    pub fn messages(&self) -> super::SupportTicketsMessages {
        super::SupportTicketsMessages::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/support/tickets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<SupportTicketsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::SupportTicketResponse>> {
        let SupportTicketsListOptions { status } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/support/tickets",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("status", status)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/support/tickets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_support_ticket_request: crate::models::CreateSupportTicketRequest,
    ) -> crate::api::Call<crate::models::SupportTicketResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/support/tickets",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_support_ticket_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        ticket_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SupportTicketResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("ticket_id", &ticket_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_events(
        &self,
        organization_id: uuid::Uuid,
        ticket_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SupportTicketEventResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/events",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("ticket_id", &ticket_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn status(
        &self,
        organization_id: uuid::Uuid,
        ticket_id: uuid::Uuid,
        update_ticket_status_request: crate::models::UpdateTicketStatusRequest,
    ) -> crate::api::Call<crate::models::SupportTicketResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/status",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("ticket_id", &ticket_id, "simple", false)
        .with_body_param(update_ticket_status_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
