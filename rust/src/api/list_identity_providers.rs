// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The list identity providers API, from the client's
/// [`list_identity_providers`](crate::api::Hyperfluid::list_identity_providers).
#[derive(Clone)]
pub struct ListIdentityProviders {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ListIdentityProviders {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ListIdentityProviders")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ListIdentityProviders {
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

    /// `GET /api/v1/invitations/{token}/identity-providers`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_invitation_identity_providers(
        &self,
        token: &str,
    ) -> crate::api::Call<Vec<crate::models::InvitationIdentityProvider>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/invitations/{token}/identity-providers",
        )
        .with_path_param("token", token)
        .with_security(&[])
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
