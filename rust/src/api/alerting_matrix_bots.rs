// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The alerting matrix bots API, from the client's
/// [`alerting_matrix_bots`](crate::api::Hyperfluid::alerting_matrix_bots).
#[derive(Clone)]
pub struct AlertingMatrixBots {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertingMatrixBots {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertingMatrixBots")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertingMatrixBots {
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

    /// `GET /api/v1/organizations/{organization_id}/alerting/matrix-bots`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_matrix_bots(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::MatrixBotDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/matrix-bots",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/alerting/matrix-bots`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_organization_alerting_matrix_bot(
        &self,
        organization_id: uuid::Uuid,
        matrix_bot_body: crate::models::MatrixBotBody,
    ) -> crate::api::Call<crate::models::MatrixBotDto> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/alerting/matrix-bots",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(matrix_bot_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_alerting_matrix_bot(
        &self,
        organization_id: uuid::Uuid,
        bot_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::MatrixBotDto> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("bot_id", bot_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn update_organization_alerting_matrix_bot(
        &self,
        organization_id: uuid::Uuid,
        bot_id: uuid::Uuid,
        matrix_bot_body: crate::models::MatrixBotBody,
    ) -> crate::api::Call<crate::models::MatrixBotDto> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("bot_id", bot_id, "simple", false)
        .with_body_param(matrix_bot_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_organization_alerting_matrix_bot(
        &self,
        organization_id: uuid::Uuid,
        bot_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("bot_id", bot_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn relogin_organization_alerting_matrix_bot(
        &self,
        organization_id: uuid::Uuid,
        bot_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::MatrixBotDto> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("bot_id", bot_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
