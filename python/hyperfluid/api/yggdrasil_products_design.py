# this file is @generated
"""Yggdrasil products design API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DesignUpgrade,
    DesignUpgradeRequest,
    DesignView,
    UpgradeTarget,
    UpgradeTargetLiteral,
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

if t.TYPE_CHECKING:
    pass


class AsyncYggdrasilProductsDesign(ApiBaseAsync):
    """Yggdrasil products design API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilProductsDesignWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilProductsDesignWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        release: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DesignView:
        """The Screens of a product at a release or a Spec version: each state with its renders from the
        Build of that commit, its test and its findings; the components seen; the design system and the
        template; the checks. Renders are linked, never generated on read.

        :param version: A recorded Spec version of `main`.
        :param release: A release; wins over `version`. Neither: the release in Production, else on Staging, else the head of `main`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                        "release": release,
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
        return decode_response(response, DesignView)

    async def upgrade(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        target: UpgradeTarget | UpgradeTargetLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DesignUpgrade:
        """ "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
        template) to the version the platform offers, run by the Builder."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design/upgrade",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DesignUpgradeRequest(
                        target=target,
                    ),
                    DesignUpgradeRequest,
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
        return decode_response(response, DesignUpgrade)


class AsyncYggdrasilProductsDesignWithRawResponse:
    """The methods of :class:`AsyncYggdrasilProductsDesign`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilProductsDesign) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.upgrade = async_to_raw_response_wrapper(resource.upgrade)


class YggdrasilProductsDesign(ApiBaseSync):
    """Yggdrasil products design API."""

    @property
    def with_raw_response(self) -> YggdrasilProductsDesignWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilProductsDesignWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        version: int | None = None,
        release: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DesignView:
        """The Screens of a product at a release or a Spec version: each state with its renders from the
        Build of that commit, its test and its findings; the components seen; the design system and the
        template; the checks. Renders are linked, never generated on read.

        :param version: A recorded Spec version of `main`.
        :param release: A release; wins over `version`. Neither: the release in Production, else on Staging, else the head of `main`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "version": version,
                        "release": release,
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
        return decode_response(response, DesignView)

    def upgrade(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        product_id: UUID,
        *,
        target: UpgradeTarget | UpgradeTargetLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DesignUpgrade:
        """ "Preview upgrade": a draft chore Change with one Task that upgrades the design system (or the
        template) to the version the platform offers, run by the Builder."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/products/{product_id}/design/upgrade",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "product_id": encode_path_param(
                        "product_id", product_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DesignUpgradeRequest(
                        target=target,
                    ),
                    DesignUpgradeRequest,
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
        return decode_response(response, DesignUpgrade)


class YggdrasilProductsDesignWithRawResponse:
    """The methods of :class:`YggdrasilProductsDesign`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilProductsDesign) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.upgrade = to_raw_response_wrapper(resource.upgrade)
