// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`VirtualMachineUsers::list_organization_virtual_machine_users`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct VirtualMachineUsersListOrganizationVirtualMachineUsersOptions {
    /// Zero-based page index. Absent or omitted defaults to the first page.
    pub page: Option<i64>,
    /// Page size, clamped to `[1, 200]`. Absent defaults to 50.
    pub limit: Option<i64>,
    /// Case-insensitive substring match on the username. Absent matches every
    /// username.
    pub search: Option<String>,
    /// Column to order by. Absent keeps the default, newest user first
    /// (`created_at` descending).
    pub sort: Option<VirtualMachineUserSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (`?tags=a&tags=b`). Absent, or only empty
    /// values: no tag filter.
    pub tags: Option<Vec<String>>,
}

impl VirtualMachineUsersListOrganizationVirtualMachineUsersOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
            sort: None,
            dir: None,
            tags: None,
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

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<VirtualMachineUserSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<VirtualMachineUserSort>) -> Self {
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

/// The virtual machine users API, from the client's
/// [`virtual_machine_users`](crate::api::Hyperfluid::virtual_machine_users).
#[derive(Clone)]
pub struct VirtualMachineUsers {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for VirtualMachineUsers {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("VirtualMachineUsers")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl VirtualMachineUsers {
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

    fn list_organization_virtual_machine_users_request(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
        options: impl Into<Option<VirtualMachineUsersListOrganizationVirtualMachineUsersOptions>>,
    ) -> crate::api::Call<crate::models::VirtualMachineUsersPage> {
        let VirtualMachineUsersListOrganizationVirtualMachineUsersOptions {
            page,
            limit,
            search,
            sort,
            dir,
            tags,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("vm_id", vm_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_optional_exploded_query_param("tags", tags)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`VirtualMachineUserResponse`](crate::models::VirtualMachineUserResponse) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_virtual_machine_users(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
        options: impl Into<Option<VirtualMachineUsersListOrganizationVirtualMachineUsersOptions>>,
    ) -> crate::api::PageCall<
        crate::models::VirtualMachineUsersPage,
        crate::models::VirtualMachineUserResponse,
    > {
        static WALK: crate::api::pagination::Walk<
            VirtualMachineUsersListOrganizationVirtualMachineUsersOptions,
        > = crate::api::pagination::Walk::Page {
            first: 0,
            get: |options| options.page,
            set: |options, position| options.page = Some(position),
        };
        let this = self.clone();
        let call = move |options: VirtualMachineUsersListOrganizationVirtualMachineUsersOptions| {
            this.list_organization_virtual_machine_users_request(
                organization_id.clone(),
                vm_id.clone(),
                options,
            )
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::VIRTUAL_MACHINE_USERS_LIST_ORGANIZATION_VIRTUAL_MACHINE_USERS,
            call,
        )
    }

    /// `POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
        create_virtual_machine_user_crd_request_body: crate::models::CreateVirtualMachineUserCrdRequestBody,
    ) -> crate::api::Call<crate::models::VirtualMachineUserResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("vm_id", vm_id, "simple", false)
        .with_body_param(create_virtual_machine_user_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_virtual_machine_users_tags(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::TagOptions> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("vm_id", vm_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_virtual_machine_user(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::VirtualMachineUserResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("vm_id", vm_id, "simple", false)
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_organization_virtual_machine_user(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
        user_id: uuid::Uuid,
        patch_virtual_machine_user_request_body: crate::models::PatchVirtualMachineUserRequestBody,
    ) -> crate::api::Call<crate::models::VirtualMachineUserResponse> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("vm_id", vm_id, "simple", false)
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_body_param(patch_virtual_machine_user_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 500).
    pub fn delete_organization_virtual_machine_user_crd(
        &self,
        organization_id: uuid::Uuid,
        vm_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("vm_id", vm_id, "simple", false)
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
