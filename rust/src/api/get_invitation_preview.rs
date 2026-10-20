// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The get invitation preview API, from the client's
/// [`get_invitation_preview`](crate::api::Hyperfluid::get_invitation_preview).
#[derive(Clone)]
pub struct GetInvitationPreview {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GetInvitationPreview {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GetInvitationPreview")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GetInvitationPreview {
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

    /// `GET /api/v1/invitations/{token}/preview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn preview_invitation(
        &self,
        token: &str,
    ) -> crate::api::Call<crate::models::InvitationPreview> {
        crate::request::Request::new(http::Method::GET, "/api/v1/invitations/{token}/preview")
            .with_path_param("token", token)
            .with_security(&[])
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
