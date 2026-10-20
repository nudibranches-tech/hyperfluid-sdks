// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The create signup request API, from the client's
/// [`create_signup_request`](crate::api::Hyperfluid::create_signup_request).
#[derive(Clone)]
pub struct CreateSignupRequest {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CreateSignupRequest {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CreateSignupRequest")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CreateSignupRequest {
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

    /// Submit a public trial-signup request (ADR-0026 signup-v1). Sends a 6-digit
    /// email verification code; the id returned here is used by
    /// `/signup-requests/{id}/verify`.
    ///
    /// `POST /api/v1/signup-requests`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create_signup_request(
        &self,
        create_signup_request_body: crate::models::CreateSignupRequestBody,
    ) -> crate::api::Call<crate::models::CreateSignupRequestResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/signup-requests")
            .with_security(&[])
            .with_body_param(create_signup_request_body)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
