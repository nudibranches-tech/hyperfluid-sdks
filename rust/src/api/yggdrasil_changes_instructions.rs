// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil changes instructions API, from
/// [`YggdrasilChanges::instructions`](crate::api::YggdrasilChanges::instructions).
#[derive(Clone)]
pub struct YggdrasilChangesInstructions {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilChangesInstructions {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilChangesInstructions")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilChangesInstructions {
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

    /// The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
    /// proposed and kept, the run it started, the files that run changed and the tests of the Build of
    /// what it pushed.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::InstructionEntry>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
    /// instruction kept in `reading`; the AI then reads it against the Change's Spec in the
    /// background: code-only, it becomes a Plan revision with a Task for it, then a run (`building`);
    /// a change of behaviour comes back as Spec edits proposed in the Change (`proposed`), which the
    /// person keeps, edits or drops before anything runs; edits reaching a feature the Change does not
    /// touch wait for `scope` (`needs_choice`); a question is answered (`answered`), even while a
    /// proposal waits or building is blocked; a refusal is kept on the row (`failed`, `error`:
    /// `proposal_pending` for an instruction while a proposal waits). `GET …/instructions` follows it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        instruct_request: crate::models::InstructRequest,
    ) -> crate::api::Call<crate::models::InstructionView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(instruct_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
    /// that changes something is sent as an instruction of its own, pointing where the question
    /// pointed, and answered like `POST …/instructions` (202, the new instruction being read); a
    /// "not now" changes nothing and the question comes back (200).
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions/{instruction_id}/choose`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn choose(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        instruction_id: uuid::Uuid,
        choose_request: crate::models::ChooseRequest,
    ) -> crate::api::Call<crate::models::InstructionView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/instructions/{instruction_id}/choose")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_styled_path_param("instruction_id", instruction_id, "simple", false)
            .with_body_param(choose_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
