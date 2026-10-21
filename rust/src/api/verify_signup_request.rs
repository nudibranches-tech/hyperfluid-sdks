// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The verify signup request API, from the client's
/// [`verify_signup_request`](crate::api::Hyperfluid::verify_signup_request).
#[derive(Clone)]
pub struct VerifySignupRequest {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VerifySignupRequest {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VerifySignupRequest")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VerifySignupRequest {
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

    /// Redeem the emailed 6-digit code. Errors are deliberately generic 4xx
    /// messages (invalid/expired code) — never confirming or denying whether a
    /// given id/email exists beyond what the caller already knows (they hold the
    /// id returned by the create call).
    ///
    /// `POST /api/v1/signup-requests/{id}/verify`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn verify_signup_request(
        &self,
        id: uuid::Uuid,
        verify_signup_request_body: crate::models::VerifySignupRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/signup-requests/{id}/verify")
            .with_styled_path_param("id", &id, "simple", false)
            .with_security(&[])
            .with_body_param(verify_signup_request_body)
            .with_options(&self.options)
            .empty(&self.cfg)
    }
}
