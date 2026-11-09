# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .file_mount_source_input import FileMountSourceInput, FileMountSourceInputParam


@dataclasses.dataclass(kw_only=True)
class FileMountInput(BaseModel):
    """The `FileMountInput` object."""

    mount_path: str
    """Absolute filesystem path inside the container, e.g.
    `/etc/nginx/conf.d/site.conf`. Must start with `/`."""

    source: FileMountSourceInput | FileMountSourceInputParam

    mode: str | None | Unset = UNSET
    """Octal file mode as a string (e.g. `"0644"`, `"0400"`). Optional — the
    platform defaults to `0644` for inline files and `0400` for secret-backed
    files."""


class _FileMountInputParamRequired(t.TypedDict):
    mount_path: str
    """Absolute filesystem path inside the container, e.g.
    `/etc/nginx/conf.d/site.conf`. Must start with `/`."""

    source: FileMountSourceInput | FileMountSourceInputParam


class FileMountInputParam(_FileMountInputParamRequired, total=False):
    """The JSON of :class:`FileMountInput` as a dict, keyed by its JSON names: methods take either."""

    mode: str | None
    """Octal file mode as a string (e.g. `"0644"`, `"0400"`). Optional — the
    platform defaults to `0644` for inline files and `0400` for secret-backed
    files."""
