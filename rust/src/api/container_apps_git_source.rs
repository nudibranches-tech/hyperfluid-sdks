// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The container apps git source API, from the client's
/// [`container_apps_git_source`](crate::api::Hyperfluid::container_apps_git_source).
#[derive(Clone)]
pub struct ContainerAppsGitSource {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsGitSource {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsGitSource")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsGitSource {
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

    /// The container apps API, with the options of this one.
    #[must_use]
    pub fn container_apps(&self) -> super::ContainerAppsGitSourceContainerApps {
        super::ContainerAppsGitSourceContainerApps::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The harbors API, with the options of this one.
    #[must_use]
    pub fn harbors(&self) -> super::ContainerAppsGitSourceHarbors {
        super::ContainerAppsGitSourceHarbors::new(self.cfg.clone())
            .with_options(self.options.clone())
    }
}
