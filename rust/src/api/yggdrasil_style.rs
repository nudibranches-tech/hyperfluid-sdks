// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilStyle::export`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilStyleExportOptions {
    /// A published version; absent, the draft.
    pub version: Option<i32>,
}

impl YggdrasilStyleExportOptions {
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

/// Query and header parameters of [`YggdrasilStyle::delete_logo`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct YggdrasilStyleDeleteLogoOptions {
    /// The revision of the Style the caller saw.
    pub revision: i32,
}

impl YggdrasilStyleDeleteLogoOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(revision: impl Into<i32>) -> Self {
        Self {
            revision: revision.into(),
        }
    }
}

/// The yggdrasil style API, from
/// [`Yggdrasil::style`](crate::api::Yggdrasil::style).
#[derive(Clone)]
pub struct YggdrasilStyle {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilStyle {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilStyle")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilStyle {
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

    /// The versions API, with the options of this one.
    #[must_use]
    pub fn versions(&self) -> super::YggdrasilStyleVersions {
        super::YggdrasilStyleVersions::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The catalog's Style: the draft, the latest version, the contrast of the draft and what the
    /// caller may do (`can_edit_style`, `can_name_editors`).
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CatalogStyle> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Save the draft's values, as the caller saw it at `revision`. A save that changes nothing keeps
    /// the revision.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        save_style_draft: crate::models::SaveStyleDraft,
    ) -> crate::api::Call<crate::models::CatalogStyle> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(save_style_draft)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Name the team that edits the Style (or clear it), under the Style's revision. A catalog admin
    /// only.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/editors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422).
    pub fn update_editors(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        set_style_editors: crate::models::SetStyleEditors,
    ) -> crate::api::Call<crate::models::CatalogStyle> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/editors",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(set_style_editors)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The Style as a design tokens document (DTCG 2025.10): a published version, or the draft.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/export`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn export(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilStyleExportOptions>>,
    ) -> crate::api::Call<std::collections::HashMap<String, serde_json::Value>> {
        let YggdrasilStyleExportOptions { version } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/export",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("version", version)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Who did what to the Style, newest first, the last 100 changes.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_history(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::StyleHistoryEntry>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/history",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Merge a design tokens document into the draft. Aliases and unknown tokens are refused, each
    /// with its path.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/import`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 413, 422).
    pub fn import(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        import_style: crate::models::ImportStyle,
    ) -> crate::api::Call<crate::models::StyleImport> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/import",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(import_style)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Set the draft's logo: an SVG (32 KiB) or a PNG (64 KiB), checked by its content.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 413, 422).
    pub fn update_logo(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        set_style_logo: crate::models::SetStyleLogo,
    ) -> crate::api::Call<crate::models::CatalogStyle> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(set_style_logo)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Remove the draft's logo.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409).
    pub fn delete_logo(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: YggdrasilStyleDeleteLogoOptions,
    ) -> crate::api::Call<crate::models::CatalogStyle> {
        let YggdrasilStyleDeleteLogoOptions { revision } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/logo",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_query_param("revision", &revision)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Publish the draft as the next version. The contrast of every pair `components.css` paints is
    /// checked first.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/publish`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422).
    pub fn publish(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        publish_style: crate::models::PublishStyle,
    ) -> crate::api::Call<crate::models::StyleVersion> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/style/publish",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(publish_style)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
