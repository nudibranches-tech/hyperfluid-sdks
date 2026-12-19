// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Authorization::list_organization_access`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AuthorizationListOrganizationAccessOptions {
    /// The resource's path in the org tree (e.g. a harbor slug `team-a`).
    pub scope_path: String,
    /// When `true`, also return the bindings that reach this resource through
    /// inheritance (org-wide, ancestor folders, covering wildcards), each flagged
    /// `inherited` — the GCP/Azure "inherited from a parent" rows. Defaults to
    /// `false`, returning only the bindings attached to exactly this path.
    pub include_inherited: Option<bool>,
    /// When `true`, also return the bindings attached beneath this path
    /// (`scope_path/...`, wildcard patterns included). Defaults to `false`.
    pub include_descendants: Option<bool>,
}

impl AuthorizationListOrganizationAccessOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(scope_path: impl Into<String>) -> Self {
        Self {
            scope_path: scope_path.into(),
            include_inherited: None,
            include_descendants: None,
        }
    }

    /// Sets the `include_inherited` query parameter.
    #[must_use]
    pub fn include_inherited(mut self, include_inherited: impl Into<bool>) -> Self {
        self.include_inherited = Some(include_inherited.into());
        self
    }

    /// Sets the `include_inherited` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include_inherited(mut self, include_inherited: Option<bool>) -> Self {
        self.include_inherited = include_inherited;
        self
    }

    /// Sets the `include_descendants` query parameter.
    #[must_use]
    pub fn include_descendants(mut self, include_descendants: impl Into<bool>) -> Self {
        self.include_descendants = Some(include_descendants.into());
        self
    }

    /// Sets the `include_descendants` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include_descendants(mut self, include_descendants: Option<bool>) -> Self {
        self.include_descendants = include_descendants;
        self
    }
}

/// Query and header parameters of [`Authorization::update_organization_group_role`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationUpdateOrganizationGroupRoleOptions {
    /// The `scope_path` query parameter.
    pub scope_path: Option<String>,
    /// The `resource_uuid` query parameter.
    pub resource_uuid: Option<uuid::Uuid>,
    /// Resource family of the bound resource (e.g. `secret`). Filters the role
    /// bundle to that family so a scoped role grant applies only its same-family
    /// permissions. Only valid with an exact `scope_path`.
    pub resource_type: Option<String>,
}

impl AuthorizationUpdateOrganizationGroupRoleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scope_path: None,
            resource_uuid: None,
            resource_type: None,
        }
    }

    /// Sets the `scope_path` query parameter.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }

    /// Sets the `scope_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope_path(mut self, scope_path: Option<String>) -> Self {
        self.scope_path = scope_path;
        self
    }

    /// Sets the `resource_uuid` query parameter.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets the `resource_uuid` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_uuid(mut self, resource_uuid: Option<uuid::Uuid>) -> Self {
        self.resource_uuid = resource_uuid;
        self
    }

    /// Sets the `resource_type` query parameter.
    #[must_use]
    pub fn resource_type(mut self, resource_type: impl Into<String>) -> Self {
        self.resource_type = Some(resource_type.into());
        self
    }

    /// Sets the `resource_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_type(mut self, resource_type: Option<String>) -> Self {
        self.resource_type = resource_type;
        self
    }
}

/// Query and header parameters of [`Authorization::delete_organization_group_role`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationDeleteOrganizationGroupRoleOptions {
    /// The `scope_path` query parameter.
    pub scope_path: Option<String>,
    /// The `resource_uuid` query parameter.
    pub resource_uuid: Option<uuid::Uuid>,
    /// Resource family of the bound resource (e.g. `secret`). Filters the role
    /// bundle to that family so a scoped role grant applies only its same-family
    /// permissions. Only valid with an exact `scope_path`.
    pub resource_type: Option<String>,
}

impl AuthorizationDeleteOrganizationGroupRoleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scope_path: None,
            resource_uuid: None,
            resource_type: None,
        }
    }

    /// Sets the `scope_path` query parameter.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }

    /// Sets the `scope_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope_path(mut self, scope_path: Option<String>) -> Self {
        self.scope_path = scope_path;
        self
    }

    /// Sets the `resource_uuid` query parameter.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets the `resource_uuid` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_uuid(mut self, resource_uuid: Option<uuid::Uuid>) -> Self {
        self.resource_uuid = resource_uuid;
        self
    }

    /// Sets the `resource_type` query parameter.
    #[must_use]
    pub fn resource_type(mut self, resource_type: impl Into<String>) -> Self {
        self.resource_type = Some(resource_type.into());
        self
    }

    /// Sets the `resource_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_type(mut self, resource_type: Option<String>) -> Self {
        self.resource_type = resource_type;
        self
    }
}

/// Query and header parameters of [`Authorization::preview_role_change`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationPreviewRoleChangeOptions {
    /// Permission ids the edit adds, separated by commas.
    pub add: Option<String>,
    /// Permission ids the edit removes, separated by commas.
    pub remove: Option<String>,
}

impl AuthorizationPreviewRoleChangeOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            add: None,
            remove: None,
        }
    }

    /// Sets the `add` query parameter.
    #[must_use]
    #[allow(clippy::should_implement_trait)]
    pub fn add(mut self, add: impl Into<String>) -> Self {
        self.add = Some(add.into());
        self
    }

    /// Sets the `add` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_add(mut self, add: Option<String>) -> Self {
        self.add = add;
        self
    }

    /// Sets the `remove` query parameter.
    #[must_use]
    pub fn remove(mut self, remove: impl Into<String>) -> Self {
        self.remove = Some(remove.into());
        self
    }

    /// Sets the `remove` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_remove(mut self, remove: Option<String>) -> Self {
        self.remove = remove;
        self
    }
}

/// Query and header parameters of [`Authorization::update_organization_service_account_role`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationUpdateOrganizationServiceAccountRoleOptions {
    /// The `scope_path` query parameter.
    pub scope_path: Option<String>,
    /// The `resource_uuid` query parameter.
    pub resource_uuid: Option<uuid::Uuid>,
    /// Resource family of the bound resource (e.g. `secret`). Filters the role
    /// bundle to that family so a scoped role grant applies only its same-family
    /// permissions. Only valid with an exact `scope_path`.
    pub resource_type: Option<String>,
}

impl AuthorizationUpdateOrganizationServiceAccountRoleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scope_path: None,
            resource_uuid: None,
            resource_type: None,
        }
    }

    /// Sets the `scope_path` query parameter.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }

    /// Sets the `scope_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope_path(mut self, scope_path: Option<String>) -> Self {
        self.scope_path = scope_path;
        self
    }

    /// Sets the `resource_uuid` query parameter.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets the `resource_uuid` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_uuid(mut self, resource_uuid: Option<uuid::Uuid>) -> Self {
        self.resource_uuid = resource_uuid;
        self
    }

    /// Sets the `resource_type` query parameter.
    #[must_use]
    pub fn resource_type(mut self, resource_type: impl Into<String>) -> Self {
        self.resource_type = Some(resource_type.into());
        self
    }

    /// Sets the `resource_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_type(mut self, resource_type: Option<String>) -> Self {
        self.resource_type = resource_type;
        self
    }
}

/// Query and header parameters of [`Authorization::delete_organization_service_account_role`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationDeleteOrganizationServiceAccountRoleOptions {
    /// The `scope_path` query parameter.
    pub scope_path: Option<String>,
    /// The `resource_uuid` query parameter.
    pub resource_uuid: Option<uuid::Uuid>,
    /// Resource family of the bound resource (e.g. `secret`). Filters the role
    /// bundle to that family so a scoped role grant applies only its same-family
    /// permissions. Only valid with an exact `scope_path`.
    pub resource_type: Option<String>,
}

impl AuthorizationDeleteOrganizationServiceAccountRoleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scope_path: None,
            resource_uuid: None,
            resource_type: None,
        }
    }

    /// Sets the `scope_path` query parameter.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }

    /// Sets the `scope_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope_path(mut self, scope_path: Option<String>) -> Self {
        self.scope_path = scope_path;
        self
    }

    /// Sets the `resource_uuid` query parameter.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets the `resource_uuid` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_uuid(mut self, resource_uuid: Option<uuid::Uuid>) -> Self {
        self.resource_uuid = resource_uuid;
        self
    }

    /// Sets the `resource_type` query parameter.
    #[must_use]
    pub fn resource_type(mut self, resource_type: impl Into<String>) -> Self {
        self.resource_type = Some(resource_type.into());
        self
    }

    /// Sets the `resource_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_type(mut self, resource_type: Option<String>) -> Self {
        self.resource_type = resource_type;
        self
    }
}

/// Query and header parameters of [`Authorization::update_organization_user_role`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationUpdateOrganizationUserRoleOptions {
    /// The `scope_path` query parameter.
    pub scope_path: Option<String>,
    /// The `resource_uuid` query parameter.
    pub resource_uuid: Option<uuid::Uuid>,
    /// Resource family of the bound resource (e.g. `secret`). Filters the role
    /// bundle to that family so a scoped role grant ("Editor on this secret")
    /// applies only its same-family permissions. Only valid with an exact
    /// `scope_path`.
    pub resource_type: Option<String>,
}

impl AuthorizationUpdateOrganizationUserRoleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scope_path: None,
            resource_uuid: None,
            resource_type: None,
        }
    }

    /// Sets the `scope_path` query parameter.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }

    /// Sets the `scope_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope_path(mut self, scope_path: Option<String>) -> Self {
        self.scope_path = scope_path;
        self
    }

    /// Sets the `resource_uuid` query parameter.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(resource_uuid.into());
        self
    }

    /// Sets the `resource_uuid` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_uuid(mut self, resource_uuid: Option<uuid::Uuid>) -> Self {
        self.resource_uuid = resource_uuid;
        self
    }

    /// Sets the `resource_type` query parameter.
    #[must_use]
    pub fn resource_type(mut self, resource_type: impl Into<String>) -> Self {
        self.resource_type = Some(resource_type.into());
        self
    }

    /// Sets the `resource_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_resource_type(mut self, resource_type: Option<String>) -> Self {
        self.resource_type = resource_type;
        self
    }
}

/// Query and header parameters of [`Authorization::delete_organization_user_role`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AuthorizationDeleteOrganizationUserRoleOptions {
    /// The `scope_path` query parameter.
    pub scope_path: Option<String>,
}

impl AuthorizationDeleteOrganizationUserRoleOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { scope_path: None }
    }

    /// Sets the `scope_path` query parameter.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(scope_path.into());
        self
    }

    /// Sets the `scope_path` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_scope_path(mut self, scope_path: Option<String>) -> Self {
        self.scope_path = scope_path;
        self
    }
}

/// Query and header parameters of [`Authorization::list_roles`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct AuthorizationListRolesOptions {
    /// Case-insensitive substring filter on the role name.
    pub name: Option<String>,
    /// The `organization_id` query parameter.
    pub organization_id: uuid::Uuid,
}

impl AuthorizationListRolesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(organization_id: impl Into<uuid::Uuid>) -> Self {
        Self {
            name: None,
            organization_id: organization_id.into(),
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
}

/// The authorization API, from the client's
/// [`authorization`](crate::api::Hyperfluid::authorization).
#[derive(Clone)]
pub struct Authorization {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Authorization {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Authorization")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Authorization {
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

    /// `GET /api/v1/organizations/{organization_id}/access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_access(
        &self,
        organization_id: uuid::Uuid,
        options: AuthorizationListOrganizationAccessOptions,
    ) -> crate::api::Call<Vec<crate::models::AccessBinding>> {
        let AuthorizationListOrganizationAccessOptions {
            scope_path,
            include_inherited,
            include_descendants,
        } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/access",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_query_param("scope_path", &scope_path)
        .with_optional_query_param("include_inherited", include_inherited)
        .with_optional_query_param("include_descendants", include_descendants)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/access/check`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn check_access(
        &self,
        organization_id: uuid::Uuid,
        access_check_request_body: crate::models::AccessCheckRequestBody,
    ) -> crate::api::Call<Vec<crate::models::AccessCheckResult>> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/access/check",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(access_check_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/grants/{grant_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_grant(
        &self,
        organization_id: uuid::Uuid,
        grant_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/grants/{grant_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("grant_id", grant_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/groups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_groups(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Group>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/groups",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/groups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn create_organization_group(
        &self,
        organization_id: uuid::Uuid,
        create_group_request_body: crate::models::CreateGroupRequestBody,
    ) -> crate::api::Call<crate::models::Group> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/groups",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_group_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/groups/{group_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_group(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::Group> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/groups/{group_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/groups/{group_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_organization_group(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
        update_group_request_body: crate::models::UpdateGroupRequestBody,
    ) -> crate::api::Call<crate::models::Group> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/groups/{group_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_body_param(update_group_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/groups/{group_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_group(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/groups/{group_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/groups/{group_id}/grants`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_group_grants(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Grant>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/groups/{group_id}/grants",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/groups/{group_id}/grants`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_organization_group_grant(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
        create_grant_request_body: crate::models::CreateGrantRequestBody,
    ) -> crate::api::Call<crate::models::Grant> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/groups/{group_id}/grants",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_body_param(create_grant_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/groups/{group_id}/members`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_organization_group_members(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::GroupMember>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/groups/{group_id}/members",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/groups/{group_id}/members`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn create_organization_group_member(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
        add_group_member_request_body: crate::models::AddGroupMemberRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/groups/{group_id}/members",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_body_param(add_group_member_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn delete_organization_group_member(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
        principal_type: &str,
        principal_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/groups/{group_id}/members/{principal_type}/{principal_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("group_id", group_id, "simple", false)
            .with_path_param("principal_type", principal_type)
            .with_styled_path_param("principal_id", principal_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_organization_group_role(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
        role_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationUpdateOrganizationGroupRoleOptions>>,
    ) -> crate::api::Call<()> {
        let AuthorizationUpdateOrganizationGroupRoleOptions {
            scope_path,
            resource_uuid,
            resource_type,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_optional_query_param("scope_path", scope_path)
        .with_optional_query_param("resource_uuid", resource_uuid)
        .with_optional_query_param("resource_type", resource_type)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_group_role(
        &self,
        organization_id: uuid::Uuid,
        group_id: uuid::Uuid,
        role_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationDeleteOrganizationGroupRoleOptions>>,
    ) -> crate::api::Call<()> {
        let AuthorizationDeleteOrganizationGroupRoleOptions {
            scope_path,
            resource_uuid,
            resource_type,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/groups/{group_id}/roles/{role_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("group_id", group_id, "simple", false)
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_optional_query_param("scope_path", scope_path)
        .with_optional_query_param("resource_uuid", resource_uuid)
        .with_optional_query_param("resource_type", resource_type)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/organization-policies`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_organization_policies(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::OrganizationPolicy>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/organization-policies",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/organization-policies`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn create_organization_organization_policy(
        &self,
        organization_id: uuid::Uuid,
        create_organization_policy_request_body: crate::models::CreateOrganizationPolicyRequestBody,
    ) -> crate::api::Call<crate::models::OrganizationPolicy> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/organization-policies",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_organization_policy_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/organization-policies/{policy_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_organization_policy(
        &self,
        organization_id: uuid::Uuid,
        policy_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/organization-policies/{policy_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("policy_id", policy_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list_organization_principal_groups(
        &self,
        organization_id: uuid::Uuid,
        principal_type: &str,
        principal_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Group>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/groups")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_path_param("principal_type", principal_type)
            .with_styled_path_param("principal_id", principal_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403).
    pub fn list_organization_principal_resolved_access(
        &self,
        organization_id: uuid::Uuid,
        principal_type: &str,
        principal_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ResolvedGrant>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/principals/{principal_type}/{principal_id}/resolved-access")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_path_param("principal_type", principal_type)
            .with_styled_path_param("principal_id", principal_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/roles/{role_id}/change-preview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn preview_role_change(
        &self,
        organization_id: uuid::Uuid,
        role_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationPreviewRoleChangeOptions>>,
    ) -> crate::api::Call<crate::models::RoleChangePreview> {
        let AuthorizationPreviewRoleChangeOptions { add, remove } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/roles/{role_id}/change-preview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_optional_query_param("add", add)
        .with_optional_query_param("remove", remove)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_service_account_grants(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Grant>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("service_account_id", service_account_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422, 500).
    pub fn create_organization_service_account_grant(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        create_grant_request_body: crate::models::CreateGrantRequestBody,
    ) -> crate::api::Call<crate::models::Grant> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/grants",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("service_account_id", service_account_id, "simple", false)
        .with_body_param(create_grant_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_organization_service_account_role(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        role_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationUpdateOrganizationServiceAccountRoleOptions>>,
    ) -> crate::api::Call<()> {
        let AuthorizationUpdateOrganizationServiceAccountRoleOptions {
            scope_path,
            resource_uuid,
            resource_type,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("service_account_id", service_account_id, "simple", false)
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_optional_query_param("scope_path", scope_path)
            .with_optional_query_param("resource_uuid", resource_uuid)
            .with_optional_query_param("resource_type", resource_type)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_service_account_role(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        role_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationDeleteOrganizationServiceAccountRoleOptions>>,
    ) -> crate::api::Call<()> {
        let AuthorizationDeleteOrganizationServiceAccountRoleOptions {
            scope_path,
            resource_uuid,
            resource_type,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/roles/{role_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("service_account_id", service_account_id, "simple", false)
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_optional_query_param("scope_path", scope_path)
            .with_optional_query_param("resource_uuid", resource_uuid)
            .with_optional_query_param("resource_type", resource_type)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/users/{user_id}/grants`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_user_grants(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Grant>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/users/{user_id}/grants",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/users/{user_id}/grants`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 422, 500).
    pub fn create_organization_user_grant(
        &self,
        organization_id: uuid::Uuid,
        user_id: uuid::Uuid,
        create_grant_request_body: crate::models::CreateGrantRequestBody,
    ) -> crate::api::Call<crate::models::Grant> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/users/{user_id}/grants",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_body_param(create_grant_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/users/{user_id}/role-bindings`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_user_role_bindings(
        &self,
        user_id: uuid::Uuid,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::MemberRoleBinding>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/users/{user_id}/role-bindings",
        )
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/users/{user_id}/roles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_organization_user_roles(
        &self,
        user_id: uuid::Uuid,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::Role>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/users/{user_id}/roles",
        )
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_organization_user_role(
        &self,
        user_id: uuid::Uuid,
        role_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationUpdateOrganizationUserRoleOptions>>,
    ) -> crate::api::Call<()> {
        let AuthorizationUpdateOrganizationUserRoleOptions {
            scope_path,
            resource_uuid,
            resource_type,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}",
        )
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("scope_path", scope_path)
        .with_optional_query_param("resource_uuid", resource_uuid)
        .with_optional_query_param("resource_type", resource_type)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_organization_user_role(
        &self,
        user_id: uuid::Uuid,
        role_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AuthorizationDeleteOrganizationUserRoleOptions>>,
    ) -> crate::api::Call<()> {
        let AuthorizationDeleteOrganizationUserRoleOptions { scope_path } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/users/{user_id}/roles/{role_id}",
        )
        .with_styled_path_param("user_id", user_id, "simple", false)
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("scope_path", scope_path)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/permissions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_permissions(&self) -> crate::api::Call<Vec<crate::models::PermissionCatalogEntry>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/permissions")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/resource-families`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_resource_families(&self) -> crate::api::Call<Vec<crate::models::ResourceFamily>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/resource-families")
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/roles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_roles(
        &self,
        options: AuthorizationListRolesOptions,
    ) -> crate::api::Call<crate::models::ListRolesResponseData> {
        let AuthorizationListRolesOptions {
            name,
            organization_id,
        } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/roles")
            .with_optional_query_param("name", name)
            .with_query_param("organization_id", &organization_id)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/roles`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 422, 500).
    pub fn create_role(
        &self,
        create_role_request_body: crate::models::CreateRoleRequestBody,
    ) -> crate::api::Call<crate::models::Role> {
        crate::request::Request::new(http::Method::POST, "/api/v1/roles")
            .with_body_param(create_role_request_body)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_role(&self, role_id: uuid::Uuid) -> crate::api::Call<crate::models::Role> {
        crate::request::Request::new(http::Method::GET, "/api/v1/roles/{role_id}")
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PUT /api/v1/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 422, 500).
    pub fn update_role(
        &self,
        role_id: uuid::Uuid,
        update_role_request_body: crate::models::UpdateRoleRequestBody,
    ) -> crate::api::Call<crate::models::Role> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/roles/{role_id}")
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_body_param(update_role_request_body)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/v1/roles/{role_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_role(&self, role_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/roles/{role_id}")
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// `GET /api/v1/roles/{role_id}/permissions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_role_permissions(
        &self,
        role_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::PermissionCatalogEntry>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/roles/{role_id}/permissions")
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PUT /api/v1/roles/{role_id}/permissions`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn update_role_permissions(
        &self,
        role_id: uuid::Uuid,
        set_role_permissions_request_body: crate::models::SetRolePermissionsRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/roles/{role_id}/permissions")
            .with_styled_path_param("role_id", role_id, "simple", false)
            .with_body_param(set_role_permissions_request_body)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// `POST /api/v1/roles/{role_id}/permissions/{permission_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn update_role_permission(
        &self,
        role_id: uuid::Uuid,
        permission_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/roles/{role_id}/permissions/{permission_id}",
        )
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_styled_path_param("permission_id", permission_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/roles/{role_id}/permissions/{permission_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete_role_permission(
        &self,
        role_id: uuid::Uuid,
        permission_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/roles/{role_id}/permissions/{permission_id}",
        )
        .with_styled_path_param("role_id", role_id, "simple", false)
        .with_styled_path_param("permission_id", permission_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
