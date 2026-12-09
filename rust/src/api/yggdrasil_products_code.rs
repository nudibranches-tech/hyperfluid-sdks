// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`YggdrasilProductsCode::retrieve_compare`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct YggdrasilProductsCodeRetrieveCompareOptions {
    /// The commit to compare from; absent, the first parent of `head`: the commit `head` alone.
    pub base: Option<String>,
    /// A commit or a branch.
    pub head: String,
}

impl YggdrasilProductsCodeRetrieveCompareOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(head: impl Into<String>) -> Self {
        Self {
            base: None,
            head: head.into(),
        }
    }

    /// Sets the `base` query parameter.
    #[must_use]
    pub fn base(mut self, base: impl Into<String>) -> Self {
        self.base = Some(base.into());
        self
    }

    /// Sets the `base` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_base(mut self, base: Option<String>) -> Self {
        self.base = base;
        self
    }
}

/// Query and header parameters of [`YggdrasilProductsCode::retrieve_diff`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct YggdrasilProductsCodeRetrieveDiffOptions {
    /// The commit the file is compared from; absent, the file is new at `head`.
    pub base: Option<String>,
    /// The `head` query parameter.
    pub head: String,
    /// From the repository root, inside the product's directory.
    pub path: String,
}

impl YggdrasilProductsCodeRetrieveDiffOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(head: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            base: None,
            head: head.into(),
            path: path.into(),
        }
    }

    /// Sets the `base` query parameter.
    #[must_use]
    pub fn base(mut self, base: impl Into<String>) -> Self {
        self.base = Some(base.into());
        self
    }

    /// Sets the `base` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_base(mut self, base: Option<String>) -> Self {
        self.base = base;
        self
    }
}

/// Query and header parameters of [`YggdrasilProductsCode::retrieve_file`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct YggdrasilProductsCodeRetrieveFileOptions {
    /// A branch or a commit; the product's `main` by default.
    pub r#ref: Option<String>,
    /// From the repository root, inside the product's directory.
    pub path: String,
}

impl YggdrasilProductsCodeRetrieveFileOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(path: impl Into<String>) -> Self {
        Self {
            r#ref: None,
            path: path.into(),
        }
    }

    /// Sets the `ref` query parameter.
    #[must_use]
    pub fn r#ref(mut self, r#ref: impl Into<String>) -> Self {
        self.r#ref = Some(r#ref.into());
        self
    }

    /// Sets the `ref` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_ref(mut self, r#ref: Option<String>) -> Self {
        self.r#ref = r#ref;
        self
    }
}

/// Query and header parameters of [`YggdrasilProductsCode::retrieve_tree`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct YggdrasilProductsCodeRetrieveTreeOptions {
    /// A branch or a commit; the product's `main` by default.
    pub r#ref: Option<String>,
}

impl YggdrasilProductsCodeRetrieveTreeOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { r#ref: None }
    }

    /// Sets the `ref` query parameter.
    #[must_use]
    pub fn r#ref(mut self, r#ref: impl Into<String>) -> Self {
        self.r#ref = Some(r#ref.into());
        self
    }

    /// Sets the `ref` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_ref(mut self, r#ref: Option<String>) -> Self {
        self.r#ref = r#ref;
        self
    }
}

/// The yggdrasil products code API, from
/// [`YggdrasilProducts::code`](crate::api::YggdrasilProducts::code).
#[derive(Clone)]
pub struct YggdrasilProductsCode {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for YggdrasilProductsCode {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("YggdrasilProductsCode")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl YggdrasilProductsCode {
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

    /// The commits of `head` that `base` lacks and the files they change in the product's directory;
    /// without `base`, one commit against its parent.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/compare`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn retrieve_compare(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: YggdrasilProductsCodeRetrieveCompareOptions,
    ) -> crate::api::Call<crate::models::CodeCompare> {
        let YggdrasilProductsCodeRetrieveCompareOptions { base, head } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/compare")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("base", base)
            .with_query_param("head", &head)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One file of the product from `base` to `head`, line by line, in hunks with their context.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/diff`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn retrieve_diff(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: YggdrasilProductsCodeRetrieveDiffOptions,
    ) -> crate::api::Call<crate::models::FileDiff> {
        let YggdrasilProductsCodeRetrieveDiffOptions { base, head, path } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/diff")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("base", base)
            .with_query_param("head", &head)
            .with_query_param("path", &path)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// One file of the product at a branch or a commit, with its text when it is text the console shows.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/file`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn retrieve_file(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: YggdrasilProductsCodeRetrieveFileOptions,
    ) -> crate::api::Call<crate::models::CodeFile> {
        let YggdrasilProductsCodeRetrieveFileOptions { r#ref, path } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/file")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("ref", r#ref)
            .with_query_param("path", &path)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The files of the product's directory at a branch or a commit, with their sizes.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/tree`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 502).
    pub fn retrieve_tree(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
        options: impl Into<Option<YggdrasilProductsCodeRetrieveTreeOptions>>,
    ) -> crate::api::Call<crate::models::CodeTree> {
        let YggdrasilProductsCodeRetrieveTreeOptions { r#ref } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/code/tree")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("product_id", product_id, "simple", false)
            .with_optional_query_param("ref", r#ref)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
