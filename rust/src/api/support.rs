// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The support API, from the client's
/// [`support`](crate::api::Hyperfluid::support).
#[derive(Clone)]
pub struct Support {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Support {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Support")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Support {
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

    /// The tickets API, with the options of this one.
    #[must_use]
    pub fn tickets(&self) -> super::SupportTickets {
        super::SupportTickets::new(self.cfg.clone()).with_options(self.options.clone())
    }
}
