// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The container apps git source harbors API, from
/// [`ContainerAppsGitSource::harbors`](crate::api::ContainerAppsGitSource::harbors).
#[derive(Clone)]
pub struct ContainerAppsGitSourceHarbors {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsGitSourceHarbors {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsGitSourceHarbors")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsGitSourceHarbors {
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
    pub fn container_apps(&self) -> super::ContainerAppsGitSourceHarborsContainerApps {
        super::ContainerAppsGitSourceHarborsContainerApps::new(self.cfg.clone())
            .with_options(self.options.clone())
    }
}
