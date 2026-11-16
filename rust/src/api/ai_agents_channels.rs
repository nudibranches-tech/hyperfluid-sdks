// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The ai agents channels API, from
/// [`AiAgents::channels`](crate::api::AiAgents::channels).
#[derive(Clone)]
pub struct AiAgentsChannels {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AiAgentsChannels {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AiAgentsChannels")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AiAgentsChannels {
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

    /// The matrix API, with the options of this one.
    #[must_use]
    pub fn matrix(&self) -> super::AiAgentsChannelsMatrix {
        super::AiAgentsChannelsMatrix::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The slack API, with the options of this one.
    #[must_use]
    pub fn slack(&self) -> super::AiAgentsChannelsSlack {
        super::AiAgentsChannelsSlack::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/ai-agents/{id}/channels`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AiAgentChannelsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_discord(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
        ai_agent_discord_channel_config: crate::models::AiAgentDiscordChannelConfig,
    ) -> crate::api::Call<crate::models::AiAgentChannelsResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(ai_agent_discord_channel_config)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_discord(
        &self,
        organization_id: uuid::Uuid,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AiAgentChannelsResponse> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/ai-agents/{id}/channels/discord",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
