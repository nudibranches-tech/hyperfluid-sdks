// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The image trust API, from the client's
/// [`image_trust`](crate::api::Hyperfluid::image_trust).
#[derive(Clone)]
pub struct ImageTrust {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ImageTrust {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ImageTrust")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ImageTrust {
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

    /// Whether each digest is signed by a signer trusted for the organization,
    /// and by whom.
    ///
    /// `POST /api/v1/orgs/{organization_id}/image-trust/digests`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn create_digest(
        &self,
        organization_id: uuid::Uuid,
        digest_signatures_request: crate::models::DigestSignaturesRequest,
    ) -> crate::api::Call<crate::models::DigestSignaturesResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/orgs/{organization_id}/image-trust/digests",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(digest_signatures_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
