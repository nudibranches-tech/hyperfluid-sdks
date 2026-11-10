# this file is @generated
"""Volume backends API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HarborBudgetResponse,
    HarborBudgetsResponse,
    HarborStorageBudget,
    StorageLimitMatrix,
    VolumeBackendListing,
    VolumeProduct,
    VolumeProductLiteral,
)
from ..serialization import UNSET, Unset, to_json_value, with_nulls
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

if t.TYPE_CHECKING:
    pass


class AsyncVolumeBackends(ApiBaseAsync):
    """Volume backends API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVolumeBackendsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVolumeBackendsWithRawResponse(self)

    async def retrieve_organization_harbor_storage_budget(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborBudgetResponse:
        """The storage budget of one harbor."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, HarborBudgetResponse)

    async def update_organization_harbor_storage_budget(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        by_backend: dict[str, int] | None = None,
        by_product: dict[str, int] | None = None,
        total_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborBudgetResponse:
        """Set the storage budget of a harbor, replacing any previous one.

        Each cell must be at most the organization's effective limit at the same
        level (an absent or unlimited organization level allows any budget);
        budgets may add up to more than the organization's limit. `-1` is
        unlimited. The budget bounds the harbor in the locked admission of every
        create and, through the operator, as a per-class `ResourceQuota` in the
        harbor namespace.

        :param by_backend: GiB per backend id.
        :param by_product: GiB per product.
        :param total_gb: GiB across every counted volume of the harbor."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    with_nulls(
                        HarborStorageBudget(
                            by_backend=by_backend,
                            by_product=by_product,
                            total_gb=None if isinstance(total_gb, Unset) else total_gb,
                        ),
                        total_gb=total_gb,
                    ),
                    HarborStorageBudget,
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
        return decode_response(response, HarborBudgetResponse)

    async def delete_organization_harbor_storage_budget(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove the storage budget of a harbor: it shares the organization's limits
        again. Volumes already there are untouched."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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

    async def list_organization_storage_budgets(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborBudgetsResponse:
        """Every storage budget of the organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage-budgets",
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
        return decode_response(response, HarborBudgetsResponse)

    async def list_organization_storage_limits(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StorageLimitMatrix:
        """The organization's granular storage limits, usage and harbor budgets.

        One cell per backend, per counted product and per (backend, product) pair
        that has a limit or a volume, plus `max_volume_gb` and `max_volumes`. A
        cell over its limit (a limit lowered below what is in use) is flagged
        `over_limit`: nothing is deleted, the cell just cannot grow."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage-limits",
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
        return decode_response(response, StorageLimitMatrix)

    async def list(
        self,
        organization_id: UUID,
        *,
        harbor: UUID | None = None,
        product: VolumeProduct | VolumeProductLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeBackendListing:
        """The volume backends the organization may use.

        Backends that are not `Ready` are listed with `ready: false`; a create
        naming one is refused. Under the `Off` catalogue mode the list is the
        same and `default` is `null`.

        :param harbor: Harbor id. Absent: every backend granted to the organization, each with the harbors its grant restricts it to.
        :param product: Keep only the backends whose declared modes serve this product, and report its default. Absent: no mode filter and no default."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/volume-backends",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "harbor": harbor,
                        "product": product,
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
        return decode_response(response, VolumeBackendListing)


class AsyncVolumeBackendsWithRawResponse:
    """The methods of :class:`AsyncVolumeBackends`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVolumeBackends) -> None:
        self.retrieve_organization_harbor_storage_budget = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_storage_budget
            )
        )
        self.update_organization_harbor_storage_budget = async_to_raw_response_wrapper(
            resource.update_organization_harbor_storage_budget
        )
        self.delete_organization_harbor_storage_budget = async_to_raw_response_wrapper(
            resource.delete_organization_harbor_storage_budget
        )
        self.list_organization_storage_budgets = async_to_raw_response_wrapper(
            resource.list_organization_storage_budgets
        )
        self.list_organization_storage_limits = async_to_raw_response_wrapper(
            resource.list_organization_storage_limits
        )
        self.list = async_to_raw_response_wrapper(resource.list)


class VolumeBackends(ApiBaseSync):
    """Volume backends API."""

    @property
    def with_raw_response(self) -> VolumeBackendsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VolumeBackendsWithRawResponse(self)

    def retrieve_organization_harbor_storage_budget(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborBudgetResponse:
        """The storage budget of one harbor."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, HarborBudgetResponse)

    def update_organization_harbor_storage_budget(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        by_backend: dict[str, int] | None = None,
        by_product: dict[str, int] | None = None,
        total_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborBudgetResponse:
        """Set the storage budget of a harbor, replacing any previous one.

        Each cell must be at most the organization's effective limit at the same
        level (an absent or unlimited organization level allows any budget);
        budgets may add up to more than the organization's limit. `-1` is
        unlimited. The budget bounds the harbor in the locked admission of every
        create and, through the operator, as a per-class `ResourceQuota` in the
        harbor namespace.

        :param by_backend: GiB per backend id.
        :param by_product: GiB per product.
        :param total_gb: GiB across every counted volume of the harbor."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    with_nulls(
                        HarborStorageBudget(
                            by_backend=by_backend,
                            by_product=by_product,
                            total_gb=None if isinstance(total_gb, Unset) else total_gb,
                        ),
                        total_gb=total_gb,
                    ),
                    HarborStorageBudget,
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
        return decode_response(response, HarborBudgetResponse)

    def delete_organization_harbor_storage_budget(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove the storage budget of a harbor: it shares the organization's limits
        again. Volumes already there are untouched."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/storage-budget",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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

    def list_organization_storage_budgets(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborBudgetsResponse:
        """Every storage budget of the organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage-budgets",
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
        return decode_response(response, HarborBudgetsResponse)

    def list_organization_storage_limits(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StorageLimitMatrix:
        """The organization's granular storage limits, usage and harbor budgets.

        One cell per backend, per counted product and per (backend, product) pair
        that has a limit or a volume, plus `max_volume_gb` and `max_volumes`. A
        cell over its limit (a limit lowered below what is in use) is flagged
        `over_limit`: nothing is deleted, the cell just cannot grow."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage-limits",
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
        return decode_response(response, StorageLimitMatrix)

    def list(
        self,
        organization_id: UUID,
        *,
        harbor: UUID | None = None,
        product: VolumeProduct | VolumeProductLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumeBackendListing:
        """The volume backends the organization may use.

        Backends that are not `Ready` are listed with `ready: false`; a create
        naming one is refused. Under the `Off` catalogue mode the list is the
        same and `default` is `null`.

        :param harbor: Harbor id. Absent: every backend granted to the organization, each with the harbors its grant restricts it to.
        :param product: Keep only the backends whose declared modes serve this product, and report its default. Absent: no mode filter and no default."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/volume-backends",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "harbor": harbor,
                        "product": product,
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
        return decode_response(response, VolumeBackendListing)


class VolumeBackendsWithRawResponse:
    """The methods of :class:`VolumeBackends`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VolumeBackends) -> None:
        self.retrieve_organization_harbor_storage_budget = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_storage_budget
        )
        self.update_organization_harbor_storage_budget = to_raw_response_wrapper(
            resource.update_organization_harbor_storage_budget
        )
        self.delete_organization_harbor_storage_budget = to_raw_response_wrapper(
            resource.delete_organization_harbor_storage_budget
        )
        self.list_organization_storage_budgets = to_raw_response_wrapper(
            resource.list_organization_storage_budgets
        )
        self.list_organization_storage_limits = to_raw_response_wrapper(
            resource.list_organization_storage_limits
        )
        self.list = to_raw_response_wrapper(resource.list)
