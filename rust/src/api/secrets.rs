// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Secrets::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct SecretsListOptions {
    /// The `name` query parameter.
    pub name: Option<String>,
    /// One tag to keep, the single-valued form of `tags`: a secret matches
    /// when it carries this tag or any of `tags`.
    pub tag: Option<String>,
    /// Folder to list (e.g. `my-app/staging`, trailing `/` optional): only the
    /// secrets directly in it; its sub-folders come back as `common_prefixes`.
    pub prefix: Option<String>,
    /// The `secret_type` query parameter.
    pub secret_type: Option<SecretType>,
    /// `user` keeps the secrets people created; `platform` keeps the
    /// credentials provisioned for platform services (databases, object storage,
    /// KV cache, mail). Omitted = both.
    pub origin: Option<SecretOrigin>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
    /// Column to order the secrets by. Absent keeps the default, by name.
    /// Folders (`common_prefixes`) are not sorted by it.
    pub sort: Option<SecretSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (`?tags=a&tags=b`). Absent, or only empty
    /// values: no tag filter.
    pub tags: Option<Vec<String>>,
}

impl SecretsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            name: None,
            tag: None,
            prefix: None,
            secret_type: None,
            origin: None,
            limit: None,
            offset: None,
            sort: None,
            dir: None,
            tags: None,
        }
    }

    /// Sets the `name` query parameter.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets the `name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_name(mut self, name: Option<String>) -> Self {
        self.name = name;
        self
    }

    /// Sets the `tag` query parameter.
    #[must_use]
    pub fn tag(mut self, tag: impl Into<String>) -> Self {
        self.tag = Some(tag.into());
        self
    }

    /// Sets the `tag` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tag(mut self, tag: Option<String>) -> Self {
        self.tag = tag;
        self
    }

    /// Sets the `prefix` query parameter.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets the `prefix` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_prefix(mut self, prefix: Option<String>) -> Self {
        self.prefix = prefix;
        self
    }

    /// Sets the `secret_type` query parameter.
    #[must_use]
    pub fn secret_type(mut self, secret_type: impl Into<SecretType>) -> Self {
        self.secret_type = Some(secret_type.into());
        self
    }

    /// Sets the `secret_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_secret_type(mut self, secret_type: Option<SecretType>) -> Self {
        self.secret_type = secret_type;
        self
    }

    /// Sets the `origin` query parameter.
    #[must_use]
    pub fn origin(mut self, origin: impl Into<SecretOrigin>) -> Self {
        self.origin = Some(origin.into());
        self
    }

    /// Sets the `origin` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_origin(mut self, origin: Option<SecretOrigin>) -> Self {
        self.origin = origin;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }

    /// Sets the `offset` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_offset(mut self, offset: Option<i64>) -> Self {
        self.offset = offset;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<SecretSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<SecretSort>) -> Self {
        self.sort = sort;
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
        self
    }

    /// Sets the `dir` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dir(mut self, dir: Option<SortDir>) -> Self {
        self.dir = dir;
        self
    }

    /// Sets the `tags` query parameter.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets the `tags` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tags(mut self, tags: Option<Vec<String>>) -> Self {
        self.tags = tags;
        self
    }
}

/// Query and header parameters of [`Secrets::count`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct SecretsCountOptions {
    /// The `name` query parameter.
    pub name: Option<String>,
    /// One tag to keep, the single-valued form of `tags`: a secret counts
    /// when it carries this tag or any of `tags`.
    pub tag: Option<String>,
    /// Folder to count (e.g. `my-app/staging`, trailing `/` optional): only the
    /// secrets directly in it, not those of its sub-folders.
    pub prefix: Option<String>,
    /// The `secret_type` query parameter.
    pub secret_type: Option<SecretType>,
    /// `user` counts the secrets people created; `platform` the credentials
    /// provisioned for platform services. Omitted = both. Same filters, same semantics
    /// as `list_secrets`'s `total`.
    pub origin: Option<SecretOrigin>,
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (`?tags=a&tags=b`). Absent, or only empty
    /// values: no tag filter.
    pub tags: Option<Vec<String>>,
}

impl SecretsCountOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            name: None,
            tag: None,
            prefix: None,
            secret_type: None,
            origin: None,
            tags: None,
        }
    }

    /// Sets the `name` query parameter.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets the `name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_name(mut self, name: Option<String>) -> Self {
        self.name = name;
        self
    }

    /// Sets the `tag` query parameter.
    #[must_use]
    pub fn tag(mut self, tag: impl Into<String>) -> Self {
        self.tag = Some(tag.into());
        self
    }

    /// Sets the `tag` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tag(mut self, tag: Option<String>) -> Self {
        self.tag = tag;
        self
    }

    /// Sets the `prefix` query parameter.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets the `prefix` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_prefix(mut self, prefix: Option<String>) -> Self {
        self.prefix = prefix;
        self
    }

    /// Sets the `secret_type` query parameter.
    #[must_use]
    pub fn secret_type(mut self, secret_type: impl Into<SecretType>) -> Self {
        self.secret_type = Some(secret_type.into());
        self
    }

    /// Sets the `secret_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_secret_type(mut self, secret_type: Option<SecretType>) -> Self {
        self.secret_type = secret_type;
        self
    }

    /// Sets the `origin` query parameter.
    #[must_use]
    pub fn origin(mut self, origin: impl Into<SecretOrigin>) -> Self {
        self.origin = Some(origin.into());
        self
    }

    /// Sets the `origin` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_origin(mut self, origin: Option<SecretOrigin>) -> Self {
        self.origin = origin;
        self
    }

    /// Sets the `tags` query parameter.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets the `tags` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tags(mut self, tags: Option<Vec<String>>) -> Self {
        self.tags = tags;
        self
    }
}

/// Query and header parameters of [`Secrets::delete_directory`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct SecretsDeleteDirectoryOptions {
    /// The hierarchical prefix whose secrets should be deleted. Must be
    /// non-empty and end with `/` (e.g. `my-app/staging/`). Deletion is
    /// recursive: every secret whose name starts with this prefix is removed.
    pub prefix: String,
}

impl SecretsDeleteDirectoryOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(prefix: impl Into<String>) -> Self {
        Self {
            prefix: prefix.into(),
        }
    }
}

/// Query and header parameters of [`Secrets::list_tags`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct SecretsListTagsOptions {
    /// Folder whose secrets' tags to read (e.g. `my-app/staging`, trailing `/`
    /// optional): only the secrets directly in it, as `list_secrets` lists
    /// them. Ignored for a caller without org-wide `secret:read`, whose
    /// listing is flat.
    pub prefix: Option<String>,
    /// The `secret_type` query parameter.
    pub secret_type: Option<SecretType>,
    /// `user`: the tags of the secrets people created; `platform`: of the
    /// credentials provisioned for platform services. Omitted = both.
    pub origin: Option<SecretOrigin>,
}

impl SecretsListTagsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            prefix: None,
            secret_type: None,
            origin: None,
        }
    }

    /// Sets the `prefix` query parameter.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets the `prefix` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_prefix(mut self, prefix: Option<String>) -> Self {
        self.prefix = prefix;
        self
    }

    /// Sets the `secret_type` query parameter.
    #[must_use]
    pub fn secret_type(mut self, secret_type: impl Into<SecretType>) -> Self {
        self.secret_type = Some(secret_type.into());
        self
    }

    /// Sets the `secret_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_secret_type(mut self, secret_type: Option<SecretType>) -> Self {
        self.secret_type = secret_type;
        self
    }

    /// Sets the `origin` query parameter.
    #[must_use]
    pub fn origin(mut self, origin: impl Into<SecretOrigin>) -> Self {
        self.origin = Some(origin.into());
        self
    }

    /// Sets the `origin` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_origin(mut self, origin: Option<SecretOrigin>) -> Self {
        self.origin = origin;
        self
    }
}

/// The secrets API, from the client's
/// [`secrets`](crate::api::Hyperfluid::secrets).
#[derive(Clone)]
pub struct Secrets {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Secrets {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Secrets")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Secrets {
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

    fn list_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<SecretsListOptions>>,
    ) -> crate::api::Call<crate::models::ListSecretsResponse> {
        let SecretsListOptions {
            name,
            tag,
            prefix,
            secret_type,
            origin,
            limit,
            offset,
            sort,
            dir,
            tags,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/secrets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("name", name)
        .with_optional_query_param("tag", tag)
        .with_optional_query_param("prefix", prefix)
        .with_optional_query_param("secret_type", secret_type)
        .with_optional_query_param("origin", origin)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_optional_exploded_query_param("tags", tags)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/secrets`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`SecretMetadataResponse`](crate::models::SecretMetadataResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<SecretsListOptions>>,
    ) -> crate::api::PageCall<
        crate::models::ListSecretsResponse,
        crate::models::SecretMetadataResponse,
    > {
        static WALK: crate::api::pagination::Walk<SecretsListOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call =
            move |options: SecretsListOptions| this.list_request(organization_id.clone(), options);
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::SECRETS_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{organization_id}/secrets`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_secret_request_body: crate::models::CreateSecretRequestBody,
    ) -> crate::api::Call<crate::models::SecretMetadataResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/secrets",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_secret_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/secrets/count`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn count(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<SecretsCountOptions>>,
    ) -> crate::api::Call<crate::models::CountSecretsResponse> {
        let SecretsCountOptions {
            name,
            tag,
            prefix,
            secret_type,
            origin,
            tags,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/secrets/count",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("name", name)
        .with_optional_query_param("tag", tag)
        .with_optional_query_param("prefix", prefix)
        .with_optional_query_param("secret_type", secret_type)
        .with_optional_query_param("origin", origin)
        .with_optional_exploded_query_param("tags", tags)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/secrets/directory`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn delete_directory(
        &self,
        organization_id: uuid::Uuid,
        options: SecretsDeleteDirectoryOptions,
    ) -> crate::api::Call<crate::models::DeleteDirectoryResponse> {
        let SecretsDeleteDirectoryOptions { prefix } = options;

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/secrets/directory",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("prefix", &prefix)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/secrets/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_tags(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<SecretsListTagsOptions>>,
    ) -> crate::api::Call<crate::models::TagOptions> {
        let SecretsListTagsOptions {
            prefix,
            secret_type,
            origin,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/secrets/tags",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("prefix", prefix)
        .with_optional_query_param("secret_type", secret_type)
        .with_optional_query_param("origin", origin)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/secrets/{secret_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        secret_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SecretMetadataResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/secrets/{secret_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("secret_id", secret_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/secrets/{secret_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        secret_id: uuid::Uuid,
        update_secret_request_body: crate::models::UpdateSecretRequestBody,
    ) -> crate::api::Call<crate::models::SecretMetadataResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/secrets/{secret_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("secret_id", secret_id, "simple", false)
        .with_body_param(update_secret_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/secrets/{secret_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        secret_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/secrets/{secret_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("secret_id", secret_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/secrets/{secret_id}/value`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_value(
        &self,
        organization_id: uuid::Uuid,
        secret_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::SecretValueResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/secrets/{secret_id}/value",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("secret_id", secret_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
