// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The alerting settings thresholds API, from
/// [`AlertingSettings::thresholds`](crate::api::AlertingSettings::thresholds).
#[derive(Clone)]
pub struct AlertingSettingsThresholds {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertingSettingsThresholds {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertingSettingsThresholds")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertingSettingsThresholds {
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

    /// `GET /api/v1/organizations/{organization_id}/alerting/thresholds`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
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
    pub fn update(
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
    pub fn delete(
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
