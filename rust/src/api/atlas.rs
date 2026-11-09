// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Atlas::retrieve_organization_doc_article`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AtlasRetrieveOrganizationDocArticleOptions {
    /// The `locale` query parameter.
    pub locale: Option<String>,
}

impl AtlasRetrieveOrganizationDocArticleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { locale: None }
    }

    /// Sets the `locale` query parameter.
    #[must_use]
    pub fn locale(mut self, locale: impl Into<String>) -> Self {
        self.locale = Some(locale.into());
        self
    }

    /// Sets the `locale` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_locale(mut self, locale: Option<String>) -> Self {
        self.locale = locale;
        self
    }
}

/// Query and header parameters of [`Atlas::retrieve_organization_docs_manifest`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AtlasRetrieveOrganizationDocsManifestOptions {
    /// The `locale` query parameter.
    pub locale: Option<String>,
}

impl AtlasRetrieveOrganizationDocsManifestOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { locale: None }
    }

    /// Sets the `locale` query parameter.
    #[must_use]
    pub fn locale(mut self, locale: impl Into<String>) -> Self {
        self.locale = Some(locale.into());
        self
    }

    /// Sets the `locale` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_locale(mut self, locale: Option<String>) -> Self {
        self.locale = locale;
        self
    }
}

/// The atlas API, from the client's
/// [`atlas`](crate::api::Hyperfluid::atlas).
#[derive(Clone)]
pub struct Atlas {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Atlas {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Atlas")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Atlas {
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

    /// The entries API, with the options of this one.
    #[must_use]
    pub fn entries(&self) -> super::AtlasEntries {
        super::AtlasEntries::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/docs/articles/{doc_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_doc_article(
        &self,
        organization_id: uuid::Uuid,
        doc_id: &str,
        options: impl Into<Option<AtlasRetrieveOrganizationDocArticleOptions>>,
    ) -> crate::api::Call<crate::models::AtlasArticle> {
        let AtlasRetrieveOrganizationDocArticleOptions { locale } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/articles/{doc_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("doc_id", doc_id)
        .with_optional_query_param("locale", locale)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/docs/assets/{asset_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_doc_asset(
        &self,
        organization_id: uuid::Uuid,
        asset_id: &str,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/assets/{asset_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_path_param("asset_id", asset_id)
        .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/docs/assistant`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 429).
    pub fn docs_assistant_organization(
        &self,
        organization_id: uuid::Uuid,
        atlas_assistant_request: crate::models::AtlasAssistantRequest,
    ) -> crate::api::Call<crate::models::AtlasAssistantResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/docs/assistant",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(atlas_assistant_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/docs/manifest`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_organization_docs_manifest(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AtlasRetrieveOrganizationDocsManifestOptions>>,
    ) -> crate::api::Call<crate::models::AtlasManifest> {
        let AtlasRetrieveOrganizationDocsManifestOptions { locale } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/manifest",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("locale", locale)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/docs/me`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_docs(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AtlasWorkspace> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/me",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/docs/search`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn docs_search_organization(
        &self,
        organization_id: uuid::Uuid,
        atlas_search_request: crate::models::AtlasSearchRequest,
    ) -> crate::api::Call<crate::models::AtlasSearchResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/docs/search",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(atlas_search_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
