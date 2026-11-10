# this file is @generated
"""Domain verifications API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateDomainVerificationRequestBody,
    DomainVerificationResponse,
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


class AsyncDomainVerifications(ApiBaseAsync):
    """Domain verifications API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDomainVerificationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDomainVerificationsWithRawResponse(self)

    async def list_organization_domains(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DomainVerificationResponse]:
        """`GET /api/v1/organizations/{organization_id}/domains`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/domains",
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
        return decode_response(response, list[DomainVerificationResponse])

    async def create_organization_domain(
        self,
        organization_id: UUID,
        *,
        apex: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`POST /api/v1/organizations/{organization_id}/domains`.

        :param apex: Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase fully-qualified domain name; immutable after creation."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/domains",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDomainVerificationRequestBody(
                        apex=apex,
                    ),
                    CreateDomainVerificationRequestBody,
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
        return decode_response(response, DomainVerificationResponse)

    async def retrieve_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`GET /api/v1/organizations/{organization_id}/domains/{id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/domains/{id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DomainVerificationResponse)

    async def delete_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/domains/{id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/domains/{id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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

    async def rotate_token_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/domains/{id}/rotate-token",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DomainVerificationResponse)

    async def verify_now_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/domains/{id}/verify-now",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DomainVerificationResponse)


class AsyncDomainVerificationsWithRawResponse:
    """The methods of :class:`AsyncDomainVerifications`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDomainVerifications) -> None:
        self.list_organization_domains = async_to_raw_response_wrapper(
            resource.list_organization_domains
        )
        self.create_organization_domain = async_to_raw_response_wrapper(
            resource.create_organization_domain
        )
        self.retrieve_organization_domain = async_to_raw_response_wrapper(
            resource.retrieve_organization_domain
        )
        self.delete_organization_domain = async_to_raw_response_wrapper(
            resource.delete_organization_domain
        )
        self.rotate_token_organization_domain = async_to_raw_response_wrapper(
            resource.rotate_token_organization_domain
        )
        self.verify_now_organization_domain = async_to_raw_response_wrapper(
            resource.verify_now_organization_domain
        )


class DomainVerifications(ApiBaseSync):
    """Domain verifications API."""

    @property
    def with_raw_response(self) -> DomainVerificationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DomainVerificationsWithRawResponse(self)

    def list_organization_domains(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DomainVerificationResponse]:
        """`GET /api/v1/organizations/{organization_id}/domains`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/domains",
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
        return decode_response(response, list[DomainVerificationResponse])

    def create_organization_domain(
        self,
        organization_id: UUID,
        *,
        apex: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`POST /api/v1/organizations/{organization_id}/domains`.

        :param apex: Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase fully-qualified domain name; immutable after creation."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/domains",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDomainVerificationRequestBody(
                        apex=apex,
                    ),
                    CreateDomainVerificationRequestBody,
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
        return decode_response(response, DomainVerificationResponse)

    def retrieve_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`GET /api/v1/organizations/{organization_id}/domains/{id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/domains/{id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DomainVerificationResponse)

    def delete_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/domains/{id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/domains/{id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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

    def rotate_token_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`POST /api/v1/organizations/{organization_id}/domains/{id}/rotate-token`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/domains/{id}/rotate-token",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DomainVerificationResponse)

    def verify_now_organization_domain(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DomainVerificationResponse:
        """`POST /api/v1/organizations/{organization_id}/domains/{id}/verify-now`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/domains/{id}/verify-now",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, DomainVerificationResponse)


class DomainVerificationsWithRawResponse:
    """The methods of :class:`DomainVerifications`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DomainVerifications) -> None:
        self.list_organization_domains = to_raw_response_wrapper(
            resource.list_organization_domains
        )
        self.create_organization_domain = to_raw_response_wrapper(
            resource.create_organization_domain
        )
        self.retrieve_organization_domain = to_raw_response_wrapper(
            resource.retrieve_organization_domain
        )
        self.delete_organization_domain = to_raw_response_wrapper(
            resource.delete_organization_domain
        )
        self.rotate_token_organization_domain = to_raw_response_wrapper(
            resource.rotate_token_organization_domain
        )
        self.verify_now_organization_domain = to_raw_response_wrapper(
            resource.verify_now_organization_domain
        )
