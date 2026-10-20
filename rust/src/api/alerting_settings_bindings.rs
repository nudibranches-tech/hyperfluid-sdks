// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The alerting settings bindings API, from
/// [`AlertingSettings::bindings`](crate::api::AlertingSettings::bindings).
#[derive(Clone)]
pub struct AlertingSettingsBindings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AlertingSettingsBindings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AlertingSettingsBindings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AlertingSettingsBindings {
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
    pub fn list(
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
    pub fn update(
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
}
