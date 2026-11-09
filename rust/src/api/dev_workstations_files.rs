// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsFiles::retrieve_dev_workstation_agent_file`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions {
    /// Repo-relative path.
    pub path: String,
    /// Clone directory of the repository the path is relative to, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
    /// repository, which is what a single-repo workstation always resolves to.
    pub repo: Option<String>,
}

impl DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(path: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            repo: None,
        }
    }

    /// Sets the `repo` query parameter.
    #[must_use]
    pub fn repo(mut self, repo: impl Into<String>) -> Self {
        self.repo = Some(repo.into());
        self
    }

    /// Sets the `repo` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repo(mut self, repo: Option<String>) -> Self {
        self.repo = repo;
        self
    }
}

/// Query and header parameters of [`DevWorkstationsFiles::delete_dev_workstation_agent_file`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions {
    /// Repo-relative path.
    pub path: String,
    /// Clone directory of the repository the path is relative to, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
    /// repository, which is what a single-repo workstation always resolves to.
    pub repo: Option<String>,
}

impl DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(path: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            repo: None,
        }
    }

    /// Sets the `repo` query parameter.
    #[must_use]
    pub fn repo(mut self, repo: impl Into<String>) -> Self {
        self.repo = Some(repo.into());
        self
    }

    /// Sets the `repo` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_repo(mut self, repo: Option<String>) -> Self {
        self.repo = repo;
        self
    }
}

/// The dev workstations files API, from the client's
/// [`dev_workstations_files`](crate::api::Hyperfluid::dev_workstations_files).
#[derive(Clone)]
pub struct DevWorkstationsFiles {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsFiles {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsFiles")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsFiles {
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

    /// `GET /api/dev/workstations/{id}/agent/file`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_dev_workstation_agent_file(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions,
    ) -> crate::api::Call<crate::models::FileContent> {
        let DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions { path, repo } = options;

        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/agent/file")
            .with_styled_path_param("id", id, "simple", false)
            .with_query_param("path", &path)
            .with_optional_query_param("repo", repo)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PUT /api/dev/workstations/{id}/agent/file`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn update_dev_workstation_agent_file(
        &self,
        id: uuid::Uuid,
        write_file_request: crate::models::WriteFileRequest,
    ) -> crate::api::Call<crate::models::WriteFileResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/dev/workstations/{id}/agent/file")
            .with_styled_path_param("id", id, "simple", false)
            .with_body_param(write_file_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/dev/workstations/{id}/agent/file`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn delete_dev_workstation_agent_file(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions,
    ) -> crate::api::Call<()> {
        let DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions { path, repo } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/dev/workstations/{id}/agent/file",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_query_param("path", &path)
        .with_optional_query_param("repo", repo)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/folder`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create_folder(
        &self,
        id: uuid::Uuid,
        create_folder_request: crate::models::CreateFolderRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/folder",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(create_folder_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
