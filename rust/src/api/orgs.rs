// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The orgs API, from the client's
/// [`orgs`](crate::api::Hyperfluid::orgs).
#[derive(Clone)]
pub struct Orgs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Orgs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Orgs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Orgs {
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

    /// The data docks API, with the options of this one.
    #[must_use]
    pub fn data_docks(&self) -> super::OrgsDataDocks {
        super::OrgsDataDocks::new(self.cfg.clone()).with_options(self.options.clone())
    }
}
