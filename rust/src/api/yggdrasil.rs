// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The yggdrasil API, from the client's
/// [`yggdrasil`](crate::api::Hyperfluid::yggdrasil).
#[derive(Clone)]
pub struct Yggdrasil {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Yggdrasil {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Yggdrasil")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Yggdrasil {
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

    /// The approval rules API, with the options of this one.
    #[must_use]
    pub fn approval_rules(&self) -> super::YggdrasilApprovalRules {
        super::YggdrasilApprovalRules::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The assist API, with the options of this one.
    #[must_use]
    pub fn assist(&self) -> super::YggdrasilAssist {
        super::YggdrasilAssist::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The builds API, with the options of this one.
    #[must_use]
    pub fn builds(&self) -> super::YggdrasilBuilds {
        super::YggdrasilBuilds::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The changes API, with the options of this one.
    #[must_use]
    pub fn changes(&self) -> super::YggdrasilChanges {
        super::YggdrasilChanges::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The drafts API, with the options of this one.
    #[must_use]
    pub fn drafts(&self) -> super::YggdrasilDrafts {
        super::YggdrasilDrafts::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The nodes API, with the options of this one.
    #[must_use]
    pub fn nodes(&self) -> super::YggdrasilNodes {
        super::YggdrasilNodes::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The products API, with the options of this one.
    #[must_use]
    pub fn products(&self) -> super::YggdrasilProducts {
        super::YggdrasilProducts::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The releases API, with the options of this one.
    #[must_use]
    pub fn releases(&self) -> super::YggdrasilReleases {
        super::YggdrasilReleases::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The runs API, with the options of this one.
    #[must_use]
    pub fn runs(&self) -> super::YggdrasilRuns {
        super::YggdrasilRuns::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The settings API, with the options of this one.
    #[must_use]
    pub fn settings(&self) -> super::YggdrasilSettings {
        super::YggdrasilSettings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The style API, with the options of this one.
    #[must_use]
    pub fn style(&self) -> super::YggdrasilStyle {
        super::YggdrasilStyle::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// One attempt to wake an app of the organization (a Preview's, or Staging's or Production's, which
    /// may run in another harbor) before it is opened: one request to the address the operator
    /// reported for it, which wakes a Preview asleep. `awake` once the app answers with something other
    /// than a 5xx; until then the page asks again, so a person never lands on the `502` a cold start
    /// may answer. Nothing is written: the request is the one a browser would send. The app is read as
    /// the caller may read it: one they may not read is `unreadable`, never knocked on.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/apps/{app_id}/wake`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn wake_app(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::AppWake> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/apps/{app_id}/wake")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("app_id", app_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The caller's teams, the Tree of the catalog (the harbor of the route) and its settings.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/home`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_home(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Home> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/home",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// What waits on the caller across the products of the catalog (the oldest first), each product's
    /// next step whoever takes it (the catalog's "Next" column), and the Changes whose state could not
    /// be read.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/inbox`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_inbox(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Inbox> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/inbox",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Reassign a Task to the AI or to a person, or move its status. Not an edit of the Plan.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/plan-tasks/{task_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn update_plan_task(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        task_id: uuid::Uuid,
        update_task_request: crate::models::UpdateTaskRequest,
    ) -> crate::api::Call<crate::models::PlanView> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/plan-tasks/{task_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("task_id", task_id, "simple", false)
            .with_body_param(update_task_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every app of the catalog: its owner team, the version in use (or what it waits for, and for
    /// whom), who may reach it, the data it holds, what it uses, and how the version in use runs.
    /// Production's apps are read with the caller's own container-app rights.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/portfolio`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_portfolio(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Portfolio> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/portfolio",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The caller's newest New product in progress in this catalog, when they have one. Kept for a
    /// console that still reads the single draft: the journey reads `…/drafts/{draft_id}`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_product_draft(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ProductDraftSlot> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Saves over the caller's newest New product in progress, or starts one. Kept for a console that
    /// still saves the single draft: the journey saves `…/drafts/{draft_id}`.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 422).
    pub fn update_product_draft(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        save_product_draft_request: crate::models::SaveProductDraftRequest,
    ) -> crate::api::Call<crate::models::SavedProductDraft> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(save_product_draft_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Drops the caller's newest New product in progress. Kept for a console that still drops the
    /// single draft: the journey drops `…/drafts/{draft_id}`.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn delete_product_draft(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/product-draft",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// What this environment still needs before the caller can take an app from a need to a running
    /// build, each item with its code, a sentence, whether it blocks, and whether the caller may fix
    /// it (and where): the AI model and whether its provider takes the key (the last check, at most
    /// a few minutes old: the provider is not asked on every read), the code host, the caller's right
    /// to create workstations, and a build runner or the right to create one (the Builder's
    /// preflight). Empty and `ready` when nothing is missing. A read.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/readiness`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve_readiness(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SetupReadiness> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/readiness",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The templates a new product can start from, with the parts, database and volume each starts with.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/templates`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_templates(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Template>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/templates",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
