# this file is @generated
"""Organization features API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    OrgFeaturesResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncOrganizationFeatures(ApiBaseAsync):
    """Organization features API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrganizationFeaturesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrganizationFeaturesWithRawResponse(self)

    async def list_org_features(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgFeaturesResponse:
        """Effective feature flags for the organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/features",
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
        return decode_response(response, OrgFeaturesResponse)


class AsyncOrganizationFeaturesWithRawResponse:
    """The methods of :class:`AsyncOrganizationFeatures`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrganizationFeatures) -> None:
        self.list_org_features = async_to_raw_response_wrapper(
            resource.list_org_features
        )


class OrganizationFeatures(ApiBaseSync):
    """Organization features API."""

    @property
    def with_raw_response(self) -> OrganizationFeaturesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrganizationFeaturesWithRawResponse(self)

    def list_org_features(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgFeaturesResponse:
        """Effective feature flags for the organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/features",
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
        return decode_response(response, OrgFeaturesResponse)


class OrganizationFeaturesWithRawResponse:
    """The methods of :class:`OrganizationFeatures`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OrganizationFeatures) -> None:
        self.list_org_features = to_raw_response_wrapper(resource.list_org_features)
