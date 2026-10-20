// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The security api settings API, from
/// [`SecurityApi::settings`](crate::api::SecurityApi::settings).
#[derive(Clone)]
pub struct SecuritySettings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for SecuritySettings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("SecuritySettings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl SecuritySettings {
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

    /// Get datadock security settings.
    ///
    /// `GET /api/v1/data-docks/{data_dock_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn get_data_dock_security_settings_handler(
        &self,
        data_dock_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DataDockSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-docks/{data_dock_id}/security/settings",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update datadock security settings.
    ///
    /// `PUT /api/v1/data-docks/{data_dock_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update_data_dock_security_settings_handler(
        &self,
        data_dock_id: uuid::Uuid,
        update_data_dock_security_settings_body: crate::models::UpdateDataDockSecuritySettingsBody,
    ) -> crate::api::Call<crate::models::DataDockSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/data-docks/{data_dock_id}/security/settings",
        )
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_body_param(update_data_dock_security_settings_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get organization security settings.
    ///
    /// `GET /api/v1/orgs/{organization_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn get_org_security_settings_handler(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/security/settings",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update organization security settings.
    ///
    /// `PUT /api/v1/orgs/{organization_id}/security/settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn update_org_security_settings_handler(
        &self,
        organization_id: uuid::Uuid,
        update_org_security_settings_body: crate::models::UpdateOrgSecuritySettingsBody,
    ) -> crate::api::Call<crate::models::OrgSecuritySettingsResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/orgs/{organization_id}/security/settings",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(update_org_security_settings_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
