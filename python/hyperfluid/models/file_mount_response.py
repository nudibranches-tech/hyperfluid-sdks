# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .file_mount_source_response import FileMountSourceResponse


@dataclasses.dataclass(kw_only=True)
class FileMountResponse(BaseModel):
    """A file mounted in the app's container."""

    mount_path: str
    """Absolute filesystem path inside the container."""

    source: FileMountSourceResponse

    mode: str | None = None
    """Octal file mode, e.g. `"0644"`. Absent means the platform default will
    be used (`0644` for inline, `0400` for secret-backed)."""
