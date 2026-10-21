# this file is @generated
"""Alert rules API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AlertablePanelDto,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .alert_rules_rules import (
    AlertRulesRules,
    AlertRulesRulesWithRawResponse,
    AsyncAlertRulesRules,
    AsyncAlertRulesRulesWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncAlertRules(ApiBaseAsync):
    """Alert rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertRulesWithRawResponse(self)

    @functools.cached_property
    def rules(self) -> AsyncAlertRulesRules:
        """The rules API."""
        return AsyncAlertRulesRules(self._cfg, self._httpx_client)

    async def list_organization_alerting_alertable_panels(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertablePanelDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/alertable-panels`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/alertable-panels",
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
        return decode_response(response, list[AlertablePanelDto])


class AsyncAlertRulesWithRawResponse:
    """The methods of :class:`AsyncAlertRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertRules) -> None:
        self._resource = resource
        self.list_organization_alerting_alertable_panels = (
            async_to_raw_response_wrapper(
                resource.list_organization_alerting_alertable_panels
            )
        )

    @property
    def rules(self) -> AsyncAlertRulesRulesWithRawResponse:
        """The rules API."""
        return AsyncAlertRulesRulesWithRawResponse(self._resource.rules)


class AlertRules(ApiBaseSync):
    """Alert rules API."""

    @property
    def with_raw_response(self) -> AlertRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertRulesWithRawResponse(self)

    @functools.cached_property
    def rules(self) -> AlertRulesRules:
        """The rules API."""
        return AlertRulesRules(self._cfg, self._httpx_client)

    def list_organization_alerting_alertable_panels(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertablePanelDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/alertable-panels`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/alertable-panels",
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
        return decode_response(response, list[AlertablePanelDto])


class AlertRulesWithRawResponse:
    """The methods of :class:`AlertRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertRules) -> None:
        self._resource = resource
        self.list_organization_alerting_alertable_panels = to_raw_response_wrapper(
            resource.list_organization_alerting_alertable_panels
        )

    @property
    def rules(self) -> AlertRulesRulesWithRawResponse:
        """The rules API."""
        return AlertRulesRulesWithRawResponse(self._resource.rules)
