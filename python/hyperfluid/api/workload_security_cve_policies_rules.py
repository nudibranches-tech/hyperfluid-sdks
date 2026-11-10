# this file is @generated
"""Workload security cve policies rules API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AlertLevel,
    AlertLevelLiteral,
    CveAction,
    CveActionLiteral,
    CveRule,
    CveRuleInput,
    PolicyMode,
    PolicyModeLiteral,
    RuleConditions,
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
    from ..models import (
        RuleConditionsParam,
    )


class AsyncWorkloadSecurityCvePoliciesRules(ApiBaseAsync):
    """Workload security cve policies rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkloadSecurityCvePoliciesRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkloadSecurityCvePoliciesRulesWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        *,
        actions: t.Sequence[CveAction | CveActionLiteral],
        conditions: RuleConditions | RuleConditionsParam,
        mode: PolicyMode | PolicyModeLiteral,
        name: str,
        alert_level: AlertLevel | AlertLevelLiteral | None = None,
        description: str | None | Unset = UNSET,
        enabled: bool | None = None,
        grace_minutes: int | None = None,
        workload_kinds: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CveRule:
        """Add an organization rule. It applies on top of the platform's: an
        organization can tighten its posture, never loosen it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CveRuleInput(
                        actions=actions,
                        alert_level=alert_level,
                        conditions=conditions,
                        description=description,
                        enabled=enabled,
                        grace_minutes=grace_minutes,
                        mode=mode,
                        name=name,
                        workload_kinds=workload_kinds,
                    ),
                    CveRuleInput,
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
        return decode_response(response, CveRule)

    async def update(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        actions: t.Sequence[CveAction | CveActionLiteral],
        conditions: RuleConditions | RuleConditionsParam,
        mode: PolicyMode | PolicyModeLiteral,
        name: str,
        alert_level: AlertLevel | AlertLevelLiteral | None = None,
        description: str | None | Unset = UNSET,
        enabled: bool | None = None,
        grace_minutes: int | None = None,
        workload_kinds: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CveRule:
        """`PUT /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
                },
                json_body=to_json_value(
                    CveRuleInput(
                        actions=actions,
                        alert_level=alert_level,
                        conditions=conditions,
                        description=description,
                        enabled=enabled,
                        grace_minutes=grace_minutes,
                        mode=mode,
                        name=name,
                        workload_kinds=workload_kinds,
                    ),
                    CveRuleInput,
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
        return decode_response(response, CveRule)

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
        """`DELETE /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}",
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


class AsyncWorkloadSecurityCvePoliciesRulesWithRawResponse:
    """The methods of :class:`AsyncWorkloadSecurityCvePoliciesRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkloadSecurityCvePoliciesRules) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class WorkloadSecurityCvePoliciesRules(ApiBaseSync):
    """Workload security cve policies rules API."""

    @property
    def with_raw_response(self) -> WorkloadSecurityCvePoliciesRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkloadSecurityCvePoliciesRulesWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        *,
        actions: t.Sequence[CveAction | CveActionLiteral],
        conditions: RuleConditions | RuleConditionsParam,
        mode: PolicyMode | PolicyModeLiteral,
        name: str,
        alert_level: AlertLevel | AlertLevelLiteral | None = None,
        description: str | None | Unset = UNSET,
        enabled: bool | None = None,
        grace_minutes: int | None = None,
        workload_kinds: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CveRule:
        """Add an organization rule. It applies on top of the platform's: an
        organization can tighten its posture, never loosen it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CveRuleInput(
                        actions=actions,
                        alert_level=alert_level,
                        conditions=conditions,
                        description=description,
                        enabled=enabled,
                        grace_minutes=grace_minutes,
                        mode=mode,
                        name=name,
                        workload_kinds=workload_kinds,
                    ),
                    CveRuleInput,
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
        return decode_response(response, CveRule)

    def update(
        self,
        organization_id: UUID,
        rule_id: UUID,
        *,
        actions: t.Sequence[CveAction | CveActionLiteral],
        conditions: RuleConditions | RuleConditionsParam,
        mode: PolicyMode | PolicyModeLiteral,
        name: str,
        alert_level: AlertLevel | AlertLevelLiteral | None = None,
        description: str | None | Unset = UNSET,
        enabled: bool | None = None,
        grace_minutes: int | None = None,
        workload_kinds: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CveRule:
        """`PUT /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
                },
                json_body=to_json_value(
                    CveRuleInput(
                        actions=actions,
                        alert_level=alert_level,
                        conditions=conditions,
                        description=description,
                        enabled=enabled,
                        grace_minutes=grace_minutes,
                        mode=mode,
                        name=name,
                        workload_kinds=workload_kinds,
                    ),
                    CveRuleInput,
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
        return decode_response(response, CveRule)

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
        """`DELETE /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}",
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


class WorkloadSecurityCvePoliciesRulesWithRawResponse:
    """The methods of :class:`WorkloadSecurityCvePoliciesRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkloadSecurityCvePoliciesRules) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
