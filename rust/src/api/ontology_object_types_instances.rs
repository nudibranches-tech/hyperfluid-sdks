// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`OntologyObjectTypesInstances::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct OntologyObjectTypesInstancesListOptions {
    /// Page size (1–200, default 50)
    pub limit: Option<i64>,
    /// Rows to skip (default 0)
    pub offset: Option<i64>,
}

impl OntologyObjectTypesInstancesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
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
}

/// Query and header parameters of [`OntologyObjectTypesInstances::retrieve_link`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct OntologyObjectTypesInstancesRetrieveLinkOptions {
    /// Page size (1–200, default 50)
    pub limit: Option<i64>,
    /// Rows to skip (default 0)
    pub offset: Option<i64>,
}

impl OntologyObjectTypesInstancesRetrieveLinkOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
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
}

/// The ontology object types instances API, from
/// [`OntologyObjectTypes::instances`](crate::api::OntologyObjectTypes::instances).
#[derive(Clone)]
pub struct OntologyObjectTypesInstances {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OntologyObjectTypesInstances {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OntologyObjectTypesInstances")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OntologyObjectTypesInstances {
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
        object_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyObjectTypesInstancesListOptions>>,
    ) -> crate::api::Call<crate::models::InstancePage> {
        let OntologyObjectTypesInstancesListOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// A page of an object type's instances (real rows of its backing table).
    ///
    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`ObjectInstance`](crate::models::ObjectInstance) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyObjectTypesInstancesListOptions>>,
    ) -> crate::api::PageCall<crate::models::InstancePage, crate::models::ObjectInstance> {
        static WALK: crate::api::pagination::Walk<OntologyObjectTypesInstancesListOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let this = self.clone();
        let call = move |options: OntologyObjectTypesInstancesListOptions| {
            this.list_request(organization_id.clone(), object_type_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ONTOLOGY_OBJECT_TYPES_INSTANCES_LIST,
            call,
        )
    }

    /// One instance by its primary-key value.
    ///
    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        primary_key: &str,
    ) -> crate::api::Call<crate::models::ObjectInstance> {
        crate::request::Request::new(http::Method::GET, "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
            .with_path_param("primary_key", primary_key)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    fn retrieve_link_request(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        primary_key: &str,
        link_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyObjectTypesInstancesRetrieveLinkOptions>>,
    ) -> crate::api::Call<crate::models::InstancePage> {
        let OntologyObjectTypesInstancesRetrieveLinkOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("object_type_id", &object_type_id, "simple", false)
            .with_path_param("primary_key", primary_key)
            .with_styled_path_param("link_type_id", &link_type_id, "simple", false)
            .with_optional_query_param("limit", limit)
            .with_optional_query_param("offset", offset)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Instances reachable from one instance across a link type — the graph
    /// traversal (e.g. a patient's encounters). Resolves the link direction, reads
    /// the join value off the source instance, then queries the other side.
    ///
    /// `GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`ObjectInstance`](crate::models::ObjectInstance) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn retrieve_link(
        &self,
        organization_id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        primary_key: &str,
        link_type_id: uuid::Uuid,
        options: impl Into<Option<OntologyObjectTypesInstancesRetrieveLinkOptions>>,
    ) -> crate::api::PageCall<crate::models::InstancePage, crate::models::ObjectInstance> {
        static WALK: crate::api::pagination::Walk<OntologyObjectTypesInstancesRetrieveLinkOptions> =
            crate::api::pagination::Walk::Offset {
                get: |options| options.offset,
                set: |options, position| options.offset = Some(position),
            };
        let primary_key = primary_key.to_string();
        let this = self.clone();
        let call = move |options: OntologyObjectTypesInstancesRetrieveLinkOptions| {
            this.retrieve_link_request(
                organization_id.clone(),
                object_type_id.clone(),
                &primary_key,
                link_type_id.clone(),
                options,
            )
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ONTOLOGY_OBJECT_TYPES_INSTANCES_RETRIEVE_LINK,
            call,
        )
    }
}
