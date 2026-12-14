// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ManagedPostgresqlBackups::list_organization_managed_postgresql_backups`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions {
    /// Zero-based page index.
    pub page: Option<i64>,
    /// Page size (max 50).
    pub limit: Option<i64>,
    /// Column to order by. Absent keeps the default, newest backup first
    /// (`created_at` descending).
    pub sort: Option<ManagedPostgresqlBackupSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
}

impl ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions {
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
    pub fn sort(mut self, sort: impl Into<ManagedPostgresqlBackupSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<ManagedPostgresqlBackupSort>) -> Self {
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

/// The managed postgresql backups API, from the client's
/// [`managed_postgresql_backups`](crate::api::Hyperfluid::managed_postgresql_backups).
#[derive(Clone)]
pub struct ManagedPostgresqlBackups {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgresqlBackups {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgresqlBackups")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgresqlBackups {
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

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        backup_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlBackupResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("backup_id", backup_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        backup_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlBackupCrdResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("backup_id", backup_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        backup_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("backup_id", backup_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    fn list_organization_managed_postgresql_backups_request(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        options: impl Into<
            Option<ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions>,
        >,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlBackupsPage> {
        let ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions {
            page,
            limit,
            sort,
            dir,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_optional_query_param("page", page)
            .with_optional_query_param("limit", limit)
            .with_optional_query_param("sort", sort)
            .with_optional_query_param("dir", dir)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`ManagedPostgresqlBackupResponse`](crate::models::ManagedPostgresqlBackupResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_organization_managed_postgresql_backups(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        options: impl Into<
            Option<ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions>,
        >,
    ) -> crate::api::PageCall<
        crate::models::ManagedPostgresqlBackupsPage,
        crate::models::ManagedPostgresqlBackupResponse,
    > {
        static WALK: crate::api::pagination::Walk<
            ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions,
        > = crate::api::pagination::Walk::Page {
            first: 0,
            get: |options| options.page,
            set: |options, position| options.page = Some(position),
        };
        let this = self.clone();
        let call = move |options: ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions| {
            this.list_organization_managed_postgresql_backups_request(
                organization_id.clone(), managed_postgresql_id.clone(),

                options,
            )
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::MANAGED_POSTGRESQL_BACKUPS_LIST_ORGANIZATION_MANAGED_POSTGRESQL_BACKUPS,
            call,
        )
    }

    /// `POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        create_managed_postgresql_backup_crd_request_body: crate::models::CreateManagedPostgresqlBackupCrdRequestBody,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlBackupResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("managed_postgresql_id", managed_postgresql_id, "simple", false)
            .with_body_param(create_managed_postgresql_backup_crd_request_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
