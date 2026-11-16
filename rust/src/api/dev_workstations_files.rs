// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsFiles::search_workstation`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsFilesSearchWorkstationOptions {
    /// The text to find: 1 to 256 characters, no line break. A plain string
    /// unless `regex` is set.
    pub q: String,
    /// Clone directory of the repository to search, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
    pub repo: Option<String>,
    /// Read `q` as an extended regular expression (POSIX ERE). Back-references
    /// (`\1`-`\9`) are refused.
    pub regex: Option<bool>,
    /// Match the case exactly. Off by default.
    pub case_sensitive: Option<bool>,
    /// Match whole words only.
    pub whole_word: Option<bool>,
    /// Comma-separated globs a file must match to be searched (at most 8, 128
    /// characters each). A glob without `/` matches at any depth, one ending in
    /// `/` the whole folder: `*.ts`, `src/`, `src/**/*.rs`.
    pub include: Option<String>,
    /// Comma-separated globs of files to leave out, same rules as `include`.
    pub exclude: Option<String>,
    /// Most matches to return: 500 by default, 2000 at most.
    pub limit: Option<i32>,
}

impl DevWorkstationsFilesSearchWorkstationOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(q: impl Into<String>) -> Self {
        Self {
            q: q.into(),
            repo: None,
            regex: None,
            case_sensitive: None,
            whole_word: None,
            include: None,
            exclude: None,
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

    /// Sets the `regex` query parameter.
    #[must_use]
    pub fn regex(mut self, regex: impl Into<bool>) -> Self {
        self.regex = Some(regex.into());
        self
    }

    /// Sets the `regex` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_regex(mut self, regex: Option<bool>) -> Self {
        self.regex = regex;
        self
    }

    /// Sets the `case_sensitive` query parameter.
    #[must_use]
    pub fn case_sensitive(mut self, case_sensitive: impl Into<bool>) -> Self {
        self.case_sensitive = Some(case_sensitive.into());
        self
    }

    /// Sets the `case_sensitive` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_case_sensitive(mut self, case_sensitive: Option<bool>) -> Self {
        self.case_sensitive = case_sensitive;
        self
    }

    /// Sets the `whole_word` query parameter.
    #[must_use]
    pub fn whole_word(mut self, whole_word: impl Into<bool>) -> Self {
        self.whole_word = Some(whole_word.into());
        self
    }

    /// Sets the `whole_word` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_whole_word(mut self, whole_word: Option<bool>) -> Self {
        self.whole_word = whole_word;
        self
    }

    /// Sets the `include` query parameter.
    #[must_use]
    pub fn include(mut self, include: impl Into<String>) -> Self {
        self.include = Some(include.into());
        self
    }

    /// Sets the `include` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include(mut self, include: Option<String>) -> Self {
        self.include = include;
        self
    }

    /// Sets the `exclude` query parameter.
    #[must_use]
    pub fn exclude(mut self, exclude: impl Into<String>) -> Self {
        self.exclude = Some(exclude.into());
        self
    }

    /// Sets the `exclude` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_exclude(mut self, exclude: Option<String>) -> Self {
        self.exclude = exclude;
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

    /// The file API, with the options of this one.
    #[must_use]
    pub fn file(&self) -> super::DevWorkstationsFilesFile {
        super::DevWorkstationsFilesFile::new(self.cfg.clone()).with_options(self.options.clone())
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

    /// Search the text of the files of one clone.
    ///
    /// One read-exec permit per workstation is held for the whole search; a
    /// request waits up to 5 s for it before it is answered 429, so a fan-out over
    /// several clones queues instead of failing. The clone must still be the
    /// registered repository.
    ///
    /// `GET /api/dev/workstations/{id}/agent/search`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 429, 502, 504).
    pub fn search_workstation(
        &self,
        id: uuid::Uuid,
        options: DevWorkstationsFilesSearchWorkstationOptions,
    ) -> crate::api::Call<crate::models::WorkstationSearchResponse> {
        let DevWorkstationsFilesSearchWorkstationOptions {
            q,
            repo,
            regex,
            case_sensitive,
            whole_word,
            include,
            exclude,
            limit,
        } = options;

        crate::request::Request::new(http::Method::GET, "/api/dev/workstations/{id}/agent/search")
            .with_styled_path_param("id", id, "simple", false)
            .with_query_param("q", &q)
            .with_optional_query_param("repo", repo)
            .with_optional_query_param("regex", regex)
            .with_optional_query_param("case_sensitive", case_sensitive)
            .with_optional_query_param("whole_word", whole_word)
            .with_optional_query_param("include", include)
            .with_optional_query_param("exclude", exclude)
            .with_optional_query_param("limit", limit)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
