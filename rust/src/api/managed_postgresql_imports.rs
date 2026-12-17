// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ManagedPostgresqlImports::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportsListLogsOptions {
    /// Number of trailing lines to return per container (default 500, at most 5000).
    pub tail_lines: Option<i64>,
}

impl ManagedPostgresqlImportsListLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { tail_lines: None }
    }

    /// Sets the `tail_lines` query parameter.
    #[must_use]
    pub fn tail_lines(mut self, tail_lines: impl Into<i64>) -> Self {
        self.tail_lines = Some(tail_lines.into());
        self
    }

    /// Sets the `tail_lines` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tail_lines(mut self, tail_lines: Option<i64>) -> Self {
        self.tail_lines = tail_lines;
        self
    }
}

/// Query and header parameters of [`ManagedPostgresqlImports::list_organization_managed_postgresql_imports`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions {
    /// Zero-based page index.
    pub page: Option<i64>,
    /// Page size (max 50).
    pub limit: Option<i64>,
    /// Column to order by. Absent keeps the default, newest import first
    /// (`created_at` descending).
    pub sort: Option<ManagedPostgresqlImportSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
}

impl ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            sort: None,
            dir: None,
        }
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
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

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<ManagedPostgresqlImportSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<ManagedPostgresqlImportSort>) -> Self {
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
}

/// Query and header parameters of [`ManagedPostgresqlImports::upload`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportsUploadOptions {
    /// One of the instance's harbor's buckets, where the file is staged.
    pub bucket_name: String,
    /// Name of the file being uploaded. Sanitised server-side: the returned
    /// `file_name` is what the object key actually carries.
    pub file_name: String,
    /// Exact size of the body in bytes (at most 2 GiB). A body that turns out
    /// longer or shorter is refused and nothing is kept.
    pub size_bytes: i64,
}

impl ManagedPostgresqlImportsUploadOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        file_name: impl Into<String>,
        size_bytes: impl Into<i64>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            file_name: file_name.into(),
            size_bytes: size_bytes.into(),
        }
    }
}

/// The managed postgresql imports API, from the client's
/// [`managed_postgresql_imports`](crate::api::Hyperfluid::managed_postgresql_imports).
#[derive(Clone)]
pub struct ManagedPostgresqlImports {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgresqlImports {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgresqlImports")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgresqlImports {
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

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        import_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlImportResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("import_id", import_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        import_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlImportCrdResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("import_id", import_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        import_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("import_id", import_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        import_id: uuid::Uuid,
        options: impl Into<Option<ManagedPostgresqlImportsListLogsOptions>>,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlImportLogsResponse> {
        let ManagedPostgresqlImportsListLogsOptions { tail_lines } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("import_id", import_id, "simple", false)
        .with_optional_query_param("tail_lines", tail_lines)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_organization_managed_postgresql_imports_request(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        options: impl Into<
            Option<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions>,
        >,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlImportsPage> {
        let ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions {
            page,
            limit,
            sort,
            dir,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_optional_query_param("page", page)
            .with_optional_query_param("limit", limit)
            .with_optional_query_param("sort", sort)
            .with_optional_query_param("dir", dir)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`ManagedPostgresqlImportResponse`](crate::models::ManagedPostgresqlImportResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_managed_postgresql_imports(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        options: impl Into<
            Option<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions>,
        >,
    ) -> crate::api::PageCall<
        crate::models::ManagedPostgresqlImportsPage,
        crate::models::ManagedPostgresqlImportResponse,
    > {
        static WALK: crate::api::pagination::Walk<
            ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions,
        > = crate::api::pagination::Walk::Page {
            first: 0,
            get: |options| options.page,
            set: |options, position| options.page = Some(position),
        };
        let this = self.clone();
        let call = move |options: ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions| {
            this.list_organization_managed_postgresql_imports_request(
                organization_id.clone(), managed_postgresql_id.clone(),

                options,
            )
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::MANAGED_POSTGRESQL_IMPORTS_LIST_ORGANIZATION_MANAGED_POSTGRESQL_IMPORTS,
            call,
        )
    }

    /// `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn imports_abort_multipart_organization_managed_postgresql(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        abort_managed_postgresql_import_upload_request_body: crate::models::AbortManagedPostgresqlImportUploadRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_body_param(abort_managed_postgresql_import_upload_request_body)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn complete_upload(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        complete_managed_postgresql_import_upload_request_body: crate::models::CompleteManagedPostgresqlImportUploadRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_body_param(complete_managed_postgresql_import_upload_request_body)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        create_managed_postgresql_import_crd_request_body: crate::models::CreateManagedPostgresqlImportCrdRequestBody,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlImportResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_body_param(create_managed_postgresql_import_crd_request_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn imports_prepare_upload_organization_managed_postgresql(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        prepare_managed_postgresql_import_upload_request_body: crate::models::PrepareManagedPostgresqlImportUploadRequestBody,
    ) -> crate::api::Call<crate::models::PrepareManagedPostgresqlImportUploadResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_body_param(prepare_managed_postgresql_import_upload_request_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn upload(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        body: crate::api::Upload,
        options: ManagedPostgresqlImportsUploadOptions,
    ) -> crate::api::Call<crate::models::UploadManagedPostgresqlImportResponse> {
        let ManagedPostgresqlImportsUploadOptions {
            bucket_name,
            file_name,
            size_bytes,
        } = options;

        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_query_param("bucket_name", &bucket_name)
            .with_query_param("file_name", &file_name)
            .with_query_param("size_bytes", &size_bytes)
            .with_upload_body(Some(body), "application/octet-stream")
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
