// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The managed postgre sq ls API, from the client's
/// [`managed_postgre_sq_ls`](crate::api::Hyperfluid::managed_postgre_sq_ls).
#[derive(Clone)]
pub struct ManagedPostgreSqLs {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgreSqLs {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgreSqLs")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgreSqLs {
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

    /// The harbors API, with the options of this one.
    #[must_use]
    pub fn harbors(&self) -> super::ManagedPostgreSqLsHarbors {
        super::ManagedPostgreSqLsHarbors::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The managed postgresqls API, with the options of this one.
    #[must_use]
    pub fn managed_postgresqls(&self) -> super::ManagedPostgreSqLsManagedPostgresqls {
        super::ManagedPostgreSqLsManagedPostgresqls::new(self.cfg.clone())
            .with_options(self.options.clone())
    }
}
