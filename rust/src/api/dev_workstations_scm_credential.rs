// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsScmCredential::check_health`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsScmCredentialCheckHealthOptions {
    /// Bypass the 60 s cache and ask the forge and the pod again. At most once
    /// per 10 s per workstation; inside that window the cached answer is
    /// returned.
    pub refresh: Option<bool>,
}

impl DevWorkstationsScmCredentialCheckHealthOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { refresh: None }
    }

    /// Sets the `refresh` query parameter.
    #[must_use]
    pub fn refresh(mut self, refresh: impl Into<bool>) -> Self {
        self.refresh = Some(refresh.into());
        self
    }

    /// Sets the `refresh` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_refresh(mut self, refresh: Option<bool>) -> Self {
        self.refresh = refresh;
        self
    }
}

/// The dev workstations scm credential API, from the client's
/// [`dev_workstations_scm_credential`](crate::api::Hyperfluid::dev_workstations_scm_credential).
#[derive(Clone)]
pub struct DevWorkstationsScmCredential {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsScmCredential {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsScmCredential")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsScmCredential {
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

    /// `PUT /api/dev/workstations/{id}/scm-credential`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 502).
    pub fn update_dev_workstation_scm_credential(
        &self,
        id: uuid::Uuid,
        replace_workstation_scm_credential_request: crate::models::ReplaceWorkstationScmCredentialRequest,
    ) -> crate::api::Call<crate::models::DevWorkstationResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/dev/workstations/{id}/scm-credential",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(replace_workstation_scm_credential_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/scm-credential/health`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn check_health(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsScmCredentialCheckHealthOptions>>,
    ) -> crate::api::Call<crate::models::WorkstationScmCredentialHealth> {
        let DevWorkstationsScmCredentialCheckHealthOptions { refresh } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/scm-credential/health",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_optional_query_param("refresh", refresh)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/scm-credential/refresh`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 429).
    pub fn refresh_scm_credential(
        &self,
        id: uuid::Uuid,
        refresh_workstation_scm_credential_request: crate::models::RefreshWorkstationScmCredentialRequest,
    ) -> crate::api::Call<crate::models::WorkstationScmCredentialRefreshResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/scm-credential/refresh",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(refresh_workstation_scm_credential_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/scm-credential/restart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 429).
    pub fn scm_credential_restart_dev_workstation(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::WorkstationScmCredentialRefreshResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/scm-credential/restart",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/scm-credential/verify`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 429).
    pub fn verify_scm_token(
        &self,
        id: uuid::Uuid,
        verify_scm_token_request: crate::models::VerifyScmTokenRequest,
    ) -> crate::api::Call<crate::models::ScmTokenVerification> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/scm-credential/verify",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(verify_scm_token_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
