// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ServiceAccounts::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ServiceAccountsListOptions {
    /// The `name` query parameter.
    pub name: Option<String>,
}

impl ServiceAccountsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { name: None }
    }

    /// Sets the `name` query parameter.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets the `name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_name(mut self, name: Option<String>) -> Self {
        self.name = name;
        self
    }
}

/// The service accounts API, from the client's
/// [`service_accounts`](crate::api::Hyperfluid::service_accounts).
#[derive(Clone)]
pub struct ServiceAccounts {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ServiceAccounts {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ServiceAccounts")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ServiceAccounts {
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

    /// The attributes API, with the options of this one.
    #[must_use]
    pub fn attributes(&self) -> super::ServiceAccountsAttributes {
        super::ServiceAccountsAttributes::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The crd API, with the options of this one.
    #[must_use]
    pub fn crd(&self) -> super::ServiceAccountsCrd {
        super::ServiceAccountsCrd::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_sponsor(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ServiceAccountSponsor> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("service_account_id", service_account_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422).
    pub fn update_sponsor(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        set_service_account_sponsor_request: crate::models::SetServiceAccountSponsorRequest,
    ) -> crate::api::Call<crate::models::ServiceAccountSponsor> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("service_account_id", service_account_id, "simple", false)
        .with_body_param(set_service_account_sponsor_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/service-accounts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ServiceAccountsListOptions>>,
    ) -> crate::api::Call<crate::models::ListServiceAccountsResponseData> {
        let ServiceAccountsListOptions { name } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/service-accounts",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn download(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DownloadServiceAccountResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("service_account_id", service_account_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
