// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The helm conversion API, from the client's
/// [`helm_conversion`](crate::api::Hyperfluid::helm_conversion).
#[derive(Clone)]
pub struct HelmConversion {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for HelmConversion {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("HelmConversion")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl HelmConversion {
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

    /// The repositories API, with the options of this one.
    #[must_use]
    pub fn repositories(&self) -> super::HelmConversionRepositories {
        super::HelmConversionRepositories::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The runs API, with the options of this one.
    #[must_use]
    pub fn runs(&self) -> super::HelmConversionRuns {
        super::HelmConversionRuns::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The settings API, with the options of this one.
    #[must_use]
    pub fn settings(&self) -> super::HelmConversionSettings {
        super::HelmConversionSettings::new(self.cfg.clone()).with_options(self.options.clone())
    }
}
