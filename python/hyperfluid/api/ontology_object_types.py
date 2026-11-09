# this file is @generated
"""Ontology object types API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateObjectTypeRequest,
    CreatePropertyDefinitionRequest,
    ObjectType,
    ObjectTypeWithProperties,
    PropertyDefinition,
    UpdateObjectTypeRequest,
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
from .ontology_object_types_instances import (
    AsyncOntologyObjectTypesInstances,
    AsyncOntologyObjectTypesInstancesWithRawResponse,
    OntologyObjectTypesInstances,
    OntologyObjectTypesInstancesWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncOntologyObjectTypes(ApiBaseAsync):
    """Ontology object types API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyObjectTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyObjectTypesWithRawResponse(self)

    @functools.cached_property
    def instances(self) -> AsyncOntologyObjectTypesInstances:
        """The instances API."""
        return AsyncOntologyObjectTypesInstances(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ObjectType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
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
        return decode_response(response, list[ObjectType])

    async def create(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateObjectTypeRequest(
                        api_name=api_name,
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    CreateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    async def retrieve(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectTypeWithProperties:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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
        return decode_response(response, ObjectTypeWithProperties)

    async def delete(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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
        object_type_id: UUID,
        *,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateObjectTypeRequest(
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    UpdateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    async def create_property(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        api_name: str,
        data_type: str,
        display_name: str,
        description: str | None | Unset = UNSET,
        is_primary_key: bool | None = None,
        is_title: bool | None = None,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreatePropertyDefinitionRequest(
                        api_name=api_name,
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    CreatePropertyDefinitionRequest,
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
        return decode_response(response, PropertyDefinition)


class AsyncOntologyObjectTypesWithRawResponse:
    """The methods of :class:`AsyncOntologyObjectTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntologyObjectTypes) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.create_property = async_to_raw_response_wrapper(resource.create_property)

    @property
    def instances(self) -> AsyncOntologyObjectTypesInstancesWithRawResponse:
        """The instances API."""
        return AsyncOntologyObjectTypesInstancesWithRawResponse(
            self._resource.instances
        )


class OntologyObjectTypes(ApiBaseSync):
    """Ontology object types API."""

    @property
    def with_raw_response(self) -> OntologyObjectTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyObjectTypesWithRawResponse(self)

    @functools.cached_property
    def instances(self) -> OntologyObjectTypesInstances:
        """The instances API."""
        return OntologyObjectTypesInstances(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ObjectType]:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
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
        return decode_response(response, list[ObjectType])

    def create(
        self,
        organization_id: UUID,
        *,
        api_name: str,
        display_name: str,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateObjectTypeRequest(
                        api_name=api_name,
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    CreateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    def retrieve(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectTypeWithProperties:
        """`GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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
        return decode_response(response, ObjectTypeWithProperties)

    def delete(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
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
        object_type_id: UUID,
        *,
        backing_catalog: str | None | Unset = UNSET,
        backing_schema: str | None | Unset = UNSET,
        backing_table: str | None | Unset = UNSET,
        color: str | None | Unset = UNSET,
        data_dock_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        plural_display_name: str | None | Unset = UNSET,
        primary_key_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObjectType:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateObjectTypeRequest(
                        backing_catalog=backing_catalog,
                        backing_schema=backing_schema,
                        backing_table=backing_table,
                        color=color,
                        data_dock_id=data_dock_id,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        plural_display_name=plural_display_name,
                        primary_key_column=primary_key_column,
                    ),
                    UpdateObjectTypeRequest,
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
        return decode_response(response, ObjectType)

    def create_property(
        self,
        organization_id: UUID,
        object_type_id: UUID,
        *,
        api_name: str,
        data_type: str,
        display_name: str,
        description: str | None | Unset = UNSET,
        is_primary_key: bool | None = None,
        is_title: bool | None = None,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "object_type_id": encode_path_param(
                        "object_type_id", object_type_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreatePropertyDefinitionRequest(
                        api_name=api_name,
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    CreatePropertyDefinitionRequest,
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
        return decode_response(response, PropertyDefinition)


class OntologyObjectTypesWithRawResponse:
    """The methods of :class:`OntologyObjectTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OntologyObjectTypes) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.create_property = to_raw_response_wrapper(resource.create_property)

    @property
    def instances(self) -> OntologyObjectTypesInstancesWithRawResponse:
        """The instances API."""
        return OntologyObjectTypesInstancesWithRawResponse(self._resource.instances)
