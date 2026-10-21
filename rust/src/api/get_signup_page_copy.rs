// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The get signup page copy API, from the client's
/// [`get_signup_page_copy`](crate::api::Hyperfluid::get_signup_page_copy).
#[derive(Clone)]
pub struct GetSignupPageCopy {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GetSignupPageCopy {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GetSignupPageCopy")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GetSignupPageCopy {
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

    /// The platform's copy overrides for the public pages, shaped as i18next
    /// resource bundles the SPA merges over its own.
    ///
    /// Unauthenticated by construction: this is what an anonymous visitor reads
    /// before any account exists. It returns nothing but copy a platform admin
    /// deliberately published, and an empty object on a deployment that never
    /// customised it — in which case the pages render the wording shipped in the
    /// bundle, which is also what happens if this call fails.
    ///
    /// `GET /api/v1/signup-page-copy/{locale}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn retrieve_signup_page_copy(
        &self,
        locale: &str,
    ) -> crate::api::Call<crate::models::PublicSignupPageCopy> {
        crate::request::Request::new(http::Method::GET, "/api/v1/signup-page-copy/{locale}")
            .with_path_param("locale", locale)
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
