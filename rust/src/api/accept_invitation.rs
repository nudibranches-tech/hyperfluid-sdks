// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The accept invitation API, from the client's
/// [`accept_invitation`](crate::api::Hyperfluid::accept_invitation).
#[derive(Clone)]
pub struct AcceptInvitation {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AcceptInvitation {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AcceptInvitation")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AcceptInvitation {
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

    /// `POST /api/v1/invitations/{token}/accept`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn accept_invitation(
        &self,
        token: &str,
        accept_invitation_body: impl Into<Option<crate::models::AcceptInvitationBody>>,
    ) -> crate::api::Call<()> {
        let accept_invitation_body = accept_invitation_body.into();

        crate::request::Request::new(http::Method::POST, "/api/v1/invitations/{token}/accept")
            .with_path_param("token", token)
            .with_optional_body_param(accept_invitation_body)
            .with_options(&self.options)
            .empty(&self.cfg)
    }
}
