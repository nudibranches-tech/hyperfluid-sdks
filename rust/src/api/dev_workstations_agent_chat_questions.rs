// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dev workstations agent chat questions API, from
/// [`DevWorkstationsAgentChat::questions`](crate::api::DevWorkstationsAgentChat::questions).
#[derive(Clone)]
pub struct DevWorkstationsAgentChatQuestions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChatQuestions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChatQuestions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChatQuestions {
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

    /// `GET /api/dev/workstations/{id}/agent/questions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn list(&self, id: uuid::Uuid) -> crate::api::Call<Vec<crate::models::PendingQuestion>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/questions",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/questions/{rid}/reject`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reject(&self, id: uuid::Uuid, rid: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/questions/{rid}/reject",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("rid", rid)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/questions/{rid}/reply`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn reply(
        &self,
        id: uuid::Uuid,
        rid: &str,
        question_reply_request: crate::models::QuestionReplyRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/questions/{rid}/reply",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_path_param("rid", rid)
        .with_body_param(question_reply_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
