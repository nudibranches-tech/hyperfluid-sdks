# this file is @generated
"""Alert rules API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AlertablePanelDto,
    AlertRuleBody,
    AlertRuleDto,
    Comparator,
    ComparatorLiteral,
    ResourceKind,
    ResourceKindLiteral,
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


class AsyncAlertRules(ApiBaseAsync):
    """Alert rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertRulesWithRawResponse(self)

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

    async def list_organization_alerting_rules(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertRuleDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/rules`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/rules",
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
        return decode_response(response, list[AlertRuleDto])

    async def create_organization_alerting_rule(
        self,
        organization_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        critical_value: float | None | Unset = UNSET,
        enabled: bool | None = None,
        for_seconds: int | None = None,
        warning_value: float | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/rules`.

        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: `PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see `GET /alertable-panels`.
        :param resource_ref: The console-side identity of the watched resource — the same value the Monitoring page resolves to a `MonitoringTarget` for this kind."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AlertRuleBody(
                        comparator=t.cast("Comparator", comparator),
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=t.cast("ResourceKind", resource_kind),
                        resource_name=resource_name,
                        resource_ref=resource_ref,
                        warning_value=warning_value,
                    ),
                    AlertRuleBody,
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
        return decode_response(response, AlertRuleDto)

    async def update_organization_alerting_rule(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        critical_value: float | None | Unset = UNSET,
        enabled: bool | None = None,
        for_seconds: int | None = None,
        warning_value: float | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`.

        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: `PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see `GET /alertable-panels`.
        :param resource_ref: The console-side identity of the watched resource — the same value the Monitoring page resolves to a `MonitoringTarget` for this kind."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
                },
                json_body=to_json_value(
                    AlertRuleBody(
                        comparator=t.cast("Comparator", comparator),
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=t.cast("ResourceKind", resource_kind),
                        resource_name=resource_name,
                        resource_ref=resource_ref,
                        warning_value=warning_value,
                    ),
                    AlertRuleBody,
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
        return decode_response(response, AlertRuleDto)

    async def delete_organization_alerting_rule(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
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


class AsyncAlertRulesWithRawResponse:
    """The methods of :class:`AsyncAlertRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertRules) -> None:
        self.list_organization_alerting_alertable_panels = (
            async_to_raw_response_wrapper(
                resource.list_organization_alerting_alertable_panels
            )
        )
        self.list_organization_alerting_rules = async_to_raw_response_wrapper(
            resource.list_organization_alerting_rules
        )
        self.create_organization_alerting_rule = async_to_raw_response_wrapper(
            resource.create_organization_alerting_rule
        )
        self.update_organization_alerting_rule = async_to_raw_response_wrapper(
            resource.update_organization_alerting_rule
        )
        self.delete_organization_alerting_rule = async_to_raw_response_wrapper(
            resource.delete_organization_alerting_rule
        )


class AlertRules(ApiBaseSync):
    """Alert rules API."""

    @property
    def with_raw_response(self) -> AlertRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertRulesWithRawResponse(self)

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

    def list_organization_alerting_rules(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AlertRuleDto]:
        """`GET /api/v1/organizations/{organization_id}/alerting/rules`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/alerting/rules",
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
        return decode_response(response, list[AlertRuleDto])

    def create_organization_alerting_rule(
        self,
        organization_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        critical_value: float | None | Unset = UNSET,
        enabled: bool | None = None,
        for_seconds: int | None = None,
        warning_value: float | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleDto:
        """`POST /api/v1/organizations/{organization_id}/alerting/rules`.

        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: `PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see `GET /alertable-panels`.
        :param resource_ref: The console-side identity of the watched resource — the same value the Monitoring page resolves to a `MonitoringTarget` for this kind."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/alerting/rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AlertRuleBody(
                        comparator=t.cast("Comparator", comparator),
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=t.cast("ResourceKind", resource_kind),
                        resource_name=resource_name,
                        resource_ref=resource_ref,
                        warning_value=warning_value,
                    ),
                    AlertRuleBody,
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
        return decode_response(response, AlertRuleDto)

    def update_organization_alerting_rule(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        critical_value: float | None | Unset = UNSET,
        enabled: bool | None = None,
        for_seconds: int | None = None,
        warning_value: float | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AlertRuleDto:
        """`PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`.

        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: `PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see `GET /alertable-panels`.
        :param resource_ref: The console-side identity of the watched resource — the same value the Monitoring page resolves to a `MonitoringTarget` for this kind."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
                },
                json_body=to_json_value(
                    AlertRuleBody(
                        comparator=t.cast("Comparator", comparator),
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=t.cast("ResourceKind", resource_kind),
                        resource_name=resource_name,
                        resource_ref=resource_ref,
                        warning_value=warning_value,
                    ),
                    AlertRuleBody,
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
        return decode_response(response, AlertRuleDto)

    def delete_organization_alerting_rule(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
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


class AlertRulesWithRawResponse:
    """The methods of :class:`AlertRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertRules) -> None:
        self.list_organization_alerting_alertable_panels = to_raw_response_wrapper(
            resource.list_organization_alerting_alertable_panels
        )
        self.list_organization_alerting_rules = to_raw_response_wrapper(
            resource.list_organization_alerting_rules
        )
        self.create_organization_alerting_rule = to_raw_response_wrapper(
            resource.create_organization_alerting_rule
        )
        self.update_organization_alerting_rule = to_raw_response_wrapper(
            resource.update_organization_alerting_rule
        )
        self.delete_organization_alerting_rule = to_raw_response_wrapper(
            resource.delete_organization_alerting_rule
        )
