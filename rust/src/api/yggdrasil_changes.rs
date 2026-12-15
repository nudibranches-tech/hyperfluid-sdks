// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilChanges::retrieve_compare`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilChangesRetrieveCompareOptions {
    /// One run of the Change: the commits it pushed, instead of the whole Change.
    pub run_id: Option<uuid::Uuid>,
}

impl YggdrasilChangesRetrieveCompareOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { run_id: None }
    }

    /// Sets the `run_id` query parameter.
    #[must_use]
    pub fn run_id(mut self, run_id: impl Into<uuid::Uuid>) -> Self {
        self.run_id = Some(run_id.into());
        self
    }

    /// Sets the `run_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_run_id(mut self, run_id: Option<uuid::Uuid>) -> Self {
        self.run_id = run_id;
        self
    }
}

/// The yggdrasil changes API, from
/// [`Yggdrasil::changes`](crate::api::Yggdrasil::changes).
#[derive(Clone)]
pub struct YggdrasilChanges {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilChanges {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilChanges")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilChanges {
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

    /// The build API, with the options of this one.
    #[must_use]
    pub fn build(&self) -> super::YggdrasilChangesBuild {
        super::YggdrasilChangesBuild::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The describe API, with the options of this one.
    #[must_use]
    pub fn describe(&self) -> super::YggdrasilChangesDescribe {
        super::YggdrasilChangesDescribe::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The instructions API, with the options of this one.
    #[must_use]
    pub fn instructions(&self) -> super::YggdrasilChangesInstructions {
        super::YggdrasilChangesInstructions::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The plan API, with the options of this one.
    #[must_use]
    pub fn plan(&self) -> super::YggdrasilChangesPlan {
        super::YggdrasilChangesPlan::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The proposal API, with the options of this one.
    #[must_use]
    pub fn proposal(&self) -> super::YggdrasilChangesProposal {
        super::YggdrasilChangesProposal::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// A Change with its item deltas, its Plan, its approvals and what the caller may do.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Give one approval the catalog's rules ask of a Change in review (slice S7): the rule at the
    /// version the caller saw, on the subject they saw. By who the rule names (the app's owner, a team,
    /// the catalog admins), never by the Change's author. Two rules naming the same person are two
    /// approvals.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/approvals`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn approve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        approve_change_request: crate::models::ApproveChangeRequest,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/approvals")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(approve_change_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Close a Change without merging it. Its author or the product's owner team may.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/close`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn close(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/close")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Comment on a live Change, one of its layers or one of its Spec items: a `comment` line of its
    /// activity, by any person of the catalog.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/comments`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn create_comment(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        comment_request: crate::models::CommentRequest,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/comments")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(comment_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The commits and files a Change brings, from the commit of `main` it started from to its head (to
    /// the commit it merged as, once applied); with `run_id`, what one of its runs pushed. Each file's
    /// diff is read with the product's `code/diff` and the `base` and `head` this answers with.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/compare`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve_compare(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilChangesRetrieveCompareOptions>>,
    ) -> crate::api::Call<crate::models::CodeCompare> {
        let YggdrasilChangesRetrieveCompareOptions { run_id } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/compare")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_optional_query_param("run_id", run_id)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// A Change's screens before (`main` at its base) and after (its head), one row per screen-state
    /// and width, with the findings each side adds or fixes.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/design`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve_design(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeDesignView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/design")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Apply a Change (UI "Apply", ADR-0060 D13.4): queued on the product's apply lock. The job brings
    /// the branch up to date when it is behind (a clean merge only), waits for that head's Build and
    /// checks, and fast-forwards `main`, or sends the Change back with the reason (`code_conflict`,
    /// `build_failed`, `checks_failed`, `item_conflict`, `approvals_moved`). In continuous mode it then
    /// cuts the release and puts it on Staging as the person who applied.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/merge`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn merge(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/merge")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The live draft of a Change for the caller: the app the Builder keeps running in the Code
    /// session of the caller's active run, its port, and whether the sandbox runs. Framed through the
    /// session's preview (`POST …/code/sessions/{code_session_id}/preview-authorize/{port}`), which
    /// only the session's owner may open; absent for anyone else, and once the run ended.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/draft`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn preview_draft(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DraftPreviewView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/draft")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// What the Change's Preview answers about being framed: its `X-Frame-Options` and the
    /// `frame-ancestors` of its policy, read from one `GET /` of the running app.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/frame`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn preview_frame(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PreviewFrameView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/frame")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Start a stopped Preview: its app runs again, and sleeps after 30 minutes without a request.
    /// The same people as Stop. Recorded in the Change's activity.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/start`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn preview_start(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PreviewEntry> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/start")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Stop a Preview: its app scales to nothing until someone starts it (or a new Build reaches
    /// it). Whoever writes the Change, or the product's owner or steward team; the caller also needs
    /// the update right on the app. Recorded in the Change's activity.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/stop`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn preview_stop(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PreviewEntry> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/preview/stop")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Whether a live Change can be put in use now (slice S7): what the catalog's approval rules ask of
    /// it against what Production runs, which approvals are given and by whom, the checks of the Build
    /// of its head, and what still stops Apply or Ship. A read.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/readiness`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve_readiness(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Readiness> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/readiness")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Request changes on one layer of a Change in review, at the hash the reviewer read: the Change
    /// goes back to its author as a draft, the reason recorded in its activity. By someone who may
    /// approve that layer.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/request-changes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn create_request_change(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
        request_changes_request: crate::models::RequestChangesRequest,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/request-changes")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_body_param(request_changes_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Ship (Solo only): Submit, the caller's approvals ("no second person"), Apply, then the release,
    /// Staging, the sign-off and Production, in order and through the same gates. What can be done now
    /// is done; the console carries the rest as the caller. Answers where it got and what stopped it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/ship`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 502).
    pub fn ship(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ShipResult> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/ship")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Ask for review: the draft is complete. Clears every current-draft pointer to it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/submit`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn submit(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/submit")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Bring the branch up to date: `main` is merged into it and the Change keeps its own commits.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/update`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/update")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Take a Change in review back to draft.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/withdraw`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn withdraw(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        change_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/withdraw")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("change_id", change_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
