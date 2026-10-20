// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The register invitation API, from the client's
/// [`register_invitation`](crate::api::Hyperfluid::register_invitation).
#[derive(Clone)]
pub struct RegisterInvitation {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RegisterInvitation {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RegisterInvitation")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RegisterInvitation {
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

    /// `POST /api/v1/invitations/{token}/register`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn register_invitation(
        &self,
        token: &str,
        register_invitation_request: crate::models::RegisterInvitationRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/invitations/{token}/register")
            .with_path_param("token", token)
            .with_security(&[])
            .with_body_param(register_invitation_request)
            .with_options(&self.options)
            .empty(&self.cfg)
    }
}
