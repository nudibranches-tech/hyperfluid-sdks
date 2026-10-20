// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsScm::list_dev_scm_branches`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsScmListDevScmBranchesOptions {
    /// Full repository path as returned in `full_name`: `owner/name` on GitHub,
    /// `group/project` or `group/subgroup/project` on GitLab.
    pub repo: String,
}

impl DevWorkstationsScmListDevScmBranchesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(repo: impl Into<String>) -> Self {
        Self { repo: repo.into() }
    }
}

/// Query and header parameters of [`DevWorkstationsScm::list_dev_scm_repositories`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsScmListDevScmRepositoriesOptions {
    /// Case-insensitive substring filter. A repository matches on its
    /// `full_name`, and on GitLab also on its display name, which the path is
    /// only a slug of (`Billing Service` lives at `acme/billing-service`).
    ///
    /// The forge sees it: GitLab searches its whole project list server-side,
    /// and GitHub — whose listing is affiliation-scoped and has no server-side
    /// search that keeps that scope — is walked page by page until the matches
    /// are found. Without that, a needle applied only to the first 100 rows
    /// answered "no matches" for any repository outside the 100 most recently
    /// active ones, and the picker is a closed list with no way to type the path
    /// in by hand.
    pub q: Option<String>,
}

impl DevWorkstationsScmListDevScmRepositoriesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { q: None }
    }

    /// Sets the `q` query parameter.
    #[must_use]
    pub fn q(mut self, q: impl Into<String>) -> Self {
        self.q = Some(q.into());
        self
    }

    /// Sets the `q` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_q(mut self, q: Option<String>) -> Self {
        self.q = q;
        self
    }
}

/// Query and header parameters of [`DevWorkstationsScm::list_scm_branches`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct DevWorkstationsScmListScmBranchesOptions {
    /// Full repository path as returned in `full_name`: `owner/name` on GitHub,
    /// `group/project` or `group/subgroup/project` on GitLab.
    pub repo: String,
}

impl DevWorkstationsScmListScmBranchesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(repo: impl Into<String>) -> Self {
        Self { repo: repo.into() }
    }
}

/// Query and header parameters of [`DevWorkstationsScm::list_scm_repositories`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsScmListScmRepositoriesOptions {
    /// Case-insensitive substring filter. A repository matches on its
    /// `full_name`, and on GitLab also on its display name, which the path is
    /// only a slug of (`Billing Service` lives at `acme/billing-service`).
    ///
    /// The forge sees it: GitLab searches its whole project list server-side,
    /// and GitHub — whose listing is affiliation-scoped and has no server-side
    /// search that keeps that scope — is walked page by page until the matches
    /// are found. Without that, a needle applied only to the first 100 rows
    /// answered "no matches" for any repository outside the 100 most recently
    /// active ones, and the picker is a closed list with no way to type the path
    /// in by hand.
    pub q: Option<String>,
}

impl DevWorkstationsScmListScmRepositoriesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { q: None }
    }

    /// Sets the `q` query parameter.
    #[must_use]
    pub fn q(mut self, q: impl Into<String>) -> Self {
        self.q = Some(q.into());
        self
    }

    /// Sets the `q` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_q(mut self, q: Option<String>) -> Self {
        self.q = q;
        self
    }
}

/// The dev workstations scm API, from the client's
/// [`dev_workstations_scm`](crate::api::Hyperfluid::dev_workstations_scm).
#[derive(Clone)]
pub struct DevWorkstationsScm {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsScm {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsScm")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsScm {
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

    /// `GET /api/dev/scm/{secret_id}/branches`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_dev_scm_branches(
        &self,
        secret_id: uuid::Uuid,
        options: DevWorkstationsScmListDevScmBranchesOptions,
    ) -> crate::api::Call<Vec<crate::models::ScmBranch>> {
        let DevWorkstationsScmListDevScmBranchesOptions { repo } = options;

        crate::request::Request::new(http::Method::GET, "/api/dev/scm/{secret_id}/branches")
            .with_styled_path_param("secret_id", &secret_id, "simple", false)
            .with_query_param("repo", &repo)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/dev/scm/{secret_id}/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_dev_scm_repositories(
        &self,
        secret_id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsScmListDevScmRepositoriesOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ScmRepository>> {
        let DevWorkstationsScmListDevScmRepositoriesOptions { q } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/dev/scm/{secret_id}/repositories")
            .with_styled_path_param("secret_id", &secret_id, "simple", false)
            .with_optional_query_param("q", q)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/scm/{secret_id}/branches`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_scm_branches(
        &self,
        secret_id: uuid::Uuid,
        options: DevWorkstationsScmListScmBranchesOptions,
    ) -> crate::api::Call<Vec<crate::models::ScmBranch>> {
        let DevWorkstationsScmListScmBranchesOptions { repo } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/scm/{secret_id}/branches")
            .with_styled_path_param("secret_id", &secret_id, "simple", false)
            .with_query_param("repo", &repo)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/scm/{secret_id}/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_scm_repositories(
        &self,
        secret_id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsScmListScmRepositoriesOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ScmRepository>> {
        let DevWorkstationsScmListScmRepositoriesOptions { q } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/scm/{secret_id}/repositories")
            .with_styled_path_param("secret_id", &secret_id, "simple", false)
            .with_optional_query_param("q", q)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
