// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilProducts::retrieve_architecture`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilProductsRetrieveArchitectureOptions {
    /// A recorded version of `main`; the head by default.
    pub version: Option<i32>,
    /// A Change: its architecture once applied, beside the one it started from.
    pub change: Option<uuid::Uuid>,
}

impl YggdrasilProductsRetrieveArchitectureOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            version: None,
            change: None,
        }
    }

    /// Sets the `version` query parameter.
    #[must_use]
    pub fn version(mut self, version: impl Into<i32>) -> Self {
        self.version = Some(version.into());
        self
    }

    /// Sets the `version` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_version(mut self, version: Option<i32>) -> Self {
        self.version = version;
        self
    }

    /// Sets the `change` query parameter.
    #[must_use]
    pub fn change(mut self, change: impl Into<uuid::Uuid>) -> Self {
        self.change = Some(change.into());
        self
    }

    /// Sets the `change` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_change(mut self, change: Option<uuid::Uuid>) -> Self {
        self.change = change;
        self
    }
}

/// Query and header parameters of [`YggdrasilProducts::export_openspec`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilProductsExportOpenspecOptions {
    /// A recorded version of `main`; the head by default.
    pub version: Option<i32>,
}

impl YggdrasilProductsExportOpenspecOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { version: None }
    }

    /// Sets the `version` query parameter.
    #[must_use]
    pub fn version(mut self, version: impl Into<i32>) -> Self {
        self.version = Some(version.into());
        self
    }

    /// Sets the `version` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_version(mut self, version: Option<i32>) -> Self {
        self.version = version;
        self
    }
}

/// Query and header parameters of [`YggdrasilProducts::retrieve_spec`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilProductsRetrieveSpecOptions {
    /// A recorded version of `main`; the head by default.
    pub version: Option<i32>,
    /// The open Change whose branch to read instead of `main`.
    pub change_id: Option<uuid::Uuid>,
}

impl YggdrasilProductsRetrieveSpecOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            version: None,
            change_id: None,
        }
    }

    /// Sets the `version` query parameter.
    #[must_use]
    pub fn version(mut self, version: impl Into<i32>) -> Self {
        self.version = Some(version.into());
        self
    }

    /// Sets the `version` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_version(mut self, version: Option<i32>) -> Self {
        self.version = version;
        self
    }

    /// Sets the `change_id` query parameter.
    #[must_use]
    pub fn change_id(mut self, change_id: impl Into<uuid::Uuid>) -> Self {
        self.change_id = Some(change_id.into());
        self
    }

    /// Sets the `change_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_change_id(mut self, change_id: Option<uuid::Uuid>) -> Self {
        self.change_id = change_id;
        self
    }
}

/// The yggdrasil products API, from
/// [`Yggdrasil::products`](crate::api::Yggdrasil::products).
#[derive(Clone)]
pub struct YggdrasilProducts {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilProducts {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilProducts")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilProducts {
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

    /// The code API, with the options of this one.
    #[must_use]
    pub fn code(&self) -> super::YggdrasilProductsCode {
        super::YggdrasilProductsCode::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The design API, with the options of this one.
    #[must_use]
    pub fn design(&self) -> super::YggdrasilProductsDesign {
        super::YggdrasilProductsDesign::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The environments API, with the options of this one.
    #[must_use]
    pub fn environments(&self) -> super::YggdrasilProductsEnvironments {
        super::YggdrasilProductsEnvironments::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The releases API, with the options of this one.
    #[must_use]
    pub fn releases(&self) -> super::YggdrasilProductsReleases {
        super::YggdrasilProductsReleases::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The style API, with the options of this one.
    #[must_use]
    pub fn style(&self) -> super::YggdrasilProductsStyle {
        super::YggdrasilProductsStyle::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// A product with its owner, Changes and releases.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ProductView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete a product and its history; refused while an environment has an app or a Change is open.
    /// Its repository is archived, never deleted.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Rename a product, change its owner or steward team (the current team must
    /// consent and be a member, a holder of `GroupUpdate` repairs a lost one), or
    /// name its Preview and Production harbor, which must be the catalog's own.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        update_product_request: crate::models::UpdateProductRequest,
    ) -> crate::api::Call<crate::models::ProductView> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(update_product_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// What the product is made of and where it runs: its parts, databases, volumes and links, each with
    /// the file and line it is read from, at a recorded version of `main` (the head by default) or for
    /// a Change (before and after); the deployments that run it now; and the Guardrails of the Plan
    /// that made it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/architecture`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve_architecture(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilProductsRetrieveArchitectureOptions>>,
    ) -> crate::api::Call<crate::models::Architecture> {
        let YggdrasilProductsRetrieveArchitectureOptions { version, change } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/architecture")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("version", version)
            .with_optional_query_param("change", change)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
    /// model and the hosts its template declares), whether the caller may allow one, and the team that
    /// decides: the steward team, else the owner team.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_builder_egress(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::BuilderEgressView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
    /// profile when the next run starts, one added reaches it at once. Only the steward team, else the
    /// owner team, may.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422).
    pub fn update_builder_egress(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        set_builder_egress_request: crate::models::SetBuilderEgressRequest,
    ) -> crate::api::Call<crate::models::BuilderEgressView> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(set_builder_egress_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Allow a host a Builder ran into for every Builder session of the product: kept with the
    /// product (every teammate's run gets it too) and added at once to the product's Builder profile,
    /// so a run blocked on it goes on without a restart. Only the steward team, else the owner team,
    /// may.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422).
    pub fn builder_egress(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        allow_builder_egress_request: crate::models::AllowBuilderEgressRequest,
    ) -> crate::api::Call<crate::models::BuilderEgressView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/builder-egress")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(allow_builder_egress_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant, the
    /// Spec it wrote from a sentence, in one commit by the caller.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/changes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 429, 502).
    pub fn create_change(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        create_change_request: crate::models::CreateChangeRequest,
    ) -> crate::api::Call<crate::models::ChangeView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/changes")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(create_change_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Run the Example checks of the release Staging runs. The console calls the
    /// app over HTTP, step by step, and stores what it answers on Staging: only
    /// these results make an Example Checked or Failing. The owner or the technical
    /// team runs them, once a minute per product, while Staging runs the release
    /// and is Ready.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/checks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 429).
    pub fn create_check(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::EnvironmentView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/checks")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Describe what's built: opens a draft Change of kind `describe` ("Describe what's built", by the
    /// caller) with the proposals the files make (Parts, Entities, Decisions, Roles), asks a crawl of
    /// `main`'s Build, and starts the Assistant. While one is open, 409 `describe_in_progress: <id>`
    /// names it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/describe`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn describe(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        describe_request: crate::models::DescribeRequest,
    ) -> crate::api::Call<crate::models::DescribeStarted> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/describe")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(describe_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Make another live Change the caller's current draft on this product.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/draft`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn update_draft(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        set_draft_request: crate::models::SetDraftRequest,
    ) -> crate::api::Call<crate::models::ProductView> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/draft")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(set_draft_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
    /// current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
    /// Resource rewrites the draft's `yggdrasil/resources.yaml` (its `infra` layer), admitted against
    /// the resource kind registry and what the organization offers.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/edits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn create_edit(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        spec_edit_request: crate::models::SpecEditRequest,
    ) -> crate::api::Call<crate::models::SpecEditResult> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/edits")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(spec_edit_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// What happened to a product, newest first: every step of its Changes, and each release's life
    /// (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
    /// when, and the Change, release and environment it is about.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/events`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_events(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ProductActivity> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/events")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Open the product in the forge: the caller, a person of the product's owner or steward team, is
    /// put in the repository's forge write team (Change branches and comments; `main` and the tags stay
    /// the console's), and gets the page to open: the repository, or the request to merge of the
    /// Change `change_id` (its branch while it has none). Nobody else's access changes.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/forge-access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn forge_access(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        forge_access_request: crate::models::ForgeAccessRequest,
    ) -> crate::api::Call<crate::models::ForgeAccess> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/forge-access")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_body_param(forge_access_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The later versions a product keeps beside it since it was built from its first one ("Choose a
    /// first version"), by number: what the app's page offers to build next. A read.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/next-versions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_next_versions(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::NextVersion>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/next-versions")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The product's `openspec/` folder at a recorded Spec version, archive included, as a zip.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/openspec`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn export_openspec(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilProductsExportOpenspecOptions>>,
    ) -> crate::api::Call<crate::api::BinaryResponse> {
        let YggdrasilProductsExportOpenspecOptions { version } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/openspec")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("version", version)
            .with_options(&self.options)
        .binary(&self.cfg)
    }

    /// The people of a product: the members of its owner and technical teams, one row per person
    /// with every role they hold.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/people`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_people(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ProductPeople> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/people")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The Previews of the product's draft and open Changes, the newest Change first: running, asleep
    /// (since when), stopped (by whom, when), and whether the caller may stop or start each. One
    /// query; nothing is asked of Kubernetes.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/previews`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_previews(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::PreviewEntry>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/previews")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each with
    /// whether the organization offers it now, the feature it needs, what its `config` reads and what
    /// removing one does; the models the organization's AI gateway offers the product.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/resource-kinds`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 503).
    pub fn list_resource_kinds(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ResourceKindsView> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/resource-kinds")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The Spec at a recorded version of `main`, or at the head of an open Change's branch, read from the
    /// repository: its items, parts, Interfaces, edges, resources and files, and what is wrong in them.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/spec`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 502).
    pub fn retrieve_spec(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilProductsRetrieveSpecOptions>>,
    ) -> crate::api::Call<crate::models::SpecView> {
        let YggdrasilProductsRetrieveSpecOptions { version, change_id } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/spec")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("version", version)
            .with_optional_query_param("change_id", change_id)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
