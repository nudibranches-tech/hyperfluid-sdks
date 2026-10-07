// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AlertingSettings::list_organization_alerting_events`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AlertingSettingsListOrganizationAlertingEventsOptions {
    /// The `limit` query parameter.
    pub limit: Option<i64>,
}

impl AlertingSettingsListOrganizationAlertingEventsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { limit: None }
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }
}

/// The alerting settings API, from the client's
/// [`alerting_settings`](crate::api::Hyperfluid::alerting_settings).
#[derive(Clone)]
pub struct AlertingSettings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertingSettings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertingSettings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertingSettings {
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

    /// `GET /api/v1/organizations/{organization_id}/alerting/bindings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_bindings(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SignalBindingsDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/bindings",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn update_organization_alerting_binding(
        &self,
        organization_id: uuid::Uuid,
        signal: &str,
        set_bindings_body: crate::models::SetBindingsBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/alerting/bindings/{signal}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("signal", signal)
        .with_body_param(set_bindings_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/alerting/channels`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_channels(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::NotificationChannelDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/channels",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/alerting/channels`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn create_organization_alerting_channel(
        &self,
        organization_id: uuid::Uuid,
        channel_body: crate::models::ChannelBody,
    ) -> crate::api::Call<crate::models::NotificationChannelDto> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/alerting/channels",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(channel_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_organization_alerting_channel(
        &self,
        organization_id: uuid::Uuid,
        channel_id: uuid::Uuid,
        channel_body: crate::models::ChannelBody,
    ) -> crate::api::Call<crate::models::NotificationChannelDto> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("channel_id", &channel_id, "simple", false)
        .with_body_param(channel_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_alerting_channel(
        &self,
        organization_id: uuid::Uuid,
        channel_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("channel_id", &channel_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn test_organization_alerting_channel(
        &self,
        organization_id: uuid::Uuid,
        channel_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("channel_id", &channel_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/alerting/events`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_events(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AlertingSettingsListOrganizationAlertingEventsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::AlertEventDto>> {
        let AlertingSettingsListOrganizationAlertingEventsOptions { limit } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/events",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/alerting/thresholds`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_alerting_thresholds(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::SignalThresholdsDto>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/alerting/thresholds",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update_organization_alerting_threshold(
        &self,
        organization_id: uuid::Uuid,
        signal: &str,
        set_thresholds_body: crate::models::SetThresholdsBody,
    ) -> crate::api::Call<crate::models::SignalThresholdsDto> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("signal", signal)
        .with_body_param(set_thresholds_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn delete_organization_alerting_threshold(
        &self,
        organization_id: uuid::Uuid,
        signal: &str,
    ) -> crate::api::Call<crate::models::SignalThresholdsDto> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("signal", signal)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
