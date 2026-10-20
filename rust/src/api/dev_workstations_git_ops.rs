// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsGitOps::list_dev_workstation_agent_git_branches`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// Query and header parameters of [`DevWorkstationsGitOps::agent_git_checkout_dev_workstation`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// Query and header parameters of [`DevWorkstationsGitOps::agent_git_commit_dev_workstation`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// Query and header parameters of [`DevWorkstationsGitOps::retrieve_dev_workstation_agent_git_diff`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// Query and header parameters of [`DevWorkstationsGitOps::agent_git_discard_dev_workstation`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// Query and header parameters of [`DevWorkstationsGitOps::agent_git_dev_workstation`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsAgentGitDevWorkstationOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsAgentGitDevWorkstationOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// Query and header parameters of [`DevWorkstationsGitOps::list_dev_workstation_agent_git_prs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions {
    /// Clone directory under `/workspace`, as returned by
    /// `GET /api/dev/workstations/{id}/repositories`.
    pub repo: Option<String>,
}

impl DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { repo: None }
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

/// The dev workstations git ops API, from the client's
/// [`dev_workstations_git_ops`](crate::api::Hyperfluid::dev_workstations_git_ops).
#[derive(Clone)]
pub struct DevWorkstationsGitOps {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsGitOps {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsGitOps")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsGitOps {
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

    /// `GET /api/dev/workstations/{id}/agent/git/branches`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_dev_workstation_agent_git_branches(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions>>,
    ) -> crate::api::Call<crate::models::BranchList> {
        let DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/git/branches",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/git/checkout`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn agent_git_checkout_dev_workstation(
        &self,
        id: uuid::Uuid,
        checkout_request: crate::models::CheckoutRequest,
        options: impl Into<Option<DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions>>,
    ) -> crate::api::Call<crate::models::BranchList> {
        let DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/git/checkout",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_body_param(checkout_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/git/commit`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn agent_git_commit_dev_workstation(
        &self,
        id: uuid::Uuid,
        commit_request: crate::models::CommitRequest,
        options: impl Into<Option<DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions>>,
    ) -> crate::api::Call<crate::models::CommitResponse> {
        let DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/git/commit",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_body_param(commit_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/git/diff`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_dev_workstation_agent_git_diff(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions>>,
    ) -> crate::api::Call<crate::models::GitDiff> {
        let DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/git/diff",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/git/discard`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn agent_git_discard_dev_workstation(
        &self,
        id: uuid::Uuid,
        discard_request: crate::models::DiscardRequest,
        options: impl Into<Option<DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions>>,
    ) -> crate::api::Call<()> {
        let DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/git/discard",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_body_param(discard_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/dev/workstations/{id}/agent/git/pr`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn agent_git_dev_workstation(
        &self,
        id: uuid::Uuid,
        pr_request: crate::models::PrRequest,
        options: impl Into<Option<DevWorkstationsGitOpsAgentGitDevWorkstationOptions>>,
    ) -> crate::api::Call<crate::models::PrResponse> {
        let DevWorkstationsGitOpsAgentGitDevWorkstationOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/dev/workstations/{id}/agent/git/pr",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_body_param(pr_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/git/prs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500, 503).
    pub fn list_dev_workstation_agent_git_prs(
        &self,
        id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions>>,
    ) -> crate::api::Call<Vec<crate::models::PrSummary>> {
        let DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions { repo } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/git/prs",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_optional_query_param("repo", repo)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/dev/workstations/{id}/agent/git/repos`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_dev_workstation_agent_git_repos(
        &self,
        id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::GitRepoStatus>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/workstations/{id}/agent/git/repos",
        )
        .with_styled_path_param("id", &id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
