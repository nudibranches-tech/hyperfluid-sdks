# this file is @generated
"""Yggdrasil approval rules API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    Approver,
    EvaluateRulesRequest,
    RuleDraft,
    RuleHistoryEntry,
    RulesEvaluation,
    UpdateRuleRequest,
    YggApprovalRule,
    YggRuleCondition,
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
        ApproverParam,
        EvaluateRulesRequestParam,
        YggRuleConditionParam,
    )


class AsyncYggdrasilApprovalRules(ApiBaseAsync):
    """Yggdrasil approval rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilApprovalRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilApprovalRulesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[YggApprovalRule]:
        """The catalog's approval rules in the order they are evaluated. The first read of a catalog writes
        its default rules (those of its preset)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules",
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
        return decode_response(response, list[YggApprovalRule])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        approver: Approver | ApproverParam,
        reason: str,
        when: YggRuleCondition | YggRuleConditionParam,
        enabled: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggApprovalRule:
        """Add an approval rule to the catalog. Only a holder of `GroupUpdate` does, as for the settings."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RuleDraft(
                        approver=approver,
                        enabled=enabled,
                        reason=reason,
                        when=when,
                    ),
                    RuleDraft,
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
        return decode_response(response, YggApprovalRule)

    async def evaluate(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        body: EvaluateRulesRequest | EvaluateRulesRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RulesEvaluation:
        """The approvals a version needs under the catalog's rules, with their reasons: a drafted Spec (a
        version card of the creation flow) or a Change, against the version its product's Production
        runs. `needed` empty: no approval needed. A read: nothing is written but a catalog's default
        rules on its first read."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/evaluate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(body, EvaluateRulesRequest),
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
        return decode_response(response, RulesEvaluation)

    async def list_history(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RuleHistoryEntry]:
        """Who changed which approval rule, when, and from what: newest first, the last 200 changes."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/history",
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
        return decode_response(response, list[RuleHistoryEntry])

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        rule_id: UUID,
        *,
        approver: Approver | ApproverParam,
        reason: str,
        when: YggRuleCondition | YggRuleConditionParam,
        version: int,
        enabled: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggApprovalRule:
        """Replace an approval rule, as the caller saw it at `version`. A save that changes nothing keeps
        the version."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateRuleRequest(
                        approver=approver,
                        enabled=enabled,
                        reason=reason,
                        when=when,
                        version=version,
                    ),
                    UpdateRuleRequest,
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
        return decode_response(response, YggApprovalRule)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        rule_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete an approval rule; its history stays."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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


class AsyncYggdrasilApprovalRulesWithRawResponse:
    """The methods of :class:`AsyncYggdrasilApprovalRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilApprovalRules) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.evaluate = async_to_raw_response_wrapper(resource.evaluate)
        self.list_history = async_to_raw_response_wrapper(resource.list_history)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class YggdrasilApprovalRules(ApiBaseSync):
    """Yggdrasil approval rules API."""

    @property
    def with_raw_response(self) -> YggdrasilApprovalRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilApprovalRulesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[YggApprovalRule]:
        """The catalog's approval rules in the order they are evaluated. The first read of a catalog writes
        its default rules (those of its preset)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules",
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
        return decode_response(response, list[YggApprovalRule])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        approver: Approver | ApproverParam,
        reason: str,
        when: YggRuleCondition | YggRuleConditionParam,
        enabled: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggApprovalRule:
        """Add an approval rule to the catalog. Only a holder of `GroupUpdate` does, as for the settings."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RuleDraft(
                        approver=approver,
                        enabled=enabled,
                        reason=reason,
                        when=when,
                    ),
                    RuleDraft,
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
        return decode_response(response, YggApprovalRule)

    def evaluate(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        body: EvaluateRulesRequest | EvaluateRulesRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RulesEvaluation:
        """The approvals a version needs under the catalog's rules, with their reasons: a drafted Spec (a
        version card of the creation flow) or a Change, against the version its product's Production
        runs. `needed` empty: no approval needed. A read: nothing is written but a catalog's default
        rules on its first read."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/evaluate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(body, EvaluateRulesRequest),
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
        return decode_response(response, RulesEvaluation)

    def list_history(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RuleHistoryEntry]:
        """Who changed which approval rule, when, and from what: newest first, the last 200 changes."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/history",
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
        return decode_response(response, list[RuleHistoryEntry])

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        rule_id: UUID,
        *,
        approver: Approver | ApproverParam,
        reason: str,
        when: YggRuleCondition | YggRuleConditionParam,
        version: int,
        enabled: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> YggApprovalRule:
        """Replace an approval rule, as the caller saw it at `version`. A save that changes nothing keeps
        the version."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "rule_id": encode_path_param("rule_id", rule_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateRuleRequest(
                        approver=approver,
                        enabled=enabled,
                        reason=reason,
                        when=when,
                        version=version,
                    ),
                    UpdateRuleRequest,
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
        return decode_response(response, YggApprovalRule)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        rule_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete an approval rule; its history stays."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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


class YggdrasilApprovalRulesWithRawResponse:
    """The methods of :class:`YggdrasilApprovalRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilApprovalRules) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.evaluate = to_raw_response_wrapper(resource.evaluate)
        self.list_history = to_raw_response_wrapper(resource.list_history)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
