# this file is @generated
"""Access requests approval rules API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ApplyApprovalPresetResponse,
    ApprovalRuleHistoryEntry,
    ApprovalRulesResponse,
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


class AsyncAccessRequestsApprovalRules(ApiBaseAsync):
    """Access requests approval rules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAccessRequestsApprovalRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccessRequestsApprovalRulesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApprovalRulesResponse:
        """How many approvers each kind of request needs in this organization.

        A rule never set reads as the built-in count of 1 with `is_default` set."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/approval-rules",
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
        return decode_response(response, ApprovalRulesResponse)

    async def list_history(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ApprovalRuleHistoryEntry]:
        """The applied changes of the organization's approval rules, newest first.

        Each entry says the rule, its count before and after, when it was applied
        and how many approvals the change carried. Who asked and who approved are
        named, without an address, only for a caller who holds `organization:update`
        or `request:audit`; for anyone else those fields are absent. A service
        account is refused."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/approval-rules/history",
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
        return decode_response(response, list[ApprovalRuleHistoryEntry])

    async def preset(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApplyApprovalPresetResponse:
        """Proposes the recommended approval preset: one `approval_rule_change` request
        per rule whose count differs. Each is decided like any other request."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/approval-rules/preset",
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
        return decode_response(response, ApplyApprovalPresetResponse)


class AsyncAccessRequestsApprovalRulesWithRawResponse:
    """The methods of :class:`AsyncAccessRequestsApprovalRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccessRequestsApprovalRules) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_history = async_to_raw_response_wrapper(resource.list_history)
        self.preset = async_to_raw_response_wrapper(resource.preset)


class AccessRequestsApprovalRules(ApiBaseSync):
    """Access requests approval rules API."""

    @property
    def with_raw_response(self) -> AccessRequestsApprovalRulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AccessRequestsApprovalRulesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApprovalRulesResponse:
        """How many approvers each kind of request needs in this organization.

        A rule never set reads as the built-in count of 1 with `is_default` set."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/approval-rules",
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
        return decode_response(response, ApprovalRulesResponse)

    def list_history(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[ApprovalRuleHistoryEntry]:
        """The applied changes of the organization's approval rules, newest first.

        Each entry says the rule, its count before and after, when it was applied
        and how many approvals the change carried. Who asked and who approved are
        named, without an address, only for a caller who holds `organization:update`
        or `request:audit`; for anyone else those fields are absent. A service
        account is refused."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/approval-rules/history",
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
        return decode_response(response, list[ApprovalRuleHistoryEntry])

    def preset(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ApplyApprovalPresetResponse:
        """Proposes the recommended approval preset: one `approval_rule_change` request
        per rule whose count differs. Each is decided like any other request."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/approval-rules/preset",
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
        return decode_response(response, ApplyApprovalPresetResponse)


class AccessRequestsApprovalRulesWithRawResponse:
    """The methods of :class:`AccessRequestsApprovalRules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AccessRequestsApprovalRules) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_history = to_raw_response_wrapper(resource.list_history)
        self.preset = to_raw_response_wrapper(resource.preset)
