# this file is @generated
"""Ontology properties API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PropertyDefinition,
    UpdatePropertyDefinitionRequest,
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


class AsyncOntologyProperties(ApiBaseAsync):
    """Ontology properties API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOntologyPropertiesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOntologyPropertiesWithRawResponse(self)

    async def delete(
        self,
        organization_id: UUID,
        property_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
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
        property_id: UUID,
        *,
        data_type: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        is_primary_key: bool | None | Unset = UNSET,
        is_title: bool | None | Unset = UNSET,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdatePropertyDefinitionRequest(
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    UpdatePropertyDefinitionRequest,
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


class AsyncOntologyPropertiesWithRawResponse:
    """The methods of :class:`AsyncOntologyProperties`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOntologyProperties) -> None:
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class OntologyProperties(ApiBaseSync):
    """Ontology properties API."""

    @property
    def with_raw_response(self) -> OntologyPropertiesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OntologyPropertiesWithRawResponse(self)

    def delete(
        self,
        organization_id: UUID,
        property_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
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
        property_id: UUID,
        *,
        data_type: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        is_primary_key: bool | None | Unset = UNSET,
        is_title: bool | None | Unset = UNSET,
        source_column: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PropertyDefinition:
        """`PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/orgs/{organization_id}/ontology/properties/{property_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "property_id": encode_path_param(
                        "property_id", property_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdatePropertyDefinitionRequest(
                        data_type=data_type,
                        description=description,
                        display_name=display_name,
                        is_primary_key=is_primary_key,
                        is_title=is_title,
                        source_column=source_column,
                    ),
                    UpdatePropertyDefinitionRequest,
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


class OntologyPropertiesWithRawResponse:
    """The methods of :class:`OntologyProperties`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OntologyProperties) -> None:
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
