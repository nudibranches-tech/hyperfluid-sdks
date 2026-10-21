// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`RegistryViewsProjectsImages::retrieve_scan`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct RegistryViewsProjectsImagesRetrieveScanOptions {
    /// Tag or digest to scan. A `sha256:…` value is used directly; anything else
    /// is treated as a tag and resolved to its manifest digest. Defaults to
    /// `latest`.
    pub reference: Option<String>,
}

impl RegistryViewsProjectsImagesRetrieveScanOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { reference: None }
    }

    /// Sets the `reference` query parameter.
    #[must_use]
    pub fn reference(mut self, reference: impl Into<String>) -> Self {
        self.reference = Some(reference.into());
        self
    }

    /// Sets the `reference` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_reference(mut self, reference: Option<String>) -> Self {
        self.reference = reference;
        self
    }
}

/// Query and header parameters of [`RegistryViewsProjectsImages::scan`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct RegistryViewsProjectsImagesScanOptions {
    /// Tag or digest to scan. A `sha256:…` value is used directly; anything else
    /// is treated as a tag and resolved to its manifest digest. Defaults to
    /// `latest`.
    pub reference: Option<String>,
}

impl RegistryViewsProjectsImagesScanOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { reference: None }
    }

    /// Sets the `reference` query parameter.
    #[must_use]
    pub fn reference(mut self, reference: impl Into<String>) -> Self {
        self.reference = Some(reference.into());
        self
    }

    /// Sets the `reference` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_reference(mut self, reference: Option<String>) -> Self {
        self.reference = reference;
        self
    }
}

/// The registry views projects images API, from
/// [`RegistryViewsProjects::images`](crate::api::RegistryViewsProjects::images).
#[derive(Clone)]
pub struct RegistryViewsProjectsImages {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RegistryViewsProjectsImages {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RegistryViewsProjectsImages")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RegistryViewsProjectsImages {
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

    /// Delete a whole image: resolve every tag's digest and delete each manifest.
    /// Editor role. Idempotent in spirit — an image with no tags is a no-op `204`.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
        image: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_path_param("image", image)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Delete a single manifest by digest. Every tag pointing at this digest is
    /// removed with it (registry v2 deletes by digest). Editor role.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/manifests/{digest}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_manifest(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
        image: &str,
        digest: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/manifests/{digest}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_path_param("image", image)
            .with_path_param("digest", digest)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Fetch the stored scan report for an image reference's digest. `404` when the
    /// caller has no org role or the digest has no recorded scan.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_scan(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
        image: &str,
        options: impl Into<Option<RegistryViewsProjectsImagesRetrieveScanOptions>>,
    ) -> crate::api::Call<crate::models::ImageScan> {
        let RegistryViewsProjectsImagesRetrieveScanOptions { reference } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_path_param("image", image)
            .with_optional_query_param("reference", reference)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Request a manual scan of an image reference. Records a `pending` row and
    /// creates a `RegistryScan` CR (operator → Trivy Job → report). Editor role.
    /// Idempotent: re-requesting the same digest resets the row to `pending` and the
    /// CR create is a no-op on the deterministic name.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn scan(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
        image: &str,
        options: impl Into<Option<RegistryViewsProjectsImagesScanOptions>>,
    ) -> crate::api::Call<crate::models::ImageScan> {
        let RegistryViewsProjectsImagesScanOptions { reference } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/scan")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_path_param("image", image)
            .with_optional_query_param("reference", reference)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List tags for `<harbor>/<project>/<image>`, with each tag's manifest digest and
    /// best-effort size, **gated on the caller's Hyperfluid org role**.
    ///
    /// Any org member (viewer / editor / owner) can read tags for any project in
    /// the harbor's registry. A caller with no org role gets `404` (indistinguishable
    /// from "no such project" — no existence leak). This mirrors how caas / dbaas /
    /// buckets are gated — a single org-level role, no per-project membership table.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_tags(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        project_id: uuid::Uuid,
        image: &str,
    ) -> crate::api::Call<crate::models::TagsResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}/images/{image}/tags")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_styled_path_param("project_id", &project_id, "simple", false)
            .with_path_param("image", image)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
