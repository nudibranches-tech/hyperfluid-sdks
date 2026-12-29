# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_async_job_kind import LlmAsyncJobKind
    from .llm_async_job_state import LlmAsyncJobState
    from .llm_async_run_window import LlmAsyncRunWindow
    from .validation_error import ValidationError


@dataclasses.dataclass(kw_only=True)
class LlmAsyncJobView(BaseModel):
    """A batch or an async request of an organization."""

    api_key_id: UUID

    cancelled_items: int

    completed_items: int

    completion_window_secs: int

    created_at: datetime

    data_tags: list[str]

    endpoint: str
    """Registry path without the leading slash, for example `v1/chat/completions`."""

    expired_items: int

    expires_at: datetime

    failed_items: int

    id: UUID

    input_tokens: int

    kind: LlmAsyncJobKind

    organization_id: UUID

    output_tokens: int

    public_id: str
    """The id the public API shows: `batch_<hex>` or `async_<hex>`."""

    required_certifications: list[str]

    run_window: LlmAsyncRunWindow

    site: str

    state: LlmAsyncJobState

    total_items: int

    validation_errors: list[ValidationError]
    """At most 100 file-level or line-level errors of a rejected batch; `line` is 0-based."""

    api_key_name: str | None = None
    """The key's name; absent once the key is deleted."""

    cancel_requested_at: datetime | None = None

    error_code: str | None = None
    """Job-level failure code (`invalid_batch_file`, `validation_failed`, ...)."""

    error_file_id: UUID | None = None

    finalizing_at: datetime | None = None

    finished_at: datetime | None = None

    in_progress_at: datetime | None = None

    input_file_id: UUID | None = None

    metadata: dict[str, t.Any] | None = None
    """The batch's `metadata`: at most 16 string pairs."""

    metadata_sealed: bool | None = None
    """The metadata is sealed (a job that requires `hds`): only the gateway can open it, so
    `metadata` is absent and the console shows it as protected."""

    output_file_id: UUID | None = None

    purge_after: datetime | None = None
    """When the content is deleted from the payload store."""

    purged_at: datetime | None = None
    """Set once the content is gone; the row stays as metadata until the retention ends."""

    terminal_state: LlmAsyncJobState | None = None

    validated_at: datetime | None = None
    """When a batch passed validation and was queued. Absent for an async request (never
    validated), a batch still validating or rejected, and batches validated before the
    console recorded it."""
