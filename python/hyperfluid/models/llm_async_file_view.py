# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .llm_async_file_purpose import LlmAsyncFilePurpose
    from .llm_async_file_state import LlmAsyncFileState


@dataclasses.dataclass(kw_only=True)
class LlmAsyncFileView(BaseModel):
    """A file of an organization: an uploaded batch input, or a batch's output or error file."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    api_key_id: UUID

    bytes_: int
    """Plaintext size; zero while the file is uploading."""

    created_at: datetime

    expires_at: datetime

    filename: str
    """Empty when `filename_sealed`."""

    id: UUID

    organization_id: UUID

    public_id: str
    """The id the public API shows: `file-<hex>`."""

    purpose: LlmAsyncFilePurpose

    site: str

    state: LlmAsyncFileState

    api_key_name: str | None = None

    deleted_at: datetime | None = None

    filename_sealed: bool | None = None
    """The name is sealed (a file that requires `hds`): only the gateway can open it, so `filename`
    is empty and the console shows it as protected."""

    job_id: UUID | None = None
    """Output and error files: the batch that wrote them."""

    line_count: int | None = None

    purged_at: datetime | None = None

    uploaded_at: datetime | None = None
