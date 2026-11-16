// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsAgentChatFiles::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsAgentChatFilesListOptions {
    /// The `query` query parameter.
    pub query: Option<String>,
    /// Clone directory of the repository to browse/search, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary
    /// repository. Returned paths are always relative to THIS repository, so they
    /// can be handed straight to the file and git endpoints with the same `repo`.
    pub repo: Option<String>,
}

impl DevWorkstationsAgentChatFilesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            query: None,
            repo: None,
        }
    }

    /// Sets the `query` query parameter.
    #[must_use]
    pub fn query(mut self, query: impl Into<String>) -> Self {
        self.query = Some(query.into());
        self
    }

    /// Sets the `query` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_query(mut self, query: Option<String>) -> Self {
        self.query = query;
        self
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

/// Query and header parameters of [`DevWorkstationsAgentChatFiles::find`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsAgentChatFilesFindOptions {
    /// What the user typed: its characters must appear in this order in the
    /// path, case-insensitively (VS Code's fuzzy file match). Never a regex:
    /// 1 to 128 characters, no control character.
    pub q: String,
    /// Clone directory of the repository to search, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
    pub repo: Option<String>,
    /// Most matches to return: 200 by default, 500 at most.
    pub limit: Option<i32>,
}

impl DevWorkstationsAgentChatFilesFindOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(q: impl Into<String>) -> Self {
        Self {
            q: q.into(),
            repo: None,
            limit: None,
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

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i32>) -> Self {
        self.limit = limit;
        self
    }
}

/// The dev workstations agent chat files API, from
/// [`DevWorkstationsAgentChat::files`](crate::api::DevWorkstationsAgentChat::files).
#[derive(Clone)]
pub struct DevWorkstationsAgentChatFiles {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsAgentChatFiles {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsAgentChatFiles")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsAgentChatFiles {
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

    /// `GET /api/dev/workstations/{id}/agent/files`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429, 502, 504).
    pub fn list(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsAgentChatFilesListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::WorkstationFile>> {
        let DevWorkstationsAgentChatFilesListOptions { query, repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/agent/files")
            .with_styled_path_param("id", id, "simple", false)
            .with_optional_query_param("query", query)
            .with_optional_query_param("repo", repo)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// The quick-open fallback: the files of one clone whose path contains the
    /// query's characters in order (`git ls-files -co --exclude-standard`, so
    /// `.gitignore` is honoured).
    ///
    /// The browser ranks the listing it already holds and calls this only for a
    /// root whose listing came back truncated (D10.4). The query is data: it is
    /// turned into a case-insensitive subsequence pattern here, every character
    /// escaped, so nothing the user types is ever a regex. The permit, the origin
    /// check and the hardened git are the listing's.
    ///
    /// `GET /api/dev/workstations/{id}/agent/files/find`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 502, 504).
    pub fn find(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsAgentChatFilesFindOptions,
    ) -> crate::api::Call<crate::models::WorkstationFileFindResponse> {
        let DevWorkstationsAgentChatFilesFindOptions { q, repo, limit } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/files/find",
        )
        .with_styled_path_param("id", id, "simple", false)
        .with_query_param("q", &q)
        .with_optional_query_param("repo", repo)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
