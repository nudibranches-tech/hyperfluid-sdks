# this file is @generated
"""Ontology object types instances API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    InstancePage,
    ObjectInstance,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncOntologyObjectTypesInstancesListPage,
    AsyncOntologyObjectTypesInstancesRetrieveLinkPage,
    OntologyObjectTypesInstancesListPage,
    OntologyObjectTypesInstancesRetrieveLinkPage,
)
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncOntologyObjectTypesInstances(ApiBaseAsync):
    """Ontology object types instances API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyObjectTypesInstancesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyObjectTypesInstancesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[ObjectInstance, AsyncOntologyObjectTypesInstancesListPage]:
        """A page of an object type's instances (real rows of its backing table).

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        async def fetch(page_param: int | None) -> InstancePage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return AsyncPaginator(
            lambda: AsyncOntologyObjectTypesInstancesListPage._first(
                fetch, offset, paging
            )
        )

    async def retrieve(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectInstance:
        """One instance by its primary-key value."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                    "primary_key": primary_key,
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ObjectInstance)

    def retrieve_link(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        link_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        ObjectInstance, AsyncOntologyObjectTypesInstancesRetrieveLinkPage
    ]:
        """Instances reachable from one instance across a link type — the graph
        traversal (e.g. a patient's encounters). Resolves the link direction, reads
        the join value off the source instance, then queries the other side.

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        async def fetch(page_param: int | None) -> InstancePage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                        "primary_key": primary_key,
                        "link_type_id": encode_path_param(
                            "link_type_id", link_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return AsyncPaginator(
            lambda: AsyncOntologyObjectTypesInstancesRetrieveLinkPage._first(
                fetch, offset, paging
            )
        )


class AsyncOntologyObjectTypesInstancesWithRawResponse:
    """The methods of :class:`AsyncOntologyObjectTypesInstances`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntologyObjectTypesInstances) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_link = async_to_raw_response_wrapper(resource.retrieve_link)


class OntologyObjectTypesInstances(ApiBaseSync):
    """Ontology object types instances API."""

    @property
    def with_raw_response(self) -> OntologyObjectTypesInstancesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyObjectTypesInstancesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OntologyObjectTypesInstancesListPage:
        """A page of an object type's instances (real rows of its backing table).

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        def fetch(page_param: int | None) -> InstancePage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return OntologyObjectTypesInstancesListPage._first(fetch, offset, paging)

    def retrieve(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectInstance:
        """One instance by its primary-key value."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                    "primary_key": primary_key,
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ObjectInstance)

    def retrieve_link(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        primary_key: str,
        link_type_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OntologyObjectTypesInstancesRetrieveLinkPage:
        """Instances reachable from one instance across a link type — the graph
        traversal (e.g. a patient's encounters). Resolves the link direction, reads
        the join value off the source instance, then queries the other side.

        :param limit: Page size (1–200, default 50)
        :param offset: Rows to skip (default 0)"""

        def fetch(page_param: int | None) -> InstancePage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/instances/{primary_key}/links/{link_type_id}",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "object_type_id": encode_path_param(
                            "object_type_id", object_type_id, "simple", False
                        ),
                        "primary_key": primary_key,
                        "link_type_id": encode_path_param(
                            "link_type_id", link_type_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
                        },
                    ),
                    error_types={
                        "default": _models.ApiErrorBody,
                    },
                    extra_headers=extra_headers,
                    extra_query=extra_query,
                    extra_body=extra_body,
                    timeout=timeout,
                    max_retries=max_retries,
                )
            )
            return decode_response(response, InstancePage)

        paging = OffsetPaging[InstancePage, ObjectInstance](
            items=lambda body: body.instances,
            has_more=lambda body: body.has_more,
        )
        return OntologyObjectTypesInstancesRetrieveLinkPage._first(
            fetch, offset, paging
        )


class OntologyObjectTypesInstancesWithRawResponse:
    """The methods of :class:`OntologyObjectTypesInstances`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OntologyObjectTypesInstances) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_link = to_raw_response_wrapper(resource.retrieve_link)
