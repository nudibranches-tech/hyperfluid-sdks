// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsFilesFile::retrieve`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesFileRetrieveOptions {
    /// Repo-relative path.
    pub path: String,
    /// Clone directory of the repository the path is relative to, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
    /// repository, which is what a single-repo workstation always resolves to.
    pub repo: Option<String>,
}

impl DevWorkstationsFilesFileRetrieveOptions {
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

/// Query and header parameters of [`DevWorkstationsFilesFile::delete`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesFileDeleteOptions {
    /// Repo-relative path.
    pub path: String,
    /// Clone directory of the repository the path is relative to, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
    /// repository, which is what a single-repo workstation always resolves to.
    pub repo: Option<String>,
}

impl DevWorkstationsFilesFileDeleteOptions {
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

/// Query and header parameters of [`DevWorkstationsFilesFile::download`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesFileDownloadOptions {
    /// Repo-relative path of the file or folder.
    pub path: String,
    /// Clone directory `path` is relative to. Absent = the primary repository.
    pub repo: Option<String>,
}

impl DevWorkstationsFilesFileDownloadOptions {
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

/// Query and header parameters of [`DevWorkstationsFilesFile::upload`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesFileUploadOptions {
    /// Repo-relative path the file is written to (its name included).
    pub path: String,
    /// Clone directory `path` is relative to. Absent = the primary repository.
    pub repo: Option<String>,
    /// Replace the file when one is already there. Off by default: anything at
    /// `path` is then a 409.
    pub overwrite: Option<bool>,
}

impl DevWorkstationsFilesFileUploadOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(path: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            repo: None,
            overwrite: None,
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

    /// Sets the `overwrite` query parameter.
    #[must_use]
    pub fn overwrite(mut self, overwrite: impl Into<bool>) -> Self {
        self.overwrite = Some(overwrite.into());
        self
    }

    /// Sets the `overwrite` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_overwrite(mut self, overwrite: Option<bool>) -> Self {
        self.overwrite = overwrite;
        self
    }
}

/// The dev workstations files file API, from
/// [`DevWorkstationsFiles::file`](crate::api::DevWorkstationsFiles::file).
#[derive(Clone)]
pub struct DevWorkstationsFilesFile {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsFilesFile {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsFilesFile")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsFilesFile {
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
    pub fn retrieve(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsFilesFileRetrieveOptions,
    ) -> crate::api::Call<crate::models::FileContent> {
        let DevWorkstationsFilesFileRetrieveOptions { path, repo } = options;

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
    pub fn update(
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
    pub fn delete(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsFilesFileDeleteOptions,
    ) -> crate::api::Call<()> {
        let DevWorkstationsFilesFileDeleteOptions { path, repo } = options;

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

    /// Download a file, or a folder as a `.tar.gz`.
    ///
    /// Buffered (the answer carries its `Content-Length`), under the same read
    /// confinement as a file view: a symlinked file or directory that leaves the
    /// clone is refused. Never served as `text/*`, so the bytes cannot run as script
    /// on the console's origin.
    ///
    /// `GET /api/dev/workstations/{id}/agent/file/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 413, 429, 504).
    pub fn download(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsFilesFileDownloadOptions,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        let DevWorkstationsFilesFileDownloadOptions { path, repo } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/file/download",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_query_param("path", &path)
        .with_optional_query_param("repo", repo)
        .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// Rename or move a file or folder, inside one clone or into another.
    ///
    /// `POST /api/dev/workstations/{id}/agent/file/move`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 504).
    pub fn r#move(
        &self,
        id: uuid::Uuid,
        move_workstation_path_request: crate::models::MoveWorkstationPathRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/file/move",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_body_param(move_workstation_path_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Upload one file into a clone, streamed.
    ///
    /// Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin
    /// closes): the body streams into a temp file whose sha256 is computed on the
    /// way, then a stdin-less exec verifies it, applies the same confinement and
    /// conflict rules as a create or a save, and moves it into place.
    ///
    /// `POST /api/dev/workstations/{id}/agent/file/upload`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 408, 409, 413, 429, 504).
    pub fn upload(
        &self,
        id: uuid::Uuid,
        body: crate::api::Upload,
        options: DevWorkstationsFilesFileUploadOptions,
    ) -> crate::api::Call<crate::models::WriteFileResponse> {
        let DevWorkstationsFilesFileUploadOptions {
            path,
            repo,
            overwrite,
        } = options;

        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/file/upload",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_query_param("path", &path)
        .with_optional_query_param("repo", repo)
        .with_optional_query_param("overwrite", overwrite)
        .with_upload_body(Some(body), "application/octet-stream")
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
