// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The container apps git source container apps API, from
/// [`ContainerAppsGitSource::container_apps`](crate::api::ContainerAppsGitSource::container_apps).
#[derive(Clone)]
pub struct ContainerAppsGitSourceContainerApps {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsGitSourceContainerApps {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsGitSourceContainerApps")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsGitSourceContainerApps {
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

    /// The image source API, with the options of this one.
    #[must_use]
    pub fn image_source(&self) -> super::ContainerAppsGitSourceContainerAppsImageSource {
        super::ContainerAppsGitSourceContainerAppsImageSource::new(self.cfg.clone())
            .with_options(self.options.clone())
    }
}
