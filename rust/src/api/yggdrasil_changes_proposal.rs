// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil changes proposal API, from
/// [`YggdrasilChanges::proposal`](crate::api::YggdrasilChanges::proposal).
#[derive(Clone)]
pub struct YggdrasilChangesProposal {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilChangesProposal {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilChangesProposal")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilChangesProposal {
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

    /// Drop proposed Spec edits, or the whole proposal with its instruction.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/drop`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn drop(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        drop_proposal_request: crate::models::DropProposalRequest,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/drop")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(drop_proposal_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep and
    /// build": the kept edits are written to the branch as the caller, then the instruction becomes a
    /// Plan revision with a Task and a run.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/keep`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn keep(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        keep_proposal_request: crate::models::KeepProposalRequest,
    ) -> crate::api::Call<crate::models::InstructionResult> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/proposal/keep")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(keep_proposal_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
