# this file is @generated
"""Ontology link types API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateLinkTypeRequest,
    LinkType,
    UpdateLinkTypeRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)

if t.TYPE_CHECKING:
    pass


class AsyncOntologyLinkTypes(ApiBaseAsync):
    """Ontology link types API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyLinkTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyLinkTypesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[LinkType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, list[LinkType])

    async def create(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        cardinality: str,
        display_name: str,
        source_object_type_id: UUID,
        target_object_type_id: UUID,
        description: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`POST /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateLinkTypeRequest(
                        api_name=api_name,
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_object_type_id=source_object_type_id,
                        source_property=source_property,
                        target_object_type_id=target_object_type_id,
                        target_property=target_property,
                    ),
                    CreateLinkTypeRequest,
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
        return decode_response(response, LinkType)

    async def retrieve(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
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
        return decode_response(response, LinkType)

    async def delete(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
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

    async def update(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        cardinality: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateLinkTypeRequest(
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_property=source_property,
                        target_property=target_property,
                    ),
                    UpdateLinkTypeRequest,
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
        return decode_response(response, LinkType)


class AsyncOntologyLinkTypesWithRawResponse:
    """The methods of :class:`AsyncOntologyLinkTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntologyLinkTypes) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class OntologyLinkTypes(ApiBaseSync):
    """Ontology link types API."""

    @property
    def with_raw_response(self) -> OntologyLinkTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyLinkTypesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[LinkType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, list[LinkType])

    def create(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        cardinality: str,
        display_name: str,
        source_object_type_id: UUID,
        target_object_type_id: UUID,
        description: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`POST /api/v1/orgs/{organization_id}/ontology/link-types`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/link-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateLinkTypeRequest(
                        api_name=api_name,
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_object_type_id=source_object_type_id,
                        source_property=source_property,
                        target_object_type_id=target_object_type_id,
                        target_property=target_property,
                    ),
                    CreateLinkTypeRequest,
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
        return decode_response(response, LinkType)

    def retrieve(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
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
        return decode_response(response, LinkType)

    def delete(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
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

    def update(
        self,
        organization_id: UUID,
        link_type_id: UUID,
        *,
        cardinality: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        source_property: str | None | Unset = UNSET,
        target_property: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LinkType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "link_type_id": encode_path_param(
                        "link_type_id", link_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateLinkTypeRequest(
                        cardinality=cardinality,
                        description=description,
                        display_name=display_name,
                        source_property=source_property,
                        target_property=target_property,
                    ),
                    UpdateLinkTypeRequest,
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
        return decode_response(response, LinkType)


class OntologyLinkTypesWithRawResponse:
    """The methods of :class:`OntologyLinkTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OntologyLinkTypes) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
