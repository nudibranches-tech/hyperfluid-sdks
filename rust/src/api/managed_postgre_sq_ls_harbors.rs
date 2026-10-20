// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The managed postgre sq ls harbors API, from
/// [`ManagedPostgreSqLs::harbors`](crate::api::ManagedPostgreSqLs::harbors).
#[derive(Clone)]
pub struct ManagedPostgreSqLsHarbors {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgreSqLsHarbors {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgreSqLsHarbors")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgreSqLsHarbors {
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

    /// The managed postgresqls API, with the options of this one.
    #[must_use]
    pub fn managed_postgresqls(&self) -> super::ManagedPostgreSqLsHarborsManagedPostgresqls {
        super::ManagedPostgreSqLsHarborsManagedPostgresqls::new(self.cfg.clone())
            .with_options(self.options.clone())
    }
}
