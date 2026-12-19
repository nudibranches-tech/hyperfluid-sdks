// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The redeem invitation API, from the client's
/// [`redeem_invitation`](crate::api::Hyperfluid::redeem_invitation).
#[derive(Clone)]
pub struct RedeemInvitation {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RedeemInvitation {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RedeemInvitation")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RedeemInvitation {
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

    /// `POST /api/v1/invitations/{token}/redeem`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn redeem_invitation(&self, token: &str) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/invitations/{token}/redeem")
            .with_path_param("token", token)
            .with_options(&self.options)
            .empty(&self.cfg)
    }
}
