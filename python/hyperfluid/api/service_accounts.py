# this file is @generated
"""Service accounts API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DownloadServiceAccountResponse,
    ListServiceAccountsResponseData,
    ServiceAccountSponsor,
    SetServiceAccountSponsorRequest,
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
    serialize_query_params,
)
from .service_accounts_attributes import (
    AsyncServiceAccountsAttributes,
    AsyncServiceAccountsAttributesWithRawResponse,
    ServiceAccountsAttributes,
    ServiceAccountsAttributesWithRawResponse,
)
from .service_accounts_crd import (
    AsyncServiceAccountsCrd,
    AsyncServiceAccountsCrdWithRawResponse,
    ServiceAccountsCrd,
    ServiceAccountsCrdWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncServiceAccounts(ApiBaseAsync):
    """Service accounts API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncServiceAccountsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncServiceAccountsWithRawResponse(self)

    @functools.cached_property
    def attributes(self) -> AsyncServiceAccountsAttributes:
        """The attributes API."""
        return AsyncServiceAccountsAttributes(self._cfg, self._httpx_client)

    @functools.cached_property
    def crd(self) -> AsyncServiceAccountsCrd:
        """The crd API."""
        return AsyncServiceAccountsCrd(self._cfg, self._httpx_client)

    async def retrieve_sponsor(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountSponsor:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor",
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
        return decode_response(response, ServiceAccountSponsor)

    async def update_sponsor(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        user_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountSponsor:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor`.

        :param user_id: `users.id` of the new sponsor."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetServiceAccountSponsorRequest(
                        user_id=user_id,
                    ),
                    SetServiceAccountSponsorRequest,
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
        return decode_response(response, ServiceAccountSponsor)

    async def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListServiceAccountsResponseData:
        """`GET /api/v1/orgs/{organization_id}/service-accounts`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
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
        return decode_response(response, ListServiceAccountsResponseData)

    async def download(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DownloadServiceAccountResponse:
        """`GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download",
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
        return decode_response(response, DownloadServiceAccountResponse)


class AsyncServiceAccountsWithRawResponse:
    """The methods of :class:`AsyncServiceAccounts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncServiceAccounts) -> None:
        self._resource = resource
        self.retrieve_sponsor = async_to_raw_response_wrapper(resource.retrieve_sponsor)
        self.update_sponsor = async_to_raw_response_wrapper(resource.update_sponsor)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.download = async_to_raw_response_wrapper(resource.download)

    @property
    def attributes(self) -> AsyncServiceAccountsAttributesWithRawResponse:
        """The attributes API."""
        return AsyncServiceAccountsAttributesWithRawResponse(self._resource.attributes)

    @property
    def crd(self) -> AsyncServiceAccountsCrdWithRawResponse:
        """The crd API."""
        return AsyncServiceAccountsCrdWithRawResponse(self._resource.crd)


class ServiceAccounts(ApiBaseSync):
    """Service accounts API."""

    @property
    def with_raw_response(self) -> ServiceAccountsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ServiceAccountsWithRawResponse(self)

    @functools.cached_property
    def attributes(self) -> ServiceAccountsAttributes:
        """The attributes API."""
        return ServiceAccountsAttributes(self._cfg, self._httpx_client)

    @functools.cached_property
    def crd(self) -> ServiceAccountsCrd:
        """The crd API."""
        return ServiceAccountsCrd(self._cfg, self._httpx_client)

    def retrieve_sponsor(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountSponsor:
        """`GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor",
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
        return decode_response(response, ServiceAccountSponsor)

    def update_sponsor(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        user_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceAccountSponsor:
        """`PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor`.

        :param user_id: `users.id` of the new sponsor."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/sponsor",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "service_account_id": encode_path_param(
                        "service_account_id", service_account_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetServiceAccountSponsorRequest(
                        user_id=user_id,
                    ),
                    SetServiceAccountSponsorRequest,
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
        return decode_response(response, ServiceAccountSponsor)

    def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListServiceAccountsResponseData:
        """`GET /api/v1/orgs/{organization_id}/service-accounts`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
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
        return decode_response(response, ListServiceAccountsResponseData)

    def download(
        self,
        organization_id: UUID,
        service_account_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DownloadServiceAccountResponse:
        """`GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download",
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
        return decode_response(response, DownloadServiceAccountResponse)


class ServiceAccountsWithRawResponse:
    """The methods of :class:`ServiceAccounts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ServiceAccounts) -> None:
        self._resource = resource
        self.retrieve_sponsor = to_raw_response_wrapper(resource.retrieve_sponsor)
        self.update_sponsor = to_raw_response_wrapper(resource.update_sponsor)
        self.list = to_raw_response_wrapper(resource.list)
        self.download = to_raw_response_wrapper(resource.download)

    @property
    def attributes(self) -> ServiceAccountsAttributesWithRawResponse:
        """The attributes API."""
        return ServiceAccountsAttributesWithRawResponse(self._resource.attributes)

    @property
    def crd(self) -> ServiceAccountsCrdWithRawResponse:
        """The crd API."""
        return ServiceAccountsCrdWithRawResponse(self._resource.crd)
