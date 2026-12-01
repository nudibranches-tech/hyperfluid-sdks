// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`CodeSessionsFiles::retrieve`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsFilesRetrieveOptions {
    /// Path relative to the repository (empty = its root).
    pub path: Option<String>,
    /// The repository name. Absent = `/workspace` (every clone, credential
    /// files left out) for the owner; the primary clone for anyone else, or,
    /// in a scratch session, `/workspace` without its hidden paths.
    pub repository: Option<String>,
}

impl CodeSessionsFilesRetrieveOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            path: None,
            repository: None,
        }
    }

    /// Sets the `path` query parameter.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }

    /// Sets the `path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_path(mut self, path: Option<String>) -> Self {
        self.path = path;
        self
    }

    /// Sets the `repository` query parameter.
    #[must_use]
    pub fn repository(mut self, repository: impl Into<String>) -> Self {
        self.repository = Some(repository.into());
        self
    }

    /// Sets the `repository` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repository(mut self, repository: Option<String>) -> Self {
        self.repository = repository;
        self
    }
}

/// Query and header parameters of [`CodeSessionsFiles::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct CodeSessionsFilesListOptions {
    /// Path relative to the repository (empty = its root).
    pub path: Option<String>,
    /// The repository name. Absent = `/workspace` (every clone, credential
    /// files left out) for the owner; the primary clone for anyone else, or,
    /// in a scratch session, `/workspace` without its hidden paths.
    pub repository: Option<String>,
}

impl CodeSessionsFilesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            path: None,
            repository: None,
        }
    }

    /// Sets the `path` query parameter.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }

    /// Sets the `path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_path(mut self, path: Option<String>) -> Self {
        self.path = path;
        self
    }

    /// Sets the `repository` query parameter.
    #[must_use]
    pub fn repository(mut self, repository: impl Into<String>) -> Self {
        self.repository = Some(repository.into());
        self
    }

    /// Sets the `repository` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repository(mut self, repository: Option<String>) -> Self {
        self.repository = repository;
        self
    }
}

/// The code sessions files API, from
/// [`CodeSessions::files`](crate::api::CodeSessions::files).
#[derive(Clone)]
pub struct CodeSessionsFiles {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CodeSessionsFiles {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CodeSessionsFiles")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CodeSessionsFiles {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        options: impl Into<Option<CodeSessionsFilesRetrieveOptions>>,
    ) -> crate::api::Call<crate::models::CodeFileContent> {
        let CodeSessionsFilesRetrieveOptions { path, repository } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_optional_query_param("path", path)
            .with_optional_query_param("repository", repository)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        session_id: uuid::Uuid,
        options: impl Into<Option<CodeSessionsFilesListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::CodeFileEntry>> {
        let CodeSessionsFilesListOptions { path, repository } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("session_id", session_id, "simple", false)
            .with_optional_query_param("path", path)
            .with_optional_query_param("repository", repository)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
