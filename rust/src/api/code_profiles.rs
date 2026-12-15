// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`CodeProfiles::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeProfilesListOptions {
    /// Also list the profiles a platform feature keeps in sync itself
    /// (`managed_by`); they stay out of the list, and so of the profile
    /// pickers, otherwise.
    pub include_managed: Option<bool>,
}

impl CodeProfilesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            include_managed: None,
        }
    }

    /// Sets the `include_managed` query parameter.
    #[must_use]
    pub fn include_managed(mut self, include_managed: impl Into<bool>) -> Self {
        self.include_managed = Some(include_managed.into());
        self
    }

    /// Sets the `include_managed` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include_managed(mut self, include_managed: Option<bool>) -> Self {
        self.include_managed = include_managed;
        self
    }
}

/// The code profiles API, from
/// [`Code::profiles`](crate::api::Code::profiles).
#[derive(Clone)]
pub struct CodeProfiles {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeProfiles {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeProfiles")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeProfiles {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<CodeProfilesListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::CodeProfileResponse>> {
        let CodeProfilesListOptions { include_managed } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("include_managed", include_managed)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        upsert_code_profile_request: crate::models::UpsertCodeProfileRequest,
    ) -> crate::api::Call<crate::models::CodeProfileResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(upsert_code_profile_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<crate::models::CodeProfileResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        upsert_code_profile_request: crate::models::UpsertCodeProfileRequest,
    ) -> crate::api::Call<crate::models::CodeProfileResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_body_param(upsert_code_profile_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_path_param("name", name)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
