// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The get invitation access API, from the client's
/// [`get_invitation_access`](crate::api::Hyperfluid::get_invitation_access).
#[derive(Clone)]
pub struct GetInvitationAccess {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for GetInvitationAccess {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("GetInvitationAccess")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl GetInvitationAccess {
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

    /// What an invitation will give, whole: every environment of every role, with its id, name
    /// and slug, and every group. A legacy invitation shows its `role_id` as one
    /// organization-wide row.
    ///
    /// `GET /api/v1/organizations/{organization_id}/invitations/{invitation_id}/access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_invitation_access(
        &self,
        organization_id: uuid::Uuid,
        invitation_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::InvitationAccessView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("invitation_id", invitation_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
