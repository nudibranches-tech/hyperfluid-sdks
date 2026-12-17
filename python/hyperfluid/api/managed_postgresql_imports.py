# this file is @generated
"""Managed postgresql imports API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AbortManagedPostgresqlImportUploadRequestBody,
    CompletedPartInfo,
    CompleteManagedPostgresqlImportUploadRequestBody,
    CreateManagedPostgresqlImportCrdRequestBody,
    ManagedPostgresqlImportCompression,
    ManagedPostgresqlImportCompressionLiteral,
    ManagedPostgresqlImportCrdResponse,
    ManagedPostgresqlImportFormat,
    ManagedPostgresqlImportFormatLiteral,
    ManagedPostgresqlImportLogsResponse,
    ManagedPostgresqlImportResponse,
    ManagedPostgresqlImportSort,
    ManagedPostgresqlImportSortLiteral,
    ManagedPostgresqlImportsPage,
    PrepareManagedPostgresqlImportUploadRequestBody,
    PrepareManagedPostgresqlImportUploadResponse,
    SortDir,
    SortDirLiteral,
    UploadManagedPostgresqlImportResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    UploadContent,
)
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
    from ..models import (
        CompletedPartInfoParam,
    )


class AsyncManagedPostgresqlImports(ApiBaseAsync):
    """Managed postgresql imports API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgresqlImportsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgresqlImportsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlImportResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlImportCrdResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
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

    async def list_logs(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportLogsResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs`.

        :param tail_lines: Number of trailing lines to return per container (default 500, at most 5000)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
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
        return decode_response(response, ManagedPostgresqlImportLogsResponse)

    def list_organization_managed_postgresql_imports(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        sort: ManagedPostgresqlImportSort
        | ManagedPostgresqlImportSortLiteral
        | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        ManagedPostgresqlImportResponse,
        AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
    ]:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports`: the first page, iterate it for every item.

        :param page: Zero-based page index.
        :param limit: Page size (max 50).
        :param sort: Column to order by. Absent keeps the default, newest import first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: int | None) -> ManagedPostgresqlImportsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "managed_postgresql_id": encode_path_param(
                            "managed_postgresql_id",
                            managed_postgresql_id,
                            "simple",
                            False,
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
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
            return decode_response(response, ManagedPostgresqlImportsPage)

        paging = PagePaging[
            ManagedPostgresqlImportsPage, ManagedPostgresqlImportResponse
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage._first(
                fetch, page, paging
            )
        )

    async def imports_abort_multipart_organization_managed_postgresql(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        object_key: str,
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart`.

        :param object_key: The `object_key` prepare-upload returned."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AbortManagedPostgresqlImportUploadRequestBody(
                        bucket_name=bucket_name,
                        object_key=object_key,
                        upload_id=upload_id,
                    ),
                    AbortManagedPostgresqlImportUploadRequestBody,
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

    async def complete_upload(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        object_key: str,
        parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam],
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart`.

        :param object_key: The `object_key` prepare-upload returned."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CompleteManagedPostgresqlImportUploadRequestBody(
                        bucket_name=bucket_name,
                        object_key=object_key,
                        parts=parts,
                        upload_id=upload_id,
                    ),
                    CompleteManagedPostgresqlImportUploadRequestBody,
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

    async def create_crd(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        format: ManagedPostgresqlImportFormat | ManagedPostgresqlImportFormatLiteral,
        managed_postgresql_user_id: UUID,
        object_key: str,
        compression: ManagedPostgresqlImportCompression
        | ManagedPostgresqlImportCompressionLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd`.

        :param bucket_name: Bucket the file was staged in (one of the instance's harbor's).
        :param managed_postgresql_user_id: The database user the import runs as. Must be a Ready `editor` of this instance: every object the import creates is owned by that role.
        :param object_key: The `object_key` prepare-upload returned."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlImportCrdRequestBody(
                        bucket_name=bucket_name,
                        compression=compression,
                        format=format,
                        managed_postgresql_user_id=managed_postgresql_user_id,
                        object_key=object_key,
                    ),
                    CreateManagedPostgresqlImportCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlImportResponse)

    async def imports_prepare_upload_organization_managed_postgresql(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        file_name: str,
        size_bytes: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrepareManagedPostgresqlImportUploadResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload`.

        :param bucket_name: One of the instance's harbor's buckets, where the file is staged.
        :param file_name: Name of the file being uploaded. Sanitised server-side: the returned `file_name` is what the object key actually carries.
        :param size_bytes: Exact size of the file in bytes (at most 2 GiB). Decides between a single PUT and a multipart upload."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PrepareManagedPostgresqlImportUploadRequestBody(
                        bucket_name=bucket_name,
                        file_name=file_name,
                        size_bytes=size_bytes,
                    ),
                    PrepareManagedPostgresqlImportUploadRequestBody,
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
        return decode_response(response, PrepareManagedPostgresqlImportUploadResponse)

    async def upload(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        body: UploadContent,
        *,
        bucket_name: str,
        file_name: str,
        size_bytes: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UploadManagedPostgresqlImportResponse:
        """`PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload`.

        :param bucket_name: One of the instance's harbor's buckets, where the file is staged.
        :param file_name: Name of the file being uploaded. Sanitised server-side: the returned `file_name` is what the object key actually carries.
        :param size_bytes: Exact size of the body in bytes (at most 2 GiB). A body that turns out longer or shorter is refused and nothing is kept."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "bucket_name": bucket_name,
                        "file_name": file_name,
                        "size_bytes": size_bytes,
                    },
                ),
                upload_body=body,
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
        return decode_response(response, UploadManagedPostgresqlImportResponse)


class AsyncManagedPostgresqlImportsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgresqlImports`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgresqlImports) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_organization_managed_postgresql_imports = (
            async_to_raw_response_wrapper(
                resource.list_organization_managed_postgresql_imports
            )
        )
        self.imports_abort_multipart_organization_managed_postgresql = (
            async_to_raw_response_wrapper(
                resource.imports_abort_multipart_organization_managed_postgresql
            )
        )
        self.complete_upload = async_to_raw_response_wrapper(resource.complete_upload)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.imports_prepare_upload_organization_managed_postgresql = (
            async_to_raw_response_wrapper(
                resource.imports_prepare_upload_organization_managed_postgresql
            )
        )
        self.upload = async_to_raw_response_wrapper(resource.upload)


class ManagedPostgresqlImports(ApiBaseSync):
    """Managed postgresql imports API."""

    @property
    def with_raw_response(self) -> ManagedPostgresqlImportsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgresqlImportsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlImportResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportCrdResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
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
        return decode_response(response, ManagedPostgresqlImportCrdResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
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

    def list_logs(
        self,
        organization_id: UUID,
        import_id: UUID,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportLogsResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs`.

        :param tail_lines: Number of trailing lines to return per container (default 500, at most 5000)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "import_id": encode_path_param(
                        "import_id", import_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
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
        return decode_response(response, ManagedPostgresqlImportLogsResponse)

    def list_organization_managed_postgresql_imports(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        sort: ManagedPostgresqlImportSort
        | ManagedPostgresqlImportSortLiteral
        | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports`: the first page, iterate it for every item.

        :param page: Zero-based page index.
        :param limit: Page size (max 50).
        :param sort: Column to order by. Absent keeps the default, newest import first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: int | None) -> ManagedPostgresqlImportsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                        "managed_postgresql_id": encode_path_param(
                            "managed_postgresql_id",
                            managed_postgresql_id,
                            "simple",
                            False,
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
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
            return decode_response(response, ManagedPostgresqlImportsPage)

        paging = PagePaging[
            ManagedPostgresqlImportsPage, ManagedPostgresqlImportResponse
        ](
            items=lambda body: body.data,
            first_page=0,
        )
        return (
            ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage._first(
                fetch, page, paging
            )
        )

    def imports_abort_multipart_organization_managed_postgresql(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        object_key: str,
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart`.

        :param object_key: The `object_key` prepare-upload returned."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AbortManagedPostgresqlImportUploadRequestBody(
                        bucket_name=bucket_name,
                        object_key=object_key,
                        upload_id=upload_id,
                    ),
                    AbortManagedPostgresqlImportUploadRequestBody,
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

    def complete_upload(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        object_key: str,
        parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam],
        upload_id: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart`.

        :param object_key: The `object_key` prepare-upload returned."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CompleteManagedPostgresqlImportUploadRequestBody(
                        bucket_name=bucket_name,
                        object_key=object_key,
                        parts=parts,
                        upload_id=upload_id,
                    ),
                    CompleteManagedPostgresqlImportUploadRequestBody,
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

    def create_crd(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        format: ManagedPostgresqlImportFormat | ManagedPostgresqlImportFormatLiteral,
        managed_postgresql_user_id: UUID,
        object_key: str,
        compression: ManagedPostgresqlImportCompression
        | ManagedPostgresqlImportCompressionLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlImportResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd`.

        :param bucket_name: Bucket the file was staged in (one of the instance's harbor's).
        :param managed_postgresql_user_id: The database user the import runs as. Must be a Ready `editor` of this instance: every object the import creates is owned by that role.
        :param object_key: The `object_key` prepare-upload returned."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlImportCrdRequestBody(
                        bucket_name=bucket_name,
                        compression=compression,
                        format=format,
                        managed_postgresql_user_id=managed_postgresql_user_id,
                        object_key=object_key,
                    ),
                    CreateManagedPostgresqlImportCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlImportResponse)

    def imports_prepare_upload_organization_managed_postgresql(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        *,
        bucket_name: str,
        file_name: str,
        size_bytes: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrepareManagedPostgresqlImportUploadResponse:
        """`POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload`.

        :param bucket_name: One of the instance's harbor's buckets, where the file is staged.
        :param file_name: Name of the file being uploaded. Sanitised server-side: the returned `file_name` is what the object key actually carries.
        :param size_bytes: Exact size of the file in bytes (at most 2 GiB). Decides between a single PUT and a multipart upload."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PrepareManagedPostgresqlImportUploadRequestBody(
                        bucket_name=bucket_name,
                        file_name=file_name,
                        size_bytes=size_bytes,
                    ),
                    PrepareManagedPostgresqlImportUploadRequestBody,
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
        return decode_response(response, PrepareManagedPostgresqlImportUploadResponse)

    def upload(
        self,
        organization_id: UUID,
        managed_postgresql_id: UUID,
        body: UploadContent,
        *,
        bucket_name: str,
        file_name: str,
        size_bytes: int,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UploadManagedPostgresqlImportResponse:
        """`PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload`.

        :param bucket_name: One of the instance's harbor's buckets, where the file is staged.
        :param file_name: Name of the file being uploaded. Sanitised server-side: the returned `file_name` is what the object key actually carries.
        :param size_bytes: Exact size of the body in bytes (at most 2 GiB). A body that turns out longer or shorter is refused and nothing is kept."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "managed_postgresql_id": encode_path_param(
                        "managed_postgresql_id", managed_postgresql_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "bucket_name": bucket_name,
                        "file_name": file_name,
                        "size_bytes": size_bytes,
                    },
                ),
                upload_body=body,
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
        return decode_response(response, UploadManagedPostgresqlImportResponse)


class ManagedPostgresqlImportsWithRawResponse:
    """The methods of :class:`ManagedPostgresqlImports`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgresqlImports) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_organization_managed_postgresql_imports = to_raw_response_wrapper(
            resource.list_organization_managed_postgresql_imports
        )
        self.imports_abort_multipart_organization_managed_postgresql = (
            to_raw_response_wrapper(
                resource.imports_abort_multipart_organization_managed_postgresql
            )
        )
        self.complete_upload = to_raw_response_wrapper(resource.complete_upload)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.imports_prepare_upload_organization_managed_postgresql = (
            to_raw_response_wrapper(
                resource.imports_prepare_upload_organization_managed_postgresql
            )
        )
        self.upload = to_raw_response_wrapper(resource.upload)
