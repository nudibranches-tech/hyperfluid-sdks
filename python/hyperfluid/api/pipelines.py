# this file is @generated
"""Pipelines API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    CountRefRequest,
    CreatePipelineRequestV2,
    CreateRefRequest,
    OffPeakMode,
    OffPeakModeLiteral,
    PipelineDetailResponse,
    PipelineEditableConfig,
    PipelineResponseData,
    PipelineSort,
    PipelineSortLiteral,
    PipelinesPage,
    PipelineStatusFilter,
    PipelineStatusFilterLiteral,
    Ref,
    RefreshCredentialsSummary,
    RefStatus,
    RefStatusLiteral,
    SecretRef,
    SetPipelineEgressRequest,
    SetPipelineOffPeakRequest,
    SortDir,
    SortDirLiteral,
    TestImapConnectionRequest,
    TestImapConnectionResponse,
    TestS3ConnectionRequest,
    TestS3ConnectionResponse,
    TriggerAt,
    TriggerAtLiteral,
    UpdatePipelineConfigRequest,
    UpdatePipelineRequest,
    UpdateRefRequest,
    WorkloadEgress,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncPipelinesListPage,
    PipelinesListPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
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
from .pipelines_runs import (
    AsyncPipelinesRuns,
    AsyncPipelinesRunsWithRawResponse,
    PipelinesRuns,
    PipelinesRunsWithRawResponse,
)
from .pipelines_stats_api import (
    AsyncPipelinesStatsApi,
    AsyncPipelinesStatsApiWithRawResponse,
    PipelinesStatsApi,
    PipelinesStatsApiWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        CreatePipelineRequestV2Param,
        CreateRefRequestParam,
        SecretRefParam,
        UpdatePipelineConfigRequestParam,
        UpdateRefRequestParam,
        WorkloadEgressParam,
    )


class AsyncPipelines(ApiBaseAsync):
    """Pipelines API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncPipelinesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPipelinesWithRawResponse(self)

    @functools.cached_property
    def runs(self) -> AsyncPipelinesRuns:
        """The runs API."""
        return AsyncPipelinesRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def stats(self) -> AsyncPipelinesStatsApi:
        """The stats API."""
        return AsyncPipelinesStatsApi(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        name: str | None = None,
        status: PipelineStatusFilter | PipelineStatusFilterLiteral | None = None,
        harbor_id: UUID | None = None,
        sort: PipelineSort | PipelineSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[PipelineResponseData, AsyncPipelinesListPage]:
        """`GET /api/v1/organizations/{organization_id}/pipelines`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent or omitted defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the pipeline name. Absent matches every name.
        :param name: Exact, case-sensitive match on the pipeline name. Pipelines of two harbors may share a name: add `harbor_id` to name one of them. Absent matches every name.
        :param status: Filter by suspend state. Absent behaves like `all`.
        :param harbor_id: Restrict to one harbor of this organization (exact match). Absent matches every pipeline in the org. The request is authorized against this harbor when it is given and against the whole organization when it is not, so a grant scoped to one harbor admits only a request that names that harbor.
        :param sort: Column to order by. Absent keeps the default, newest pipeline first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: int | None) -> PipelinesPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/pipelines",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "name": name,
                            "status": status,
                            "harbor_id": harbor_id,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, PipelinesPage)

        paging = PagePaging[PipelinesPage, PipelineResponseData](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncPipelinesListPage._first(fetch, page, paging)
        )

    async def test_imap_connection(
        self,
        organization_id: UUID,
        *,
        folder: str,
        host: str,
        port: int,
        username: str,
        ca_cert: str | None | Unset = UNSET,
        password: str | None | Unset = UNSET,
        password_secret_id: UUID | None | Unset = UNSET,
        use_tls: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestImapConnectionResponse:
        """`POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection`.

        :param password: The mailbox password, as a literal.
        :param password_secret_id: A `plaintext` Passe-Partout secret in **this** organization holding the password."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/test-imap-connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestImapConnectionRequest(
                        ca_cert=ca_cert,
                        folder=folder,
                        host=host,
                        password=password,
                        password_secret_id=password_secret_id,
                        port=port,
                        use_tls=use_tls,
                        username=username,
                    ),
                    TestImapConnectionRequest,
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
        return decode_response(response, TestImapConnectionResponse)

    async def test_s3_connection(
        self,
        organization_id: UUID,
        *,
        bucket_name: str,
        credentials_secret: SecretRef | SecretRefParam,
        endpoint: str,
        path_style: bool | None | Unset = UNSET,
        region: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestS3ConnectionResponse:
        """`POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection`.

        :param bucket_name: Bucket name on the external server.
        :param endpoint: Base URL of the S3 API, for example `https://s3.example.com`. `https` only unless the console allows insecure endpoints; never a host inside the cluster, a loopback or a link-local address.
        :param path_style: Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`. Defaults to `true`.
        :param region: SigV4 signing region. Defaults to `us-east-1`.
        :param prefix: Prefix to list under. The probe asks for one key at most."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/test-s3-connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestS3ConnectionRequest(
                        bucket_name=bucket_name,
                        credentials_secret=credentials_secret,
                        endpoint=endpoint,
                        path_style=path_style,
                        region=region,
                        prefix=prefix,
                    ),
                    TestS3ConnectionRequest,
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
        return decode_response(response, TestS3ConnectionResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineDetailResponse:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, PipelineDetailResponse)

    async def delete(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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

    async def update(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        suspend: bool,
        max_duration_minutes: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.

        :param max_duration_minutes: Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand the budget back to the schedule — three times its interval, clamped into 15 minutes ..= 6 hours.
        :param suspend: When true the underlying CronJob is suspended (no new runs will be scheduled)."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdatePipelineRequest(
                        max_duration_minutes=max_duration_minutes,
                        suspend=suspend,
                    ),
                    UpdatePipelineRequest,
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

    async def retrieve_config(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineEditableConfig:
        """The settings of a pipeline as its edit form reads them, rebuilt from its
        stored definition. A key stored inline is never returned: its field is
        listed in `literal_credentials`, and an edit leaving it blank keeps it."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, PipelineEditableConfig)

    async def update_config(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        body: UpdatePipelineConfigRequest | UpdatePipelineConfigRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Update a pipeline's settings without recreating it: every setting it was
        created with, or only its schedule. See `UpdatePipelineConfigRequest`'s own
        doc comment for what stays fixed (name, environment, schedule kind)."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(body, UpdatePipelineConfigRequest),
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

    async def update_egress(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in progress."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetPipelineEgressRequest(
                        egress=egress,
                    ),
                    SetPipelineEgressRequest,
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

    async def update_off_peak(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        off_peak: OffPeakMode | OffPeakModeLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Restrict a pipeline to the platform's off-peak windows, or lift the
        restriction.

        A separate route rather than a field of the pipeline PATCH: that body is
        applied as stated, so an omitted field there means "automatic", and a
        client that only suspends a pipeline must not clear this setting."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/off-peak",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetPipelineOffPeakRequest(
                        off_peak=off_peak,
                    ),
                    SetPipelineOffPeakRequest,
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

    async def refresh_credentials(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RefreshCredentialsSummary:
        """Refresh the S3 credentials of every S3 connection of a pipeline. `409` while
        the pipeline has a run in progress.

        Call it when the storage credentials of the organization changed, so that the scheduled runs use
        the new ones."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refresh-credentials",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, RefreshCredentialsSummary)

    async def count_pipeline_refs(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        status: RefStatus | RefStatusLiteral | None = None,
        key: str | None = None,
        locked: bool | None = None,
        updated_at_before: datetime | None = None,
        updated_at_after: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "status": status,
                        "key": key,
                        "locked": locked,
                        "updated_at_before": updated_at_before,
                        "updated_at_after": updated_at_after,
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
        return response.text

    async def resume(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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

    async def suspend(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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

    async def trigger(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        at: TriggerAt | TriggerAtLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger`.

        :param at: `now` (the default) starts the run at once; `offpeak` starts it at the beginning of the next off-peak window, or at once when a window is open or the platform has no off-peak calendar in force."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "at": at,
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

    async def count_refs(
        self,
        *,
        key: str | None | Unset = UNSET,
        locked: bool | None | Unset = UNSET,
        pipeline_id: UUID | None | Unset = UNSET,
        status: RefStatus | RefStatusLiteral | None | Unset = UNSET,
        updated_at_after: datetime | None | Unset = UNSET,
        updated_at_before: datetime | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`POST /api/v1/refs/count`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/refs/count",
                json_body=to_json_value(
                    CountRefRequest(
                        key=key,
                        locked=locked,
                        pipeline_id=pipeline_id,
                        status=status,
                        updated_at_after=updated_at_after,
                        updated_at_before=updated_at_before,
                    ),
                    CountRefRequest,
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
        return response.text

    async def list_refs_list(
        self,
        *,
        pipeline_id: UUID | None = None,
        pipeline_checksum: str | None = None,
        status: RefStatus | RefStatusLiteral | None = None,
        key: str | None = None,
        updated_at_before: datetime | None = None,
        updated_at_after: datetime | None = None,
        lock: bool | None = None,
        locked_by: UUID | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Ref]:
        """`GET /api/v1/refs/list`.

        :param lock: Whether to lock the references listed"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/refs/list",
                query_params=serialize_query_params(
                    {
                        "pipeline_id": pipeline_id,
                        "pipeline_checksum": pipeline_checksum,
                        "status": status,
                        "key": key,
                        "updated_at_before": updated_at_before,
                        "updated_at_after": updated_at_after,
                        "lock": lock,
                        "locked_by": locked_by,
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[Ref])

    async def create_many_refs(
        self,
        body: t.Sequence[CreateRefRequest | CreateRefRequestParam],
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Ref]:
        """Registers refs in bulk, each with the status its entry names (absent means
        `pending`).

        Insert-only: a `(pipeline_id, pipeline_checksum, key)` that already exists keeps
        the status it has and is NOT returned, so the reply is the rows actually created
        and a `200 []` means every key was already there. This route cannot promote an
        existing ref."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/refs/many",
                json_body=to_json_value(body, list[CreateRefRequest]),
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
        return decode_response(response, list[Ref])

    async def update_ref(
        self,
        key: str,
        body: UpdateRefRequest | UpdateRefRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Ref:
        """`PUT /api/v1/refs/{key}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/refs/{key}",
                path_params={
                    "key": key,
                },
                json_body=to_json_value(body, UpdateRefRequest),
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
        return decode_response(response, Ref)

    async def create(
        self,
        body: CreatePipelineRequestV2 | CreatePipelineRequestV2Param,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineResponseData:
        """Create a pipeline. The configuration is a union discriminated by pipeline type."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v2/pipelines",
                json_body=to_json_value(body, CreatePipelineRequestV2),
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
        return decode_response(response, PipelineResponseData)


class AsyncPipelinesWithRawResponse:
    """The methods of :class:`AsyncPipelines`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPipelines) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.test_imap_connection = async_to_raw_response_wrapper(
            resource.test_imap_connection
        )
        self.test_s3_connection = async_to_raw_response_wrapper(
            resource.test_s3_connection
        )
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_config = async_to_raw_response_wrapper(resource.retrieve_config)
        self.update_config = async_to_raw_response_wrapper(resource.update_config)
        self.update_egress = async_to_raw_response_wrapper(resource.update_egress)
        self.update_off_peak = async_to_raw_response_wrapper(resource.update_off_peak)
        self.refresh_credentials = async_to_raw_response_wrapper(
            resource.refresh_credentials
        )
        self.count_pipeline_refs = async_to_raw_response_wrapper(
            resource.count_pipeline_refs
        )
        self.resume = async_to_raw_response_wrapper(resource.resume)
        self.suspend = async_to_raw_response_wrapper(resource.suspend)
        self.trigger = async_to_raw_response_wrapper(resource.trigger)
        self.count_refs = async_to_raw_response_wrapper(resource.count_refs)
        self.list_refs_list = async_to_raw_response_wrapper(resource.list_refs_list)
        self.create_many_refs = async_to_raw_response_wrapper(resource.create_many_refs)
        self.update_ref = async_to_raw_response_wrapper(resource.update_ref)
        self.create = async_to_raw_response_wrapper(resource.create)

    @property
    def runs(self) -> AsyncPipelinesRunsWithRawResponse:
        """The runs API."""
        return AsyncPipelinesRunsWithRawResponse(self._resource.runs)

    @property
    def stats(self) -> AsyncPipelinesStatsApiWithRawResponse:
        """The stats API."""
        return AsyncPipelinesStatsApiWithRawResponse(self._resource.stats)


class Pipelines(ApiBaseSync):
    """Pipelines API."""

    @property
    def with_raw_response(self) -> PipelinesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PipelinesWithRawResponse(self)

    @functools.cached_property
    def runs(self) -> PipelinesRuns:
        """The runs API."""
        return PipelinesRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def stats(self) -> PipelinesStatsApi:
        """The stats API."""
        return PipelinesStatsApi(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        name: str | None = None,
        status: PipelineStatusFilter | PipelineStatusFilterLiteral | None = None,
        harbor_id: UUID | None = None,
        sort: PipelineSort | PipelineSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelinesListPage:
        """`GET /api/v1/organizations/{organization_id}/pipelines`: the first page, iterate it for every item.

        :param page: Zero-based page index. Absent or omitted defaults to the first page.
        :param limit: Page size, clamped to `[1, 200]`. Absent defaults to 50.
        :param search: Case-insensitive substring match on the pipeline name. Absent matches every name.
        :param name: Exact, case-sensitive match on the pipeline name. Pipelines of two harbors may share a name: add `harbor_id` to name one of them. Absent matches every name.
        :param status: Filter by suspend state. Absent behaves like `all`.
        :param harbor_id: Restrict to one harbor of this organization (exact match). Absent matches every pipeline in the org. The request is authorized against this harbor when it is given and against the whole organization when it is not, so a grant scoped to one harbor admits only a request that names that harbor.
        :param sort: Column to order by. Absent keeps the default, newest pipeline first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: int | None) -> PipelinesPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/pipelines",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "name": name,
                            "status": status,
                            "harbor_id": harbor_id,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, PipelinesPage)

        paging = PagePaging[PipelinesPage, PipelineResponseData](
            items=lambda body: body.data,
            first_page=0,
        )
        return PipelinesListPage._first(fetch, page, paging)

    def test_imap_connection(
        self,
        organization_id: UUID,
        *,
        folder: str,
        host: str,
        port: int,
        username: str,
        ca_cert: str | None | Unset = UNSET,
        password: str | None | Unset = UNSET,
        password_secret_id: UUID | None | Unset = UNSET,
        use_tls: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestImapConnectionResponse:
        """`POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection`.

        :param password: The mailbox password, as a literal.
        :param password_secret_id: A `plaintext` Passe-Partout secret in **this** organization holding the password."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/test-imap-connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestImapConnectionRequest(
                        ca_cert=ca_cert,
                        folder=folder,
                        host=host,
                        password=password,
                        password_secret_id=password_secret_id,
                        port=port,
                        use_tls=use_tls,
                        username=username,
                    ),
                    TestImapConnectionRequest,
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
        return decode_response(response, TestImapConnectionResponse)

    def test_s3_connection(
        self,
        organization_id: UUID,
        *,
        bucket_name: str,
        credentials_secret: SecretRef | SecretRefParam,
        endpoint: str,
        path_style: bool | None | Unset = UNSET,
        region: str | None | Unset = UNSET,
        prefix: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TestS3ConnectionResponse:
        """`POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection`.

        :param bucket_name: Bucket name on the external server.
        :param endpoint: Base URL of the S3 API, for example `https://s3.example.com`. `https` only unless the console allows insecure endpoints; never a host inside the cluster, a loopback or a link-local address.
        :param path_style: Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`. Defaults to `true`.
        :param region: SigV4 signing region. Defaults to `us-east-1`.
        :param prefix: Prefix to list under. The probe asks for one key at most."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/test-s3-connection",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TestS3ConnectionRequest(
                        bucket_name=bucket_name,
                        credentials_secret=credentials_secret,
                        endpoint=endpoint,
                        path_style=path_style,
                        region=region,
                        prefix=prefix,
                    ),
                    TestS3ConnectionRequest,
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
        return decode_response(response, TestS3ConnectionResponse)

    def retrieve(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineDetailResponse:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, PipelineDetailResponse)

    def delete(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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

    def update(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        suspend: bool,
        max_duration_minutes: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.

        :param max_duration_minutes: Wall-clock budget for one run, in minutes (1..=1440), or `null` to hand the budget back to the schedule — three times its interval, clamped into 15 minutes ..= 6 hours.
        :param suspend: When true the underlying CronJob is suspended (no new runs will be scheduled)."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdatePipelineRequest(
                        max_duration_minutes=max_duration_minutes,
                        suspend=suspend,
                    ),
                    UpdatePipelineRequest,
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

    def retrieve_config(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineEditableConfig:
        """The settings of a pipeline as its edit form reads them, rebuilt from its
        stored definition. A key stored inline is never returned: its field is
        listed in `literal_credentials`, and an edit leaving it blank keeps it."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, PipelineEditableConfig)

    def update_config(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        body: UpdatePipelineConfigRequest | UpdatePipelineConfigRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Update a pipeline's settings without recreating it: every setting it was
        created with, or only its schedule. See `UpdatePipelineConfigRequest`'s own
        doc comment for what stays fixed (name, environment, schedule kind)."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(body, UpdatePipelineConfigRequest),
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

    def update_egress(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in progress."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetPipelineEgressRequest(
                        egress=egress,
                    ),
                    SetPipelineEgressRequest,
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

    def update_off_peak(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        off_peak: OffPeakMode | OffPeakModeLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Restrict a pipeline to the platform's off-peak windows, or lift the
        restriction.

        A separate route rather than a field of the pipeline PATCH: that body is
        applied as stated, so an omitted field there means "automatic", and a
        client that only suspends a pipeline must not clear this setting."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/off-peak",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetPipelineOffPeakRequest(
                        off_peak=off_peak,
                    ),
                    SetPipelineOffPeakRequest,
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

    def refresh_credentials(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RefreshCredentialsSummary:
        """Refresh the S3 credentials of every S3 connection of a pipeline. `409` while
        the pipeline has a run in progress.

        Call it when the storage credentials of the organization changed, so that the scheduled runs use
        the new ones."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refresh-credentials",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, RefreshCredentialsSummary)

    def count_pipeline_refs(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        status: RefStatus | RefStatusLiteral | None = None,
        key: str | None = None,
        locked: bool | None = None,
        updated_at_before: datetime | None = None,
        updated_at_after: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "status": status,
                        "key": key,
                        "locked": locked,
                        "updated_at_before": updated_at_before,
                        "updated_at_after": updated_at_after,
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
        return response.text

    def resume(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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

    def suspend(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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

    def trigger(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        at: TriggerAt | TriggerAtLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger`.

        :param at: `now` (the default) starts the run at once; `offpeak` starts it at the beginning of the next off-peak window, or at once when a window is open or the platform has no off-peak calendar in force."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "at": at,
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

    def count_refs(
        self,
        *,
        key: str | None | Unset = UNSET,
        locked: bool | None | Unset = UNSET,
        pipeline_id: UUID | None | Unset = UNSET,
        status: RefStatus | RefStatusLiteral | None | Unset = UNSET,
        updated_at_after: datetime | None | Unset = UNSET,
        updated_at_before: datetime | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> str:
        """`POST /api/v1/refs/count`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/refs/count",
                json_body=to_json_value(
                    CountRefRequest(
                        key=key,
                        locked=locked,
                        pipeline_id=pipeline_id,
                        status=status,
                        updated_at_after=updated_at_after,
                        updated_at_before=updated_at_before,
                    ),
                    CountRefRequest,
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
        return response.text

    def list_refs_list(
        self,
        *,
        pipeline_id: UUID | None = None,
        pipeline_checksum: str | None = None,
        status: RefStatus | RefStatusLiteral | None = None,
        key: str | None = None,
        updated_at_before: datetime | None = None,
        updated_at_after: datetime | None = None,
        lock: bool | None = None,
        locked_by: UUID | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Ref]:
        """`GET /api/v1/refs/list`.

        :param lock: Whether to lock the references listed"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/refs/list",
                query_params=serialize_query_params(
                    {
                        "pipeline_id": pipeline_id,
                        "pipeline_checksum": pipeline_checksum,
                        "status": status,
                        "key": key,
                        "updated_at_before": updated_at_before,
                        "updated_at_after": updated_at_after,
                        "lock": lock,
                        "locked_by": locked_by,
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[Ref])

    def create_many_refs(
        self,
        body: t.Sequence[CreateRefRequest | CreateRefRequestParam],
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Ref]:
        """Registers refs in bulk, each with the status its entry names (absent means
        `pending`).

        Insert-only: a `(pipeline_id, pipeline_checksum, key)` that already exists keeps
        the status it has and is NOT returned, so the reply is the rows actually created
        and a `200 []` means every key was already there. This route cannot promote an
        existing ref."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/refs/many",
                json_body=to_json_value(body, list[CreateRefRequest]),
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
        return decode_response(response, list[Ref])

    def update_ref(
        self,
        key: str,
        body: UpdateRefRequest | UpdateRefRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Ref:
        """`PUT /api/v1/refs/{key}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/refs/{key}",
                path_params={
                    "key": key,
                },
                json_body=to_json_value(body, UpdateRefRequest),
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
        return decode_response(response, Ref)

    def create(
        self,
        body: CreatePipelineRequestV2 | CreatePipelineRequestV2Param,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PipelineResponseData:
        """Create a pipeline. The configuration is a union discriminated by pipeline type."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v2/pipelines",
                json_body=to_json_value(body, CreatePipelineRequestV2),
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
        return decode_response(response, PipelineResponseData)


class PipelinesWithRawResponse:
    """The methods of :class:`Pipelines`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Pipelines) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.test_imap_connection = to_raw_response_wrapper(
            resource.test_imap_connection
        )
        self.test_s3_connection = to_raw_response_wrapper(resource.test_s3_connection)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_config = to_raw_response_wrapper(resource.retrieve_config)
        self.update_config = to_raw_response_wrapper(resource.update_config)
        self.update_egress = to_raw_response_wrapper(resource.update_egress)
        self.update_off_peak = to_raw_response_wrapper(resource.update_off_peak)
        self.refresh_credentials = to_raw_response_wrapper(resource.refresh_credentials)
        self.count_pipeline_refs = to_raw_response_wrapper(resource.count_pipeline_refs)
        self.resume = to_raw_response_wrapper(resource.resume)
        self.suspend = to_raw_response_wrapper(resource.suspend)
        self.trigger = to_raw_response_wrapper(resource.trigger)
        self.count_refs = to_raw_response_wrapper(resource.count_refs)
        self.list_refs_list = to_raw_response_wrapper(resource.list_refs_list)
        self.create_many_refs = to_raw_response_wrapper(resource.create_many_refs)
        self.update_ref = to_raw_response_wrapper(resource.update_ref)
        self.create = to_raw_response_wrapper(resource.create)

    @property
    def runs(self) -> PipelinesRunsWithRawResponse:
        """The runs API."""
        return PipelinesRunsWithRawResponse(self._resource.runs)

    @property
    def stats(self) -> PipelinesStatsApiWithRawResponse:
        """The stats API."""
        return PipelinesStatsApiWithRawResponse(self._resource.stats)
