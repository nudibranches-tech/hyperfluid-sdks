// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilProductsEnvironments::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilProductsEnvironmentsListOptions {
    /// A Release: adds what pinning it does to each environment.
    pub release_id: Option<uuid::Uuid>,
}

impl YggdrasilProductsEnvironmentsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { release_id: None }
    }

    /// Sets the `release_id` query parameter.
    #[must_use]
    pub fn release_id(mut self, release_id: impl Into<uuid::Uuid>) -> Self {
        self.release_id = Some(release_id.into());
        self
    }

    /// Sets the `release_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_release_id(mut self, release_id: Option<uuid::Uuid>) -> Self {
        self.release_id = release_id;
        self
    }
}

/// The yggdrasil products environments API, from
/// [`YggdrasilProducts::environments`](crate::api::YggdrasilProducts::environments).
#[derive(Clone)]
pub struct YggdrasilProductsEnvironments {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilProductsEnvironments {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilProductsEnvironments")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilProductsEnvironments {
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

    /// Staging and Production: their harbor, the pinned release and what the live
    /// app says about it (read with the caller's own container-app rights).
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilProductsEnvironmentsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::EnvironmentView>> {
        let YggdrasilProductsEnvironmentsListOptions { release_id } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("release_id", release_id)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every move of Staging and Production, newest first: the release put there, the one it
    /// replaced, who moved it, why on a Return, and what the move did to the data.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_history(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::DeploymentEvent>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/history")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set the value of a `secret` resource in an environment: Staging's, Production's, or the one
    /// every Preview of the product shares (draft code never reads a Staging or Production value).
    /// Yggdrasil makes the Secret Manager entry (`ygg/<product>/<prod|stg|preview>/<resource id>`)
    /// empty and never writes it afterwards: only this call or the Secret Manager does. The value is
    /// never returned by any route nor logged. The apps that read it wait until it holds one, then go
    /// on at their place's next tick. The caller needs the right to pin the environment (the
    /// Previews': Staging's) and their own Secret Manager rights on the entry.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{environment}/secrets/{resource_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 503).
    pub fn update_secret(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        environment: SecretEnvironment,
        resource_id: &str,
        set_secret_value_request: crate::models::SetSecretValueRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{environment}/secrets/{resource_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_styled_path_param("environment", environment, "simple", false)
            .with_path_param("resource_id", resource_id)
            .with_body_param(set_secret_value_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Delete the databases, buckets and secrets a decommissioned environment kept, as the caller (a
    /// person of the owner team, with their own delete rights on each). Refused while a final backup
    /// has not completed. No second person approves it. The caller types `<product slug>/<environment>`.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/data/delete`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn data_delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        kind: EnvironmentKind,
        confirm_request: crate::models::ConfirmRequest,
    ) -> crate::api::Call<crate::models::EnvironmentView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/data/delete")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_styled_path_param("kind", kind, "simple", false)
            .with_body_param(confirm_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Decommission Staging or Production: its apps and jobs are removed, a final backup of each of
    /// its databases is asked of the platform, and its databases, buckets and secrets are kept,
    /// detached, until "Delete data". The caller needs the right to pin the environment and types
    /// `<product slug>/<environment>`. On an environment already decommissioned, the final backups
    /// that never started or failed are asked again. A new pin onto it takes its data back.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/decommission`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn decommission(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        kind: EnvironmentKind,
        confirm_request: crate::models::ConfirmRequest,
    ) -> crate::api::Call<crate::models::EnvironmentView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/decommission")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_styled_path_param("kind", kind, "simple", false)
            .with_body_param(confirm_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Run a Release in an environment. The caller needs the container-app right
    /// on the harbor (create) or on the app itself (update). Production also needs
    /// the release live in Staging and a release review by someone of the technical
    /// team who wrote none of it. Returning is pinning an earlier release.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/pin`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422).
    pub fn pin(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        kind: EnvironmentKind,
        pin_request: crate::models::PinRequest,
    ) -> crate::api::Call<crate::models::EnvironmentView> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/environments/{kind}/pin")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_styled_path_param("kind", kind, "simple", false)
            .with_body_param(pin_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
