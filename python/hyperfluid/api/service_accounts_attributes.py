# this file is @generated
"""Service accounts attributes API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AddServiceAccountAttributeRequest,
    ServiceAccountAttributesResponse,
    SetServiceAccountAttributesRequest,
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


class AsyncServiceAccountsAttributes(ApiBaseAsync):
    """Service accounts attributes API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncServiceAccountsAttributesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncServiceAccountsAttributesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountAttributesResponse:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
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
        return decode_response(response, ServiceAccountAttributesResponse)

    async def update(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attributes: builtins.list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attributes: Attributes in `namespace::value` format. Example: `["region::occitanie", "department::sales"]`"""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetServiceAccountAttributesRequest(
                        attributes=attributes,
                    ),
                    SetServiceAccountAttributesRequest,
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

    async def create(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attribute: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attribute: Attribute in `namespace::value` format, e.g. `region::occitanie`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddServiceAccountAttributeRequest(
                        attribute=attribute,
                    ),
                    AddServiceAccountAttributeRequest,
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

    async def delete(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        attribute: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "attribute": attribute,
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


class AsyncServiceAccountsAttributesWithRawResponse:
    """The methods of :class:`AsyncServiceAccountsAttributes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncServiceAccountsAttributes) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class ServiceAccountsAttributes(ApiBaseSync):
    """Service accounts attributes API."""

    @property
    def with_raw_response(self) -> ServiceAccountsAttributesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ServiceAccountsAttributesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountAttributesResponse:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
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
        return decode_response(response, ServiceAccountAttributesResponse)

    def update(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attributes: builtins.list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attributes: Attributes in `namespace::value` format. Example: `["region::occitanie", "department::sales"]`"""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetServiceAccountAttributesRequest(
                        attributes=attributes,
                    ),
                    SetServiceAccountAttributesRequest,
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

    def create(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        attribute: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.

        :param attribute: Attribute in `namespace::value` format, e.g. `region::occitanie`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AddServiceAccountAttributeRequest(
                        attribute=attribute,
                    ),
                    AddServiceAccountAttributeRequest,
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

    def delete(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        attribute: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                    "attribute": attribute,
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


class ServiceAccountsAttributesWithRawResponse:
    """The methods of :class:`ServiceAccountsAttributes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ServiceAccountsAttributes) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
