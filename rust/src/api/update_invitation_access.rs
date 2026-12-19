// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The update invitation access API, from the client's
/// [`update_invitation_access`](crate::api::Hyperfluid::update_invitation_access).
#[derive(Clone)]
pub struct UpdateInvitationAccess {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for UpdateInvitationAccess {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("UpdateInvitationAccess")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl UpdateInvitationAccess {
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

    /// Replaces the whole access of a pending invitation. Rows that stay keep their author;
    /// removing a row is always allowed, adding one needs the rights to give it. A legacy
    /// invitation becomes explicit: the list sent is all it will give from then on.
    ///
    /// Widening a `link` invitation (a row, an environment or a group added) replaces its token:
    /// the old link stops working, and `invite_url` carries the new one when the editor may hand
    /// out every row, otherwise it is `null` and `token_rotated` is true.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/invitations/{invitation_id}/access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500).
    pub fn update_organization_invitation_access(
        &self,
        organization_id: uuid::Uuid,
        invitation_id: uuid::Uuid,
        invitation_access_request: crate::models::InvitationAccessRequest,
    ) -> crate::api::Call<crate::models::UpdatedInvitationAccess> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("invitation_id", invitation_id, "simple", false)
        .with_body_param(invitation_access_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
