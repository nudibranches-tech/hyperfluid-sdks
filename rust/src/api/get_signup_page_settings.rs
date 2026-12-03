// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The get signup page settings API, from the client's
/// [`get_signup_page_settings`](crate::api::Hyperfluid::get_signup_page_settings).
#[derive(Clone)]
pub struct GetSignupPageSettings {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GetSignupPageSettings {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GetSignupPageSettings")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GetSignupPageSettings {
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

    /// What the public pages show besides their copy: the partner logos, the
    /// background, how the signup form asks each field with the choices it offers,
    /// and the environment sizes offered.
    ///
    /// Unauthenticated: an anonymous visitor reads it before any account exists.
    /// It never says which plan backs a size.
    ///
    /// `GET /api/v1/signup-page-settings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_signup_page_settings(
        &self,
    ) -> crate::api::Call<crate::models::PublicSignupPageSettings> {
        crate::request::Request::new(http::Method::GET, "/api/v1/signup-page-settings")
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
