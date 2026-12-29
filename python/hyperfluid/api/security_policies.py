# this file is @generated
"""Security policies API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    OrgSecurityPoliciesResponse,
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
from .security_policies_inference_rules import (
    AsyncSecurityPoliciesInferenceRules,
    AsyncSecurityPoliciesInferenceRulesWithRawResponse,
    SecurityPoliciesInferenceRules,
    SecurityPoliciesInferenceRulesWithRawResponse,
)


class AsyncSecurityPolicies(ApiBaseAsync):
    """Security policies API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSecurityPoliciesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSecurityPoliciesWithRawResponse(self)

    @functools.cached_property
    def inference_rules(self) -> AsyncSecurityPoliciesInferenceRules:
        """The inference rules API."""
        return AsyncSecurityPoliciesInferenceRules(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgSecurityPoliciesResponse:
        """Effective security policies for the organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/security-policies",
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
        return decode_response(response, OrgSecurityPoliciesResponse)


class AsyncSecurityPoliciesWithRawResponse:
    """The methods of :class:`AsyncSecurityPolicies`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSecurityPolicies) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)

    @property
    def inference_rules(self) -> AsyncSecurityPoliciesInferenceRulesWithRawResponse:
        """The inference rules API."""
        return AsyncSecurityPoliciesInferenceRulesWithRawResponse(
            self._resource.inference_rules
        )


class SecurityPolicies(ApiBaseSync):
    """Security policies API."""

    @property
    def with_raw_response(self) -> SecurityPoliciesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SecurityPoliciesWithRawResponse(self)

    @functools.cached_property
    def inference_rules(self) -> SecurityPoliciesInferenceRules:
        """The inference rules API."""
        return SecurityPoliciesInferenceRules(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgSecurityPoliciesResponse:
        """Effective security policies for the organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/security-policies",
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
        return decode_response(response, OrgSecurityPoliciesResponse)


class SecurityPoliciesWithRawResponse:
    """The methods of :class:`SecurityPolicies`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SecurityPolicies) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)

    @property
    def inference_rules(self) -> SecurityPoliciesInferenceRulesWithRawResponse:
        """The inference rules API."""
        return SecurityPoliciesInferenceRulesWithRawResponse(
            self._resource.inference_rules
        )
