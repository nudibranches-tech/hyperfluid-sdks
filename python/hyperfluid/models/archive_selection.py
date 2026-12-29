# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArchiveSelection(BaseModel):
    """The objects a person picked in one folder, exported as one zip. Zip entry names are the keys minus `base_prefix`, so a picked folder
    keeps its tree."""

    base_prefix: str
    """The folder the person is in: `""` or a value ending in `/`."""

    keys: list[str] | None = None
    """Objects, each under `base_prefix`."""

    prefixes: list[str] | None = None
    """Folders, each under `base_prefix` and ending in `/`."""


class _ArchiveSelectionParamRequired(t.TypedDict):
    base_prefix: str
    """The folder the person is in: `""` or a value ending in `/`."""


class ArchiveSelectionParam(_ArchiveSelectionParamRequired, total=False):
    """The JSON of :class:`ArchiveSelection` as a dict, keyed by its JSON names: methods take either."""

    keys: list[str]
    """Objects, each under `base_prefix`."""

    prefixes: list[str]
    """Folders, each under `base_prefix` and ending in `/`."""
