// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The create invitation API, from the client's
/// [`create_invitation`](crate::api::Hyperfluid::create_invitation).
#[derive(Clone)]
pub struct CreateInvitation {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for CreateInvitation {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CreateInvitation")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl CreateInvitation {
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

    /// `POST /api/v1/organizations/{organization_id}/invitations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_organization_invitation(
        &self,
        organization_id: uuid::Uuid,
        create_invitation_request: crate::models::CreateInvitationRequest,
    ) -> crate::api::Call<crate::models::OrganizationInvitation> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/invitations",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_invitation_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
