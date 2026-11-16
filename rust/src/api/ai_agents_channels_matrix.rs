// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ai agents channels matrix API, from
/// [`AiAgentsChannels::matrix`](crate::api::AiAgentsChannels::matrix).
#[derive(Clone)]
pub struct AiAgentsChannelsMatrix {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AiAgentsChannelsMatrix {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AiAgentsChannelsMatrix")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AiAgentsChannelsMatrix {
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

    /// `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
        ai_agent_matrix_channel_config: crate::models::AiAgentMatrixChannelConfig,
    ) -> crate::api::Call<crate::models::AiAgentChannelsResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(ai_agent_matrix_channel_config)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AiAgentChannelsResponse> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn relogin(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AiAgentChannelsResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/matrix/relogin",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
