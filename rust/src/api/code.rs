// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The code API, from the client's
/// [`code`](crate::api::Hyperfluid::code).
#[derive(Clone)]
pub struct Code {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Code {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Code")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Code {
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

    /// The profiles API, with the options of this one.
    #[must_use]
    pub fn profiles(&self) -> super::CodeProfiles {
        super::CodeProfiles::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The sessions API, with the options of this one.
    #[must_use]
    pub fn sessions(&self) -> super::CodeSessions {
        super::CodeSessions::new(self.cfg.clone()).with_options(self.options.clone())
    }
}
