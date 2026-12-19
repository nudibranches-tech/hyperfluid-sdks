// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The resend invitation API, from the client's
/// [`resend_invitation`](crate::api::Hyperfluid::resend_invitation).
#[derive(Clone)]
pub struct ResendInvitation {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ResendInvitation {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ResendInvitation")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ResendInvitation {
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

    /// `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn resend_organization_invitation(
        &self,
        organization_id: uuid::Uuid,
        invitation_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrganizationInvitation> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("invitation_id", invitation_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
