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
}

/// Query and header parameters of [`Atlas::delete_organization_doc_entry`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AtlasDeleteOrganizationDocEntryOptions {
    /// The `revision` query parameter.
    pub revision: i64,
}

impl AtlasDeleteOrganizationDocEntryOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(revision: impl Into<i64>) -> Self {
        Self {
            revision: revision.into(),
        }
    }
}

/// Query and header parameters of [`Atlas::list_organization_doc_entry_history`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AtlasListOrganizationDocEntryHistoryOptions {
    /// The `before` query parameter.
    pub before: Option<i64>,
}

impl AtlasListOrganizationDocEntryHistoryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { before: None }
    }

    /// Sets the `before` query parameter.
    #[must_use]
    pub fn before(mut self, before: impl Into<i64>) -> Self {
        self.before = Some(before.into());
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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
    ) -> crate::api::Call<bytes::Bytes> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/assets/{asset_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(atlas_assistant_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn update_organization_doc_entry(
        &self,
        organization_id: uuid::Uuid,
        entry_id: uuid::Uuid,
        atlas_save_entry: crate::models::AtlasSaveEntry,
    ) -> crate::api::Call<crate::models::AtlasEntry> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("entry_id", &entry_id, "simple", false)
        .with_body_param(atlas_save_entry)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn delete_organization_doc_entry(
        &self,
        organization_id: uuid::Uuid,
        entry_id: uuid::Uuid,
        options: AtlasDeleteOrganizationDocEntryOptions,
    ) -> crate::api::Call<()> {
        let AtlasDeleteOrganizationDocEntryOptions { revision } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("entry_id", &entry_id, "simple", false)
        .with_query_param("revision", &revision)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_doc_entry_history(
        &self,
        organization_id: uuid::Uuid,
        entry_id: uuid::Uuid,
        options: impl Into<Option<AtlasListOrganizationDocEntryHistoryOptions>>,
    ) -> crate::api::Call<Vec<crate::models::AtlasProcedureRevision>> {
        let AtlasListOrganizationDocEntryHistoryOptions { before } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("entry_id", &entry_id, "simple", false)
        .with_optional_query_param("before", before)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(atlas_search_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
