# this file is @generated
"""Yggdrasil settings API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiModel,
    CatalogSettings,
    Preset,
    PresetLiteral,
    RunLimits,
    SettingsHistoryEntry,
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
)

if t.TYPE_CHECKING:
    from ..models import (
        AiModelParam,
        RunLimitsParam,
    )


class AsyncYggdrasilSettings(ApiBaseAsync):
    """Yggdrasil settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilSettingsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogSettings:
        """The catalog's preset, AI model and run limits."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings",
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
        return decode_response(response, CatalogSettings)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        preset: Preset | PresetLiteral,
        forge_org: str | None | Unset = UNSET,
        model: AiModel | AiModelParam | None | Unset = UNSET,
        parallel_workers: bool | None | Unset = UNSET,
        run_limits: RunLimits | RunLimitsParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogSettings:
        """Save the preset, the AI model and the run limits of the catalog.

        Only a holder of `GroupUpdate` does: they choose the preset and the model, and
        the key behind it, that every writer of the catalog then spends. The model's key is a console
        secret named by id: it must exist, be org-scoped and `plaintext` (422 `model.secret_id: ...`
        otherwise), and no route ever returns its value. A new model's key is then shown to its
        provider once (a cheap authenticated read, never a generation): 422 `model.secret_id: the
        provider refused this key` when it refuses it; a provider that could not be asked does not
        stop the save, and `GET …/yggdrasil/readiness` says the key was not checked. A body without
        `model` removes the model.

        :param forge_org: The organization on the forge that holds its repositories.
        :param parallel_workers: Whether the Builder may split its work across parallel worker sub-agents. Absent until the catalog sets it, which is off: a model served one request at a time only queues them. Stored as NULL when unset and resolved ([`CatalogSettings::parallel_workers`]) when a run starts."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings",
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
                        CatalogSettings(
                            forge_org=None
                            if isinstance(forge_org, Unset)
                            else forge_org,
                            model=t.cast(
                                "AiModel | None",
                                None if isinstance(model, Unset) else model,
                            ),
                            parallel_workers=None
                            if isinstance(parallel_workers, Unset)
                            else parallel_workers,
                            preset=t.cast("Preset", preset),
                            run_limits=t.cast(
                                "RunLimits | None",
                                None if isinstance(run_limits, Unset) else run_limits,
                            ),
                        ),
                        forge_org=forge_org,
                        model=model,
                        parallel_workers=parallel_workers,
                        run_limits=run_limits,
                    ),
                    CatalogSettings,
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
        return decode_response(response, CatalogSettings)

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
    ) -> list[SettingsHistoryEntry]:
        """Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
        newest first, the last 100 saves."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings/history",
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
        return decode_response(response, list[SettingsHistoryEntry])


class AsyncYggdrasilSettingsWithRawResponse:
    """The methods of :class:`AsyncYggdrasilSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilSettings) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.list_history = async_to_raw_response_wrapper(resource.list_history)


class YggdrasilSettings(ApiBaseSync):
    """Yggdrasil settings API."""

    @property
    def with_raw_response(self) -> YggdrasilSettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilSettingsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogSettings:
        """The catalog's preset, AI model and run limits."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings",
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
        return decode_response(response, CatalogSettings)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        preset: Preset | PresetLiteral,
        forge_org: str | None | Unset = UNSET,
        model: AiModel | AiModelParam | None | Unset = UNSET,
        parallel_workers: bool | None | Unset = UNSET,
        run_limits: RunLimits | RunLimitsParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CatalogSettings:
        """Save the preset, the AI model and the run limits of the catalog.

        Only a holder of `GroupUpdate` does: they choose the preset and the model, and
        the key behind it, that every writer of the catalog then spends. The model's key is a console
        secret named by id: it must exist, be org-scoped and `plaintext` (422 `model.secret_id: ...`
        otherwise), and no route ever returns its value. A new model's key is then shown to its
        provider once (a cheap authenticated read, never a generation): 422 `model.secret_id: the
        provider refused this key` when it refuses it; a provider that could not be asked does not
        stop the save, and `GET …/yggdrasil/readiness` says the key was not checked. A body without
        `model` removes the model.

        :param forge_org: The organization on the forge that holds its repositories.
        :param parallel_workers: Whether the Builder may split its work across parallel worker sub-agents. Absent until the catalog sets it, which is off: a model served one request at a time only queues them. Stored as NULL when unset and resolved ([`CatalogSettings::parallel_workers`]) when a run starts."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings",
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
                        CatalogSettings(
                            forge_org=None
                            if isinstance(forge_org, Unset)
                            else forge_org,
                            model=t.cast(
                                "AiModel | None",
                                None if isinstance(model, Unset) else model,
                            ),
                            parallel_workers=None
                            if isinstance(parallel_workers, Unset)
                            else parallel_workers,
                            preset=t.cast("Preset", preset),
                            run_limits=t.cast(
                                "RunLimits | None",
                                None if isinstance(run_limits, Unset) else run_limits,
                            ),
                        ),
                        forge_org=forge_org,
                        model=model,
                        parallel_workers=parallel_workers,
                        run_limits=run_limits,
                    ),
                    CatalogSettings,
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
        return decode_response(response, CatalogSettings)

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
    ) -> list[SettingsHistoryEntry]:
        """Who changed the catalog's settings (the model, the preset, the minimum), when, and from what:
        newest first, the last 100 saves."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/settings/history",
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
        return decode_response(response, list[SettingsHistoryEntry])


class YggdrasilSettingsWithRawResponse:
    """The methods of :class:`YggdrasilSettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilSettings) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.list_history = to_raw_response_wrapper(resource.list_history)
