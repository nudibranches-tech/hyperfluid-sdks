// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The create invitation link API, from the client's
/// [`create_invitation_link`](crate::api::Hyperfluid::create_invitation_link).
#[derive(Clone)]
pub struct CreateInvitationLink {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CreateInvitationLink {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CreateInvitationLink")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CreateInvitationLink {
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

    /// Mint a shareable link for an existing invitation, for an invitee who can't
    /// receive the email. Nothing is sent. The invitation gets a new token, so
    /// any link emailed or copied before stops working.
    ///
    /// `POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/link`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn create_invitation_link(
        &self,
        organization_id: uuid::Uuid,
        invitation_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::InvitationLink> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/link",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("invitation_id", invitation_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
