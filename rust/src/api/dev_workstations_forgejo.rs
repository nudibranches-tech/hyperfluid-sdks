// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`DevWorkstationsForgejo::list_dev_forgejo_repositories`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct DevWorkstationsForgejoListDevForgejoRepositoriesOptions {
    /// Case-insensitive substring filter applied on `full_name`.
    pub q: Option<String>,
}

impl DevWorkstationsForgejoListDevForgejoRepositoriesOptions {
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

/// The dev workstations forgejo API, from the client's
/// [`dev_workstations_forgejo`](crate::api::Hyperfluid::dev_workstations_forgejo).
#[derive(Clone)]
pub struct DevWorkstationsForgejo {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for DevWorkstationsForgejo {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("DevWorkstationsForgejo")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl DevWorkstationsForgejo {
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

    /// `GET /api/dev/forgejo/{harbor_id}/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_dev_forgejo_repositories(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<DevWorkstationsForgejoListDevForgejoRepositoriesOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ForgejoRepoEntry>> {
        let DevWorkstationsForgejoListDevForgejoRepositoriesOptions { q } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/forgejo/{harbor_id}/repositories",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_optional_query_param("q", q)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn list_dev_forgejo_repository_branches(
        &self,
        harbor_id: uuid::Uuid,
        owner: &str,
        name: &str,
    ) -> crate::api::Call<Vec<String>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches",
        )
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_path_param("owner", owner)
        .with_path_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
