// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The support tickets messages API, from
/// [`SupportTickets::messages`](crate::api::SupportTickets::messages).
#[derive(Clone)]
pub struct SupportTicketsMessages {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SupportTicketsMessages {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SupportTicketsMessages")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SupportTicketsMessages {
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

    /// `GET /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        ticket_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SupportTicketMessageResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("ticket_id", &ticket_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        ticket_id: uuid::Uuid,
        create_support_message_request: crate::models::CreateSupportMessageRequest,
    ) -> crate::api::Call<crate::models::SupportTicketMessageResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/support/tickets/{ticket_id}/messages",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("ticket_id", &ticket_id, "simple", false)
        .with_body_param(create_support_message_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
