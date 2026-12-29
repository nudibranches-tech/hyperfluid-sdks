# this file is @generated
"""Alert rules rules API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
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

if t.TYPE_CHECKING:
    pass


class AsyncAlertRulesRules(ApiBaseAsync):
    """Alert rules rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAlertRulesRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAlertRulesRulesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AlertRuleDto]:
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

    async def create(
        self,
        organization_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        channel_ids: builtins.list[UUID] | None | Unset = UNSET,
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

        :param channel_ids: Notification channels of the organization this rule delivers to. Omitted: unchanged on update, none on create. `[]`: the rule follows its signal's routing again.
        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET /alertable-panels`.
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
                        channel_ids=channel_ids,
                        comparator=comparator,
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=resource_kind,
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

    async def update(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        channel_ids: builtins.list[UUID] | None | Unset = UNSET,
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

        :param channel_ids: Notification channels of the organization this rule delivers to. Omitted: unchanged on update, none on create. `[]`: the rule follows its signal's routing again.
        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET /alertable-panels`.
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
                        channel_ids=channel_ids,
                        comparator=comparator,
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=resource_kind,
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

    async def delete(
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


class AsyncAlertRulesRulesWithRawResponse:
    """The methods of :class:`AsyncAlertRulesRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAlertRulesRules) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class AlertRulesRules(ApiBaseSync):
    """Alert rules rules API."""

    @property
    def with_raw_response(self) -> AlertRulesRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AlertRulesRulesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AlertRuleDto]:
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

    def create(
        self,
        organization_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        channel_ids: builtins.list[UUID] | None | Unset = UNSET,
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

        :param channel_ids: Notification channels of the organization this rule delivers to. Omitted: unchanged on update, none on create. `[]`: the rule follows its signal's routing again.
        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET /alertable-panels`.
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
                        channel_ids=channel_ids,
                        comparator=comparator,
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=resource_kind,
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

    def update(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        comparator: Comparator | ComparatorLiteral,
        panel_id: str,
        resource_kind: ResourceKind | ResourceKindLiteral,
        resource_name: str,
        resource_ref: str,
        channel_ids: builtins.list[UUID] | None | Unset = UNSET,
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

        :param channel_ids: Notification channels of the organization this rule delivers to. Omitted: unchanged on update, none on create. `[]`: the rule follows its signal's routing again.
        :param for_seconds: Mirrors the column's own default: vmalert-style rules are usually left at five minutes unless a customer has a reason to tighten or loosen it.
        :param panel_id: Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET /alertable-panels`.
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
                        channel_ids=channel_ids,
                        comparator=comparator,
                        critical_value=critical_value,
                        enabled=enabled,
                        for_seconds=for_seconds,
                        panel_id=panel_id,
                        resource_kind=resource_kind,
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

    def delete(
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


class AlertRulesRulesWithRawResponse:
    """The methods of :class:`AlertRulesRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AlertRulesRules) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
